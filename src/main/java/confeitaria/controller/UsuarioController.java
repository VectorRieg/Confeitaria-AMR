/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.ConexaoBanco;
import confeitaria.dao.LogDao;
import confeitaria.dao.UsuarioDao;
import confeitaria.model.Usuario;
import confeitaria.util.Senha;
/**
 *
 * @author vector
 */
public class UsuarioController 
{
    private static Usuario logado;//null = ninguém logado
    private final UsuarioDao dao = new UsuarioDao();
    //Faz o login, se login ou senha estiverem errados ele lança erro
    public void entrar(String login, String senha) 
    {
        login = login.trim();
        Usuario u = dao.buscarPorLogin(login);
        //Mesma mensagem para "login não existe" e "senha errada"
        if (u == null || !Senha.conferir(senha, u.getSenhaHash())) 
        {
            registrarLog("LOGIN_FALHA", "usuario", login);
            throw new RuntimeException("Login ou senha inválidos.");
        }
        logado = u;
        ConexaoBanco.setUsuarioApp(u.getId());//a partir daqui o banco sabe quem é
        registrarLog("LOGIN", "usuario", u.getLogin());
    }
    //Autocadastro sempre entra como CLIENTE (só o banco promove alguém a ADMIN)
    public void cadastrar(String login, String senha) 
    {
        login = login.trim();
        if (login.length() < 3) 
        {
            throw new RuntimeException("O login precisa ter pelo menos 3 caracteres.");
        }
        if (senha.length() < 6) 
        {
            throw new RuntimeException("A senha precisa ter pelo menos 6 caracteres.");
        }
        if (dao.buscarPorLogin(login) != null) 
        {
            throw new RuntimeException("Esse login já está em uso.");
        }
        Usuario u = new Usuario();
        u.setLogin(login);
        u.setSenhaHash(Senha.gerarHash(senha));   // guarda o HASH, nunca a senha
        u.setPerfil("CLIENTE");
        dao.inserir(u);
    }
    public static void sair() 
    {
        logado = null;
        ConexaoBanco.setUsuarioApp(0);
    }
    public static Usuario getLogado() 
    {
        return logado;
    }
    //Tem alguém logado e esse alguém é administrador?
    public static boolean souAdmin() {
        return logado != null && logado.isAdmin();
    }
    //Usado pelos outros controllers se não for admin, grava ACESSO_NEGADO
    public static void exigirAdmin(String area, String mensagem) 
    {
        if (!souAdmin()) 
        {
            registrarLog("ACESSO_NEGADO", area, logado == null ? "" : logado.getLogin());
            throw new RuntimeException(mensagem);
        }
    }
    //Grava um evento na auditoria, se falhar ele só avisa no console
    private static void registrarLog(String operacao, String tabela, String login) 
    {
        try 
        {
            new LogDao().registrar(operacao, tabela, login);
        } 
        catch (RuntimeException e) 
        {
            System.err.println("Aviso: não consegui gravar o log de auditoria: " + e.getMessage());
        }
    }
}