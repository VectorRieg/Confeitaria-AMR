CREATE TABLE IF NOT EXISTS cliente (
    idcliente INT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    cpf       VARCHAR(11)  NOT NULL UNIQUE,
    email     VARCHAR(100),
    cep       VARCHAR(8),
    rua       VARCHAR(100),
    bairro    VARCHAR(60),
    cidade    VARCHAR(60),
    uf        CHAR(2)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS produto (
    idproduto INT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL UNIQUE,
    preco     DECIMAL(10,2) NOT NULL,
    categoria VARCHAR(30)  NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS usuario (
    idusuario  INT AUTO_INCREMENT PRIMARY KEY,
    login      VARCHAR(30) NOT NULL UNIQUE,
    senha_hash VARCHAR(60) NOT NULL,
    perfil     VARCHAR(10) NOT NULL DEFAULT 'CLIENTE'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

INSERT IGNORE INTO produto (nome, preco, categoria) VALUES
    ('Bolo de chocolate', 45.00, 'Bolo'),
    ('Bolo de cenoura',   40.00, 'Bolo'),
    ('Torta de limão',    55.00, 'Torta'),
    ('Brigadeiro (un)',    3.00, 'Docinho'),
    ('Beijinho (un)',      3.00, 'Docinho');

INSERT IGNORE INTO cliente (nome, cpf, email, cep, rua, bairro, cidade, uf) VALUES
    ('Maria Souza', '11111111111', 'maria@exemplo.com', '01001000', 'Praça da Sé', 'Sé', 'São Paulo', 'SP'),
    ('João Lima',   '22222222222', 'joao@exemplo.com',  '20040020', 'Rua México',  'Centro', 'Rio de Janeiro', 'RJ');

INSERT IGNORE INTO usuario (login, senha_hash, perfil) VALUES
    ('admin', '$2a$12$3wZeaxNy9eE.HZoxFSXACeh/chxDG9nPRnzbO5hUuE9NdRd4x5/Mm', 'ADMIN'),
    ('maria', '$2a$12$yRIBSwEmA6Menk/oAbsvh.nV53Kkm6./q7jccd5Ku0CnDcjfU3KjG', 'CLIENTE');
