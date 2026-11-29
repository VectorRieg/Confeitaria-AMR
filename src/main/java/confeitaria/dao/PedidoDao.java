/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import confeitaria.model.ItemPedido;
import confeitaria.model.Pedido;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vector
 */
public class PedidoDao
{
    //Grava o pedido completo (cabeçalho + itens)
    public int inserir(int idUsuario, String pagamento, List<ItemPedido> itens)
    {
        try (Connection con = ConexaoBanco.abrir())
        {
            con.setAutoCommit(false);//começa a transação
            try
            {
                //Busca o preço atual de cada produto e calcula o total
                BigDecimal total = BigDecimal.ZERO;
                List<BigDecimal> precos = new ArrayList<>();
                try (PreparedStatement ps = con.prepareStatement("SELECT preco FROM produto WHERE idproduto = ?"))
                {
                    for (ItemPedido item : itens)
                    {
                        ps.setInt(1, item.getIdProduto());
                        try (ResultSet rs = ps.executeQuery())
                        {
                            if (!rs.next())
                            {
                                throw new RuntimeException("O produto \"" + item.getNomeProduto() + "\" não está mais disponível.");
                            }
                            BigDecimal preco = rs.getBigDecimal("preco");
                            precos.add(preco);
                            total = total.add(preco.multiply(BigDecimal.valueOf(item.getQuantidade())));
                        }
                    }
                }
                //Grava o cabeçalho e pega o número do pedido
                int idPedido;
                String sqlPedido = "INSERT INTO pedido (idusuario, pagamento, total) VALUES (?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS))
                {
                    ps.setInt(1, idUsuario);
                    ps.setString(2, pagamento);
                    ps.setBigDecimal(3, total);
                    ps.executeUpdate();
                    //o MySQL devolve o número gerado (AUTO_INCREMENT) por aqui
                    try (ResultSet rs = ps.getGeneratedKeys())
                    {
                        rs.next();
                        idPedido = rs.getInt(1);
                    }
                }
                //Grava os itens todos de uma vez
                String sqlItem = "INSERT INTO item_pedido (idpedido, idproduto, quantidade, preco_unitario) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps = con.prepareStatement(sqlItem))
                {
                    for (int i = 0; i < itens.size(); i++)
                    {
                        ps.setInt(1, idPedido);
                        ps.setInt(2, itens.get(i).getIdProduto());
                        ps.setInt(3, itens.get(i).getQuantidade());
                        ps.setBigDecimal(4, precos.get(i));
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }

                con.commit();//deu tudo certo, confirma
                return idPedido;
            }
            catch (SQLException | RuntimeException e)
            {
                con.rollback();//algo falhou, desfaz tudo
                throw e;
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException("Erro ao gravar o pedido: " + e.getMessage(), e);
        }
    }
    //Lista pedidos, do mais novo para o mais antigo
    public List<Pedido> listar(int idUsuario)
    {
        String sql = "SELECT p.idpedido, p.idusuario, u.login, p.data_hora, p.status, p.pagamento, p.total "
                + "FROM pedido p JOIN usuario u ON u.idusuario = p.idusuario "
                + "WHERE (? = 0 OR p.idusuario = ?) "
                + "ORDER BY p.data_hora DESC, p.idpedido DESC";
        List<Pedido> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, idUsuario);
            ps.setInt(2, idUsuario);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    lista.add(ler(rs));
                }
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException("Erro ao consultar pedidos: " + e.getMessage(), e);
        }
        return lista;
    }
    //Busca um pedido pelo número
    public Pedido buscar(int idPedido)
    {
        String sql = "SELECT p.idpedido, p.idusuario, u.login, p.data_hora, p.status, p.pagamento, p.total "
                + "FROM pedido p JOIN usuario u ON u.idusuario = p.idusuario "
                + "WHERE p.idpedido = ?";
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, idPedido);
            try (ResultSet rs = ps.executeQuery())
            {
                return rs.next() ? ler(rs) : null;
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException("Erro ao buscar o pedido: " + e.getMessage(), e);
        }
    }
    //Itens de um pedido
    public List<ItemPedido> itens(int idPedido)
    {
        String sql = "SELECT i.idproduto, pr.nome, i.quantidade, i.preco_unitario "
                + "FROM item_pedido i JOIN produto pr ON pr.idproduto = i.idproduto "
                + "WHERE i.idpedido = ? ORDER BY i.iditem";
        List<ItemPedido> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, idPedido);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    ItemPedido item = new ItemPedido();
                    item.setIdProduto(rs.getInt("idproduto"));
                    item.setNomeProduto(rs.getString("nome"));
                    item.setQuantidade(rs.getInt("quantidade"));
                    item.setPrecoUnitario(rs.getDouble("preco_unitario"));
                    lista.add(item);
                }
            }
        }
        catch (SQLException e)
        {
            throw new RuntimeException("Erro ao consultar os itens do pedido: " + e.getMessage(), e);
        }
        return lista;
    }

    public void atualizarStatus(int idPedido, String status)
    {
        String sql = "UPDATE pedido SET status = ? WHERE idpedido = ?";
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setString(1, status);
            ps.setInt(2, idPedido);
            ps.executeUpdate();
        }
        catch (SQLException e)
        {
            throw new RuntimeException("Erro ao alterar o status: " + e.getMessage(), e);
        }
    }
    //transforma uma linha do banco em objeto Pedido
    private Pedido ler(ResultSet rs) throws SQLException
    {
        Pedido p = new Pedido();
        p.setId(rs.getInt("idpedido"));
        p.setIdUsuario(rs.getInt("idusuario"));
        p.setLogin(rs.getString("login"));
        Timestamp t = rs.getTimestamp("data_hora");
        p.setDataHora(t.toLocalDateTime().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        p.setStatus(rs.getString("status"));
        p.setPagamento(rs.getString("pagamento"));
        p.setTotal(rs.getDouble("total"));
        return p;
    }
}
