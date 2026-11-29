/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.model;

/**
 *
 * @author vector
 */
public class LogAuditoria 
{
    private int id;
    private String dataHora;        
    private String tabela;
    private String operacao;//INSERT, UPDATE, DELETE, LOGIN, LOGIN_FALHA, ACESSO_NEGADO
    private String usuario;        
    private String dadosAntigos;
    private String dadosNovos;

    public int getId() { return id; }
    public String getDataHora() { return dataHora; }
    public String getTabela() { return tabela; }
    public String getOperacao() { return operacao; }
    public String getUsuario() { return usuario; }
    public String getDadosAntigos() { return dadosAntigos; }
    public String getDadosNovos() { return dadosNovos; }
    
    public void setId(int id) { this.id = id; }   
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }   
    public void setTabela(String tabela) { this.tabela = tabela; }
    public void setOperacao(String operacao) { this.operacao = operacao; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setDadosAntigos(String dadosAntigos) { this.dadosAntigos = dadosAntigos; }
    public void setDadosNovos(String dadosNovos) { this.dadosNovos = dadosNovos; }
}
