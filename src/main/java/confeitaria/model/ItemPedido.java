/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.model;

/**
 *
 * @author vector
 */
public class ItemPedido
{
    private int idProduto;
    private String nomeProduto;
    private int quantidade;
    private double precoUnitario;

    public int getIdProduto() { return idProduto; }
    public String getNomeProduto() { return nomeProduto; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }

    public void setIdProduto(int idProduto) { this.idProduto = idProduto; }
    public void setNomeProduto(String nomeProduto) { this.nomeProduto = nomeProduto; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }    
    //preço x quantidade (arredondado em 2 casas)
    public double getSubtotal()
    {
        return Math.round(precoUnitario * quantidade * 100.0) / 100.0;
    }
}
