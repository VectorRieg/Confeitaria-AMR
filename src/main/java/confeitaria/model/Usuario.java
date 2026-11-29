/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.model;

/**
 *
 * @author vector
 */
public class Usuario 
{
    private int id;
    private String login;
    private String senhaHash;
    private String perfil;

    public int getId() { return id; }
    public String getLogin() { return login; }
    public String getSenhaHash() { return senhaHash; }
    public String getPerfil() { return perfil; }

    public void setId(int id) { this.id = id; }
    public void setLogin(String login) { this.login = login; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
   
    public boolean isAdmin() 
    {
        return "ADMIN".equals(perfil);
    }
}
