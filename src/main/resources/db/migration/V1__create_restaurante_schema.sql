CREATE TABLE mesas(
    id BIGSERIAL PRIMARY KEY,
    numero INTEGER NOT NULL UNIQUE,
    descriacao VARCHAR(100),
    caacidade INTEGER NOT NULL DEFAULT 4,
    status VARCHAR(20) NOT NULL DEFAULT 'LIVRE',
    CHECK (status IN ('LIVRE', 'OCUPADO', 'RESERVADO', 'INATIVA'))
);

CREATE TABLE categorias_produtos(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    ativa BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE produtos(
    id BIGSERIAL PRIMARY KEY,
    categorias_id BIGINT NOT NULL REFERENCES categorias_produtos(id),
    nome VARCHAR(150) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL CHECK (preco >= 0),
    disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    tempo_preparo_minutos INTERGER,
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP
);

CREATE INDEX idx_produtos_nome ON produtos(nome);
CREATE INDEX ids_produtos_categorias ON produtos(categorias_id);

CREATE TABLE pedidos (
             id BIGSERIAL PRIMARY KEY,
             mesa_id BIGINT NOT NULL REFERENCES mesas(id),
             data_abertura TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
             data_fechamento TIMESTAMP,
             status VARCHAR(30) NOT NULL DEFAULT 'ABERTO',
             CHECK (status IN ('ABERTO', 'EM PREPARO', 'PRONTO', 'ENTREGUE', 'FECHADO', 'CANCELADO'))
);

CREATE INDEX idx_produtos_mesa ON produtos(mesa_id);
CREATE INDEX ids_produtos_status ON produtos(status);
CREATE INDEX idx_produtos_data_abertura ON produtos(data_abertura);

CREATE TABLE pedidos_itens(
        id BIGSERIAL PRIMARY KEY,
        pedidos_id BIGINT NOT NULL REFERENCES pedidos(id),
        produtos_id BIGINT NOT NULL REFERENCES produtos(id),
        quantidade INTERVAL NOT NULL CHECK (quantidade > 0),
        preco_unitarios NUMERIC(10, 2) NOT NULL CHECK (preco_unitarios >= 0),
        observacao TEXT,
        status VARCHAR(30) NOT NULL DEFAULT 'PENDENTE',
        CHECK (status IN ('ABERTO', 'EM_PREPARO', 'PRONTO', 'ENTREGUE', 'FECHADO', 'CANCELADO'))
);

CREATE INDEX idx_produtos_pedido ON pedidos_itens(pedido_id);
CREATE INDEX ids_produtos_produto ON pedidos_itens(produtos_id);
CREATE INDEX idx_produtos_status ON pedidos_itens(status);

CREATE TABLE pagamentos(
                id BIGSERIAL PRIMARY KEY,
                pedidos_id BIGINT NOT NULL REFERENCES pedidos(id),
                valor NUMERIC(10, 2) NOT NULL CHECK (valor >= 0),
                forma_pagamento VARCHAR(30) NOT NULL,
                status VARCHAR(30) NOT NULL DEFAULT 'PENDENTE',
                codigo_transacao_externa VARCHAR(100),
                data_pagamento TIMESTAMP,
                criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
                CHECK (forma_pagamento IN ('DINHERO', 'CARTAO_CREDITO', 'CARTAO_DEBITO', 'PIX')),
                CHECK (status IN ('PAGO', 'PENDENTE', 'CANCELADO'))
);

CREATE INDEX idx_pagamentos_pedido ON pagamentos(pedido_id);
CREATE INDEX idx_pagamentos_status ON pagamentos(status);

CREATE TABLE fechamentos_conta(
            id BIGSERIAL PRIMARY KEY,
            pedidos_id BIGINT NOT NULL UNIQUE REFERENCES pedidos(id),
            subtotal NUMERIC(10, 2) NOT NULL CHECK (subtotal >= 0),
            taxa_servico NUMERIC(10, 2) NOT NULL DEFAULT 0 CHECK (taxa_servico >= 0),
            desconto NUMERIC(10, 2) NOT NULL CHECK (desconto >= 0),
            total NUMERIC(10, 2) NOT NULL CHECK (total >= 0),
            data_fechamento TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP
);

