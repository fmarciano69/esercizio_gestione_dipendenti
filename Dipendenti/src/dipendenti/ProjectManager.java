/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dipendenti;

/**
 *
 * @author marcianof
 */
public class ProjectManager extends Contabile{
    
    public ProjectManager(String nome, String cognome, String dipartimento, double stipendio, String dataAssunzione) {
        super(nome, cognome, dipartimento, stipendio, dataAssunzione);
    }
    
    @Override
    public double calcolaStipendio(){
        return getStipendio();
    } 
}
