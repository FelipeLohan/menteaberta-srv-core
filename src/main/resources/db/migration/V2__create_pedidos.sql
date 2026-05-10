CREATE TABLE pedido (
    id               UUID         NOT NULL DEFAULT gen_random_uuid() PRIMARY KEY,
    paciente_id      VARCHAR(255) NOT NULL,
    titulo           VARCHAR(255) NOT NULL,
    descricao        TEXT         NOT NULL,
    contato_whatsapp VARCHAR(50),
    contato_email    VARCHAR(255),
    contato_telefone VARCHAR(50),
    status           VARCHAR(20)  NOT NULL DEFAULT 'ABERTO',
    criado_em        TIMESTAMPTZ  NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_pedido_paciente_id ON pedido (paciente_id);
CREATE INDEX idx_pedido_status      ON pedido (status);
