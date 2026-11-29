/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.controller;

import confeitaria.dao.LogDao;
import confeitaria.model.LogAuditoria;
import java.util.List;
/**
 *
 * @author vector
 */
public class AuditoriaController 
{

    private final LogDao dao = new LogDao();

    //tabela vazia ("") = todas as tabelas
    public List<LogAuditoria> listar(String tabela) 
    {
        UsuarioController.exigirAdmin("auditoria", "Somente o administrador pode ver a auditoria.");
        return dao.listar(tabela);
    }
}
