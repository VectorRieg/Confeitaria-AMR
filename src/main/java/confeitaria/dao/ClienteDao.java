/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import confeitaria.model.Cliente;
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
// Dao = Unico lugar com SQL
public class ClienteDao implements Dao<Cliente> 
{
    @Override
    public void inserir(Cliente c) 
    {
        String sql = "INSERT INTO cliente (nome, cpf, email, cep, rua, bairro, cidade, uf) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getCpf());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getCep());
            ps.setString(5, c.getRua());
            ps.setString(6, c.getBairro());
            ps.setString(7, c.getCidade());
            ps.setString(8, c.getUf());
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
        if (e.getErrorCode() == 1062) 
        {  //1062 = valor duplicado (UNIQUE) no MySQL
            throw new RuntimeException("Já existe um cliente com esse CPF.", e);
        }
            throw new RuntimeException("Erro ao salvar cliente: " + e.getMessage(), e);
        }
    }
    @Override
    public void alterar(Cliente c) 
    {
        String sql = "UPDATE cliente SET nome = ?, cpf = ?, email = ?, cep = ?, rua = ?, "
                + "bairro = ?, cidade = ?, uf = ? WHERE idcliente = ?";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, c.getNome());
            ps.setString(2, c.getCpf());
            ps.setString(3, c.getEmail());
            ps.setString(4, c.getCep());
            ps.setString(5, c.getRua());
            ps.setString(6, c.getBairro());
            ps.setString(7, c.getCidade());
            ps.setString(8, c.getUf());
            ps.setInt(9, c.getId());
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
        if (e.getErrorCode() == 1062) {   // 1062 = valor duplicado (UNIQUE) no MySQL
            throw new RuntimeException("Já existe um cliente com esse CPF.", e);
        }
            throw new RuntimeException("Erro ao salvar cliente: " + e.getMessage(), e);
        }
    }

    @Override
    public void excluir(int id)
    {
        //WHERE é obrigatorio, sem ele apagaria a tabela inteira
        String sql = "DELETE FROM cliente WHERE idcliente = ?";
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, id);
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao excluir cliente: " + e.getMessage(), e);
        }
    }
    @Override
    public List<Cliente> listar() 
    {
        return buscar("");
    }
    //Procura por parte do nome ou do CPF, texto vazio = todos os clientes
    public List<Cliente> buscar(String texto) 
    {
        String sql = "SELECT idcliente, nome, cpf, email, cep, rua, bairro, cidade, uf "
        + "FROM cliente WHERE nome LIKE ? OR cpf LIKE ? ORDER BY nome";
        List<Cliente> lista = new ArrayList<>();
        try (Connection con = ConexaoBanco.abrir();
            PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");
            try (ResultSet rs = ps.executeQuery()) 
            {
                while (rs.next()) 
                {
                    Cliente c = new Cliente();
                    c.setId(rs.getInt("idcliente"));
                    c.setNome(rs.getString("nome"));
                    c.setCpf(rs.getString("cpf"));
                    c.setEmail(rs.getString("email"));
                    c.setCep(rs.getString("cep"));
                    c.setRua(rs.getString("rua"));
                    c.setBairro(rs.getString("bairro"));
                    c.setCidade(rs.getString("cidade"));
                    c.setUf(rs.getString("uf"));
                    lista.add(c);
                }
            }
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao consultar clientes: " + e.getMessage(), e);
        }
        return lista;
    }
}
