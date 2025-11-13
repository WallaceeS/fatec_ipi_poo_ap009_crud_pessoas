-- Active: 1762455315738@@pg-1bd6e54d-wallacesilvadesouzaa-3cb5.e.aivencloud.com@26934

CREATE TABLE tb_pessoa(
    cod_pessoa SERIAL PRIMARY KEY,
    nome VARCHAR(200) NOT NULL,
    fone VARCHAR(200) NOT NULL,
    email VARCHAR(200) NULL
);

SELECT * FROM tb_pessoa;










-- CREATE TABLE tb_teste(
--     cod_teste SERIAL PRIMARY KEY,
--     descricao VARCHAR(200) NOT NULL
-- );
-- INSERT INTO tb_teste(descricao) VALUES('testando');

-- SELECT * from tb_teste;


