CREATE TABLE consulta (
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    idade           INT             NOT NULL,
    maior_de_idade  BOOLEAN         NOT NULL,
    data_hora       DATETIME        NOT NULL,
    PRIMARY KEY (id)
);