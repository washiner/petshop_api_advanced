CREATE TABLE agendamentos
(
    id         BIGSERIAL PRIMARY KEY,
    data_hora  TIMESTAMP   NOT NULL,
    status     VARCHAR(20) NOT NULL,
    observacao VARCHAR(255),
    pet_id     BIGINT      NOT NULL,
    servico_id BIGINT      NOT NULL,
    CONSTRAINT fk_agendamento_pet FOREIGN KEY (pet_id) REFERENCES pets (id),
    CONSTRAINT fk_agendamento_servico FOREIGN KEY (servico_id) REFERENCES servicos (id)
);