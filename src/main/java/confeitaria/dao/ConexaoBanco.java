/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Properties;
/**
 *
 * @author vector
 */
public class ConexaoBanco 
{
    private static final String ARQUIVO = "config/banco.properties";
    //Id do usuario logado no sistema (0 = ninguém) e quem altera é o UsuarioController
    private static int usuarioApp = 0;
    
    public static void setUsuarioApp(int idUsuario) 
    {
        usuarioApp = idUsuario;
    }
    public static int getUsuarioApp() 
    {
        return usuarioApp;
    }
    public static Connection abrir() 
    {
        Properties p = new Properties();
        try (FileInputStream in = new FileInputStream(ARQUIVO)) 
        {
            p.load(in);
        } 
        catch (IOException e) 
        {
            throw new RuntimeException("Não encontrei o arquivo " + ARQUIVO + ". "
                    + "Copie config/banco.properties.example para config/banco.properties "
                    + "e preencha servidor, banco, usuário e senha.", e);
        }
        //Ex.: jdbc:mysql://localhost:3306/amr
        String url = "jdbc:mysql://" + p.getProperty("banco.servidor") + "/" + p.getProperty("banco.nome")
                + "?useUnicode=true&characterEncoding=UTF-8";
        Connection con;
        try 
        {
            con = DriverManager.getConnection(url, p.getProperty("banco.usuario"), p.getProperty("banco.senha"));
        } 
        catch (SQLException e) 
        {
            throw new RuntimeException("Não consegui conectar ao banco: " + e.getMessage(), e);
        }
        //Auditoria: diz pro banco quem é o usuário do sistema NESTA conexão (variável de sessão @id_usuario_app).
        try (PreparedStatement ps = con.prepareStatement("SET @id_usuario_app = ?")) 
        {
            if (usuarioApp == 0)
            {
                ps.setNull(1, Types.INTEGER);//ninguém logado
            }
            else
            {
                ps.setInt(1, usuarioApp);
            }
            ps.execute();
        } 
        catch (SQLException e) 
        {
            try 
            {
                con.close();//não deixa a conexão vazar se der erro
            } 
            catch (SQLException ignorado) 
            {}
            throw new RuntimeException("Erro ao preparar a conexão: " + e.getMessage(), e);
        }
        return con;
    }
}