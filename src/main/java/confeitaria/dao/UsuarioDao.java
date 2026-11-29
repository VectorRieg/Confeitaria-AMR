/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import confeitaria.model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
/**
 *
 * @author vector
 */
public class UsuarioDao 
{
    //Procura pelo login, devolve null se não existir
    public Usuario buscarPorLogin(String login) 
    {
        String sql = "SELECT idusuario, login, senha_hash, perfil FROM usuario WHERE login = ?";
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) 
            {
                if (!rs.next()) 
                {
                    return null;
                }
                Usuario u = new Usuario();
                u.setId(rs.getInt("idusuario"));
                u.setLogin(rs.getString("login"));
                u.setSenhaHash(rs.getString("senha_hash"));
                u.setPerfil(rs.getString("perfil"));
                return u;
            }
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao buscar usuário: " + e.getMessage(), e);
        }
    }
    //Grava um usuário novo
    public void inserir(Usuario u) 
    {
        String sql = "INSERT INTO usuario (login, senha_hash, perfil) VALUES (?, ?, ?)";
        try (Connection con = ConexaoBanco.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) 
        {
            ps.setString(1, u.getLogin());
            ps.setString(2, u.getSenhaHash());
            ps.setString(3, u.getPerfil());
            ps.executeUpdate();
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Erro ao cadastrar usuário: " + e.getMessage(), e);
        }
    }
}
