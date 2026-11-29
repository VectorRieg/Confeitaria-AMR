/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.ProdutoDao;
import confeitaria.model.Produto;
import java.util.List;
/**
 *
 * @author vector
 */
public class ProdutoController 
{
    private final ProdutoDao dao = new ProdutoDao();

    public List<Produto> listar() 
    {
        return dao.listar();
    }
    //Grava o produto id 0 = novo -> INSERT; id > 0 = já existe -> UPDATE
    public void salvar(Produto p) 
    {
        exigirAdmin();
        if (p.getNome() == null || p.getNome().isBlank()) 
        {
            throw new RuntimeException("Informe o nome do produto.");
        }
        if (p.getCategoria() == null || p.getCategoria().isBlank()) 
        {
            throw new RuntimeException("Informe a categoria (ex.: Bolo, Torta, Docinho).");
        }
        if (p.getPreco() <= 0) 
        {
            throw new RuntimeException("O preço precisa ser maior que zero.");
        }
        if (p.getId() == 0) 
        {
            dao.inserir(p);
        } 
        else 
        {
            dao.alterar(p);
        }
    }
    public void excluir(int id)
    {
        exigirAdmin();
        dao.excluir(id);
    }
    private void exigirAdmin() 
    {
        if (!UsuarioController.souAdmin()) 
        {
            throw new RuntimeException("Somente o administrador pode alterar produtos.");
        }
    }
}
