/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import confeitaria.model.LogAuditoria;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vector
 */
public class LogDao 
{
    public void registrar(String operacao, String tabela, String login) 
    {
        String sql = "INSERT INTO tb_log_auditoria "
                + "(tabela_afetada, operacao, id_usuario_app, usuario_bd, dados_novos) "
                + "VALUES (?, ?, ?, CURRENT_USER(), JSON_OBJECT('login', ?))";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, tabela);
            ps.setString(2, operacao);
            int idUsuario = ConexaoBanco.getUsuarioApp();
            if (idUsuario == 0) 
            {
                ps.setNull(3, Types.INTEGER);   // ninguém logado (ex.: login que falhou)
            } 
            else 
            {
                ps.setInt(3, idUsuario);
            }
            ps.setString(4, login);
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        { 
            throw new RuntimeException("Erro ao gravar o log: " + e.getMessage(), e);
        }
    }

    //Últimos 200 registros, do mais novo pro mais antigo / tabela vazia = todas
    public List<LogAuditoria> listar(String tabela) 
    {
        //LEFT JOIN mostra o login de quem fez, se o usuario foi excluido aparece "-"
        String sql = "SELECT l.id_log, l.data_hora, l.tabela_afetada, l.operacao, "
                + "COALESCE(u.login, '-') AS login, l.dados_antigos, l.dados_novos "
                + "FROM tb_log_auditoria l "
                + "LEFT JOIN usuario u ON u.idusuario = l.id_usuario_app "
                + "WHERE (? = '' OR l.tabela_afetada = ?) "
                + "ORDER BY l.data_hora DESC, l.id_log DESC LIMIT 200";
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        List<LogAuditoria> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, tabela);
            ps.setString(2, tabela);
            try (ResultSet rs = ps.executeQuery()) 
            {
                while (rs.next()) 
                {
                    LogAuditoria l = new LogAuditoria();
                    l.setId(rs.getInt("id_log"));
                    Timestamp t = rs.getTimestamp("data_hora");
                    l.setDataHora(t.toLocalDateTime().format(formato));
                    l.setTabela(rs.getString("tabela_afetada"));
                    l.setOperacao(rs.getString("operacao"));
                    l.setUsuario(rs.getString("login"));
                    l.setDadosAntigos(rs.getString("dados_antigos"));
                    l.setDadosNovos(rs.getString("dados_novos"));
                    lista.add(l);
                }
            }
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao consultar a auditoria: " + e.getMessage(), e);
        }
        return lista;
    }
}
