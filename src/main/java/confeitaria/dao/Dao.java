/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.dao;

import java.util.List;
/**
 *
 * @author vector
 */
//CRUD
public interface Dao<T> 
{
    void inserir(T objeto);

    void alterar(T objeto);

    void excluir(int id);

    List<T> listar();
}
