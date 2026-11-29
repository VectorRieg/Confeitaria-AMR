CREATE TABLE IF NOT EXISTS pedido (
    idpedido  INT AUTO_INCREMENT PRIMARY KEY,
    idusuario INT NOT NULL,                              
    data_hora DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status    ENUM('PENDENTE','CONFIRMADO','ENTREGUE','CANCELADO') NOT NULL DEFAULT 'PENDENTE',
    pagamento ENUM('DINHEIRO','PIX','CARTAO') NOT NULL,
    total     DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idusuario) REFERENCES usuario(idusuario)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

CREATE TABLE IF NOT EXISTS item_pedido (
    iditem         INT AUTO_INCREMENT PRIMARY KEY,
    idpedido       INT NOT NULL,
    idproduto      INT NOT NULL,
    quantidade     INT NOT NULL CHECK (quantidade > 0),   
    preco_unitario DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idpedido)  REFERENCES pedido(idpedido) ON DELETE CASCADE,
    FOREIGN KEY (idproduto) REFERENCES produto(idproduto)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

DROP TRIGGER IF EXISTS trg_pedido_ins;
CREATE TRIGGER trg_pedido_ins AFTER INSERT ON pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('pedido', 'INSERT', @id_usuario_app, CURRENT_USER(),
            NULL,
            JSON_OBJECT('idpedido', NEW.idpedido, 'idusuario', NEW.idusuario, 'data_hora', NEW.data_hora, 'status', NEW.status, 'pagamento', NEW.pagamento, 'total', NEW.total));

DROP TRIGGER IF EXISTS trg_pedido_upd;
CREATE TRIGGER trg_pedido_upd AFTER UPDATE ON pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('pedido', 'UPDATE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idpedido', OLD.idpedido, 'idusuario', OLD.idusuario, 'data_hora', OLD.data_hora, 'status', OLD.status, 'pagamento', OLD.pagamento, 'total', OLD.total),
            JSON_OBJECT('idpedido', NEW.idpedido, 'idusuario', NEW.idusuario, 'data_hora', NEW.data_hora, 'status', NEW.status, 'pagamento', NEW.pagamento, 'total', NEW.total));

DROP TRIGGER IF EXISTS trg_pedido_del;
CREATE TRIGGER trg_pedido_del AFTER DELETE ON pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('pedido', 'DELETE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('idpedido', OLD.idpedido, 'idusuario', OLD.idusuario, 'data_hora', OLD.data_hora, 'status', OLD.status, 'pagamento', OLD.pagamento, 'total', OLD.total),
            NULL);

DROP TRIGGER IF EXISTS trg_item_pedido_ins;
CREATE TRIGGER trg_item_pedido_ins AFTER INSERT ON item_pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('item_pedido', 'INSERT', @id_usuario_app, CURRENT_USER(),
            NULL,
            JSON_OBJECT('iditem', NEW.iditem, 'idpedido', NEW.idpedido, 'idproduto', NEW.idproduto, 'quantidade', NEW.quantidade, 'preco_unitario', NEW.preco_unitario));

DROP TRIGGER IF EXISTS trg_item_pedido_upd;
CREATE TRIGGER trg_item_pedido_upd AFTER UPDATE ON item_pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('item_pedido', 'UPDATE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('iditem', OLD.iditem, 'idpedido', OLD.idpedido, 'idproduto', OLD.idproduto, 'quantidade', OLD.quantidade, 'preco_unitario', OLD.preco_unitario),
            JSON_OBJECT('iditem', NEW.iditem, 'idpedido', NEW.idpedido, 'idproduto', NEW.idproduto, 'quantidade', NEW.quantidade, 'preco_unitario', NEW.preco_unitario));

DROP TRIGGER IF EXISTS trg_item_pedido_del;
CREATE TRIGGER trg_item_pedido_del AFTER DELETE ON item_pedido FOR EACH ROW
    INSERT INTO tb_log_auditoria (tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_antigos, dados_novos)
    VALUES ('item_pedido', 'DELETE', @id_usuario_app, CURRENT_USER(),
            JSON_OBJECT('iditem', OLD.iditem, 'idpedido', OLD.idpedido, 'idproduto', OLD.idproduto, 'quantidade', OLD.quantidade, 'preco_unitario', OLD.preco_unitario),
            NULL);
