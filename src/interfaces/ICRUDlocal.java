/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import agenda.entidades.Local;
import java.util.List;

/**
 *
 * @author eric_dias
 */
public interface ICRUDlocal {
    Local inserir(Local lc);
    Local alterar(Local lc);
    void deletar(int id);
    Local consultar(int id);
    List<Local> consultar();  
}
