CREATE TABLE companies (

                           id UUID PRIMARY KEY,

                           company_name VARCHAR(255) NOT NULL,

                           legal_name VARCHAR(255),

                           description TEXT,

                           country_code VARCHAR(2) NOT NULL,

                           sector VARCHAR(100),

                           industry VARCHAR(100),

                           website VARCHAR(255),

                           created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

                           updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP

);