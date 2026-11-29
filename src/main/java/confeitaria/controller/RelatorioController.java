/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.RelatorioDao;
import java.util.Map;
/**
 *
 * @author vector
 */
public class RelatorioController 
{
    private final RelatorioDao dao = new RelatorioDao();

    public Map<String, Integer> produtosPorCategoria() 
    {
        exigirAdmin();
        return dao.produtosPorCategoria();
    }
    public Map<String, Integer> clientesPorUf() 
    {
        exigirAdmin();
        return dao.clientesPorUf();
    }
    private void exigirAdmin() 
    {
        if (!UsuarioController.souAdmin()) 
        {
            throw new RuntimeException("Somente o administrador pode ver os gráficos.");
        }
    }
    public Map<String, Integer> vendidosPorCategoria() 
    {
        exigirAdmin();
        return dao.vendidosPorCategoria();
    }
    public Map<String, Integer> vendidosPorProduto() 
    {
        exigirAdmin();
        return dao.vendidosPorProduto();
    }
}
