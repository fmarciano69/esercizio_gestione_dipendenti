/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dipendenti;


/**
 *
 * @author marcianof
 */
public abstract class Dipendente {
    private String nome;
    private String cognome;
    private String dipartimento;
    protected double stipendio;
    private String dataAssunzione;

    public Dipendente(String nome, String cognome, String dipartimento, double stipendio, String dataAssunzione) {
        this.nome = nome;
        this.cognome = cognome;
        this.dipartimento = dipartimento;
        this.stipendio = stipendio;
        this.dataAssunzione = dataAssunzione;
    }
    
    public abstract double calcolaStipendio();

    public double getStipendio() {
        return stipendio;
    }
    
    @Override
    public String toString() {
        return "Dipendente{" + "nome=" + nome + ", cognome=" + cognome + ", dipartimento=" + dipartimento + ", stipendio=" + stipendio + ", dataAssunzione=" + dataAssunzione + '}';
    }
    
    
}
