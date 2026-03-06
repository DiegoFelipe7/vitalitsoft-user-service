CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE TABLE IF NOT EXISTS users (

    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    phone_number VARCHAR(50),
    search_key VARCHAR(100),
    avatar_url VARCHAR(255),
    birth_date VARCHAR(20),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS medical_professionals (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    medical_license VARCHAR(100) NOT NULL,
    license_country VARCHAR(100) NOT NULL,
    license_expiration_date DATE,
    years_of_experience INTEGER,
    professional_bio TEXT,
    user_id UUID NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    constraint fk_medical_professional_user
    foreign key (user_id)
    references users(id)
    on delete cascade
);