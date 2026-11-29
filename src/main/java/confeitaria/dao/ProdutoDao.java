/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import confeitaria.model.Produto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author vector
 */
public class ProdutoDao implements Dao<Produto> 
{
    @Override
    public void inserir(Produto p) 
    {
        String sql = "INSERT INTO produto (nome, preco, categoria) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, p.getNome());
            ps.setDouble(2, p.getPreco());
            ps.setString(3, p.getCategoria());
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
        if (e.getErrorCode() == 1062) 
        {  // 1062 = valor duplicado (UNIQUE) no MySQL
            throw new RuntimeException("Já existe um produto com esse nome.", e);
        }
        throw new RuntimeException("Erro ao salvar produto: " + e.getMessage(), e);
        }
    }
    @Override
    public void alterar(Produto p) 
    {
        String sql = "UPDATE produto SET nome = ?, preco = ?, categoria = ? WHERE idproduto = ?";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, p.getNome());
            ps.setDouble(2, p.getPreco());
            ps.setString(3, p.getCategoria());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        } catch (SQLException e) 
        {
        if (e.getErrorCode() == 1062) 
        {
        throw new RuntimeException("Já existe um produto com esse nome.", e);
        }
        throw new RuntimeException("Erro ao salvar produto: " + e.getMessage(), e);
        }
    }
    @Override
    public void excluir(int id) 
    {
        String sql = "DELETE FROM produto WHERE idproduto = ?";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setInt(1, id);
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
            if (e.getErrorCode() == 1451)//1451 = produto usado em pedidos (chave estrangeira)
            {
                throw new RuntimeException("Este produto já aparece em pedidos e não pode ser excluído.", e);
            }
            throw new RuntimeException("Erro ao excluir produto: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Produto> listar() 
    {
        String sql = "SELECT idproduto, nome, preco, categoria FROM produto ORDER BY categoria, nome";
        List<Produto> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) 
        {
            while (rs.next()) 
            {
                Produto p = new Produto();
                p.setId(rs.getInt("idproduto"));
                p.setNome(rs.getString("nome"));
                p.setPreco(rs.getDouble("preco"));
                p.setCategoria(rs.getString("categoria"));
                lista.add(p);
            }
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao consultar produtos: " + e.getMessage(), e);
        }
        return lista;
    }
}
