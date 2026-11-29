/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.ClienteDao;
import confeitaria.model.Cliente;
import java.util.List;
/**
 *
 * @author vector
 */
public class ClienteController 
{
    private final ClienteDao dao = new ClienteDao();

    public List<Cliente> listar() 
    {
        exigirAdmin();
        return dao.listar();
    }
    public List<Cliente> buscar(String texto) 
    {
        exigirAdmin();
        return dao.buscar(texto.trim());
    }
    //Grava o cliente id 0 = cliente novo -> INSERT; id > 0 = já existe -> UPDATE
    public void salvar(Cliente c) 
    {
        exigirAdmin();
        if (c.getNome() == null || c.getNome().isBlank()) 
        {
            throw new RuntimeException("Informe o nome do cliente.");
        }
        //CPF e CEP são guardados só com numeros
        c.setCpf(c.getCpf() == null ? "" : c.getCpf().replaceAll("\\D", ""));
        c.setCep(c.getCep() == null ? "" : c.getCep().replaceAll("\\D", ""));
        if (c.getCpf().length() != 11) 
        {
            throw new RuntimeException("O CPF precisa ter 11 números.");
        }
        if (c.getId() == 0) 
        {
            dao.inserir(c);
        } 
        else 
        {
            dao.alterar(c);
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
            throw new RuntimeException("Somente o administrador pode acessar os clientes.");
        }
    }
}
