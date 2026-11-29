/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.model;

/**
 *
 * @author vector
 */
public class Pedido
{
    private int id;
    private int idUsuario;
    private String login;      
    private String dataHora;   
    private String status;//PENDENTE, CONFIRMADO, ENTREGUE e CANCELADO
    private String pagamento;//DINHEIRO, PIX e CARTAO
    private double total;

    public int getId() { return id; }
    public int getIdUsuario() { return idUsuario; }
    public String getLogin() { return login; }
    public String getDataHora() { return dataHora; }
    public String getStatus() { return status; }
    public String getPagamento() { return pagamento; }
    public double getTotal() { return total; }

    public void setId(int id) { this.id = id; }    
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }    
    public void setLogin(String login) { this.login = login; }    
    public void setDataHora(String dataHora) { this.dataHora = dataHora; }
    public void setStatus(String status) { this.status = status; }
    public void setPagamento(String pagamento) { this.pagamento = pagamento; }
    public void setTotal(double total) { this.total = total; }
}
