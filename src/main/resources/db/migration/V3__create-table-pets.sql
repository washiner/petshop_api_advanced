CREATE TABLE pets
(
    id      BIGSERIAL PRIMARY KEY,
    nome    VARCHAR(100)  NOT NULL,
    especie VARCHAR(20)   NOT NULL,
    raca    VARCHAR(100),
    peso    DECIMAL(5, 2) NOT NULL,
    dono_id BIGINT        NOT NULL,
    CONSTRAINT fk_pet_dono FOREIGN KEY (dono_id) REFERENCES donos (id)
);