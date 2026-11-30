/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

import agenda.entidades.Compromisso;
import java.util.List;

/**
 *
 * @author eric_dias
 */
public interface ICRUDcompromisso {
    Compromisso inserir(Compromisso cm);
    Compromisso alterar(Compromisso cm);
    void deletar(int id);
    Compromisso consultar(int id);
    List<Compromisso> consultar();   
}
