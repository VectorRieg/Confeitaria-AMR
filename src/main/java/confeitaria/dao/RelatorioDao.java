/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;
/**
 *
 * @author vector
 */
public class RelatorioDao 
{
    //Quantos produtos existem em cada categoria
    public Map<String, Integer> produtosPorCategoria() 
    {
        return contar("SELECT categoria AS grupo, COUNT(*) AS total "
                + "FROM produto GROUP BY categoria ORDER BY categoria");
    }

    //Quantos clientes existem em cada estado, ignora cliente sem UF
    public Map<String, Integer> clientesPorUf() 
    {
        return contar("SELECT uf AS grupo, COUNT(*) AS total "
                + "FROM cliente WHERE uf IS NOT NULL AND uf <> '' GROUP BY uf ORDER BY uf");
    }

    //Executa uma consulta de 2 colunas (grupo, total) e devolve como Map
    private Map<String, Integer> contar(String sql) 
    {
        //LinkedHashMap mantém a ordem em que as linhas chegaram do banco
        Map<String, Integer> resultado = new LinkedHashMap<>();
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) 
        {
            while (rs.next()) 
            {
                resultado.put(rs.getString("grupo"), rs.getInt("total"));
            }
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao gerar o relatório: " + e.getMessage(), e);
        }
        return resultado;
    }
    //Unidades vendidas por categoria, só de pedidos ENTREGUES
    public Map<String, Integer> vendidosPorCategoria() 
    {
        return contar("SELECT pr.categoria AS grupo, SUM(i.quantidade) AS total "
                + "FROM item_pedido i "
                + "JOIN pedido p ON p.idpedido = i.idpedido "
                + "JOIN produto pr ON pr.idproduto = i.idproduto "
                + "WHERE p.status = 'ENTREGUE' "
                + "GROUP BY pr.categoria ORDER BY pr.categoria");
    }

    //Os 5 produtos mais vendidos, só de pedidos ENTREGUES
    public Map<String, Integer> vendidosPorProduto() 
    {
        return contar("SELECT pr.nome AS grupo, SUM(i.quantidade) AS total "
                + "FROM item_pedido i "
                + "JOIN pedido p ON p.idpedido = i.idpedido "
                + "JOIN produto pr ON pr.idproduto = i.idproduto "
                + "WHERE p.status = 'ENTREGUE' "
                + "GROUP BY pr.nome ORDER BY total DESC, pr.nome LIMIT 5");
    }
}