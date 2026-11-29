/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.model;

/**
 *
 * @author vector
 */
public class Cliente
{
    private int id;
    private String nome;
    private String cpf;      
    private String email;
    private String cep;      
    private String rua;
    private String bairro;
    private String cidade;
    private String uf;

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public String getCep() { return cep; }
    public String getRua() { return rua; }
    public String getBairro() { return bairro; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setEmail(String email) { this.email = email; }
    public void setCep(String cep) { this.cep = cep; }
    public void setRua(String rua) { this.rua = rua; }
    public void setBairro(String bairro) { this.bairro = bairro; }    
    public void setCidade(String cidade) { this.cidade = cidade; } 
    public void setUf(String uf) { this.uf = uf; }
}
