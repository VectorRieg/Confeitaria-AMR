CREATE TABLE IF NOT EXISTS tb_log_auditoria (
    id_log         INT AUTO_INCREMENT PRIMARY KEY,
    tabela_afetada VARCHAR(50) NOT NULL,
    operacao       ENUM('INSERT','UPDATE','DELETE','LOGIN','LOGIN_FALHA','ACESSO_NEGADO') NOT NULL,
    id_usuario_app INT NULL,                     
    usuario_bd     VARCHAR(150) NOT NULL,        
    dados_antigos  JSON NULL,                    
    dados_novos    JSON NULL,                    
    data_hora      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_log_tabela_data (tabela_afetada, data_hora)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TRIGGER IF EXISTS trg_cliente_ins;
CREATE TRIGGER trg_cliente_ins AFTER INSERT ON cliente FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('cliente', 'INSERT', @id_usuario_app, CURRENT_USER(),
            NULL,
            JSON_OBJECT('idcliente', NEW.idcliente, 'nome', NEW.nome, 'cpf', NEW.cpf, 'email', NEW.email, 'cep', NEW.cep, 'rua', NEW.rua, 'bairro', NEW.bairro, 'cidade', NEW.cidade, 'uf', NEW.uf));

DROP TRIGGER IF EXISTS trg_cliente_upd;
CREATE TRIGGER trg_cliente_upd AFTER UPDATE ON cliente FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('cliente', 'UPDATE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idcliente', OLD.idcliente, 'nome', OLD.nome, 'cpf', OLD.cpf, 'email', OLD.email, 'cep', OLD.cep, 'rua', OLD.rua, 'bairro', OLD.bairro, 'cidade', OLD.cidade, 'uf', OLD.uf),
            JSON_OBJECT('idcliente', NEW.idcliente, 'nome', NEW.nome, 'cpf', NEW.cpf, 'email', NEW.email, 'cep', NEW.cep, 'rua', NEW.rua, 'bairro', NEW.bairro, 'cidade', NEW.cidade, 'uf', NEW.uf));

DROP TRIGGER IF EXISTS trg_cliente_del;
CREATE TRIGGER trg_cliente_del AFTER DELETE ON cliente FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('cliente', 'DELETE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idcliente', OLD.idcliente, 'nome', OLD.nome, 'cpf', OLD.cpf, 'email', OLD.email, 'cep', OLD.cep, 'rua', OLD.rua, 'bairro', OLD.bairro, 'cidade', OLD.cidade, 'uf', OLD.uf),
            NULL);

DROP TRIGGER IF EXISTS trg_produto_ins;
CREATE TRIGGER trg_produto_ins AFTER INSERT ON produto FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('produto', 'INSERT', @id_usuario_app, CURRENT_USER(),
            NULL,
            JSON_OBJECT('idproduto', NEW.idproduto, 'nome', NEW.nome, 'preco', NEW.preco, 'categoria', NEW.categoria));

DROP TRIGGER IF EXISTS trg_produto_upd;
CREATE TRIGGER trg_produto_upd AFTER UPDATE ON produto FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('produto', 'UPDATE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idproduto', OLD.idproduto, 'nome', OLD.nome, 'preco', OLD.preco, 'categoria', OLD.categoria),
            JSON_OBJECT('idproduto', NEW.idproduto, 'nome', NEW.nome, 'preco', NEW.preco, 'categoria', NEW.categoria));

DROP TRIGGER IF EXISTS trg_produto_del;
CREATE TRIGGER trg_produto_del AFTER DELETE ON produto FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('produto', 'DELETE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idproduto', OLD.idproduto, 'nome', OLD.nome, 'preco', OLD.preco, 'categoria', OLD.categoria),
            NULL);

DROP TRIGGER IF EXISTS trg_usuario_ins;
CREATE TRIGGER trg_usuario_ins AFTER INSERT ON usuario FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('usuario', 'INSERT', @id_usuario_app, CURRENT_USER(),
            NULL,
            JSON_OBJECT('idusuario', NEW.idusuario, 'login', NEW.login, 'perfil', NEW.perfil));

DROP TRIGGER IF EXISTS trg_usuario_upd;
CREATE TRIGGER trg_usuario_upd AFTER UPDATE ON usuario FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('usuario', 'UPDATE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idusuario', OLD.idusuario, 'login', OLD.login, 'perfil', OLD.perfil),
            JSON_OBJECT('idusuario', NEW.idusuario, 'login', NEW.login, 'perfil', NEW.perfil));

DROP TRIGGER IF EXISTS trg_usuario_del;
CREATE TRIGGER trg_usuario_del AFTER DELETE ON usuario FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('usuario', 'DELETE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idusuario', OLD.idusuario, 'login', OLD.login, 'perfil', OLD.perfil),
            NULL);
