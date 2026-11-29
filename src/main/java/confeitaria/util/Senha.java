/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package confeitaria.util;

import org.mindrot.jbcrypt.BCrypt;
/**
 *
 * @author vector
 */
public class Senha 
{
    //Cadastro / troca de senha e transforma em hash para guardar no banco
    public static String gerarHash(String senha) 
    {
        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }
    //confere a senha digitada com o hash que ta no banco
    public static boolean conferir(String senhaDigitada, String hashDoBanco) 
    {
        try 
        {
            return BCrypt.checkpw(senhaDigitada, hashDoBanco);
        } 
        catch (IllegalArgumentException e) 
        {
            return false;//hash do banco com formato invalido
        }
    }
}
