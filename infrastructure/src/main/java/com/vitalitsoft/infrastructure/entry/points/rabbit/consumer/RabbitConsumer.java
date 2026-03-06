package com.vitalitsoft.infrastructure.entry.points.rabbit.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Delivery;
import com.vitalitsoft.application.dto.user.request.UserRequest;
import com.vitalitsoft.application.usecase.user.CreateUserUseCase;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.infrastructure.entry.points.rabbit.config.RabbitMqProperties;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.rabbitmq.ConsumeOptions;
import reactor.rabbitmq.Receiver;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitConsumer {

    private final Receiver receiver;
    private final RabbitMqProperties rabbitMQProperties;
    private final CreateUserUseCase createUserUseCase;
    private final ObjectMapper objectMapper;

    @PostConstruct
    public void startConsuming() {
        consumeUserRegistrationEvents().subscribe();
    }

    public Flux<Void> consumeUserRegistrationEvents() {
        return Flux.fromIterable(rabbitMQProperties.getQueue())
                .flatMap(queue -> receiver.consumeAutoAck(queue, new ConsumeOptions().qos(10)))
                .flatMap(this::processMessage)
                .doOnError(error -> log.error("Error consuming user registration event", error))
                .retry()
                .onErrorResume(error -> {
                    log.error("Fatal error in consumer, stopping", error);
                    return Mono.empty();
                });
    }

    private Mono<Void> processMessage(Delivery delivery) {
        return Mono.fromCallable(() -> {
                    String message = new String(delivery.getBody());
                    return objectMapper.readValue(message, UserRequest.class);
                })
                .flatMap(user -> createUserUseCase.apply(user)
                        .doOnSuccess(unused -> log.info("Successfully processed user registration event{}", user.getUserId()))
                        .doOnError(error -> log.error("Error processing user registration event", error))
                )
                .onErrorResume(error -> {
                    log.error("Failed to process message, skipping to next: {}", new String(delivery.getBody()), error);
                    return Mono.empty();
                });
    }

}
