CREATE TABLE passeio (
    id         BIGSERIAL PRIMARY KEY,
    titulo     VARCHAR(100)   NOT NULL,
    descricao  VARCHAR(1000),
    destino    VARCHAR(100)   NOT NULL,
    data       DATE           NOT NULL,
    preco      NUMERIC(10, 2) NOT NULL
);

CREATE TABLE foto (
    id          BIGSERIAL PRIMARY KEY,
    url         VARCHAR(1000) NOT NULL,
    legenda     VARCHAR(300),
    ordem       INTEGER       NOT NULL,
    passeio_id  BIGINT        NOT NULL REFERENCES passeio (id)
);

CREATE INDEX idx_foto_passeio ON foto (passeio_id);