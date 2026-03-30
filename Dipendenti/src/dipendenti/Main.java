/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dipendenti;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author marcianof
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args){
        String filename = "dipendenti.csv";
        ArrayList <Dipendente> persone = new ArrayList();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            br.readLine();
            while((line = br.readLine()) != null){
                System.out.println("Linea " + line + ": ");
                String[] info = line.split(",");
                
                String id = info[0];
                String nome = info[1];
                String cognome = info[2];
                String role = info[3];
                String dipartimento = info[4];
                Double stip = Double.valueOf(info[5]);
                String dass = info[6];
                
                System.out.println("Ruolo: " + role);
                
                if(role.equals("Sviluppatore")){
                    persone.add(new Sviluppatore(nome, cognome, dipartimento,stip,dass));
                    System.out.println("Stipendio: " + stip);
                }
                
                if(role.equals("Contabile")){
                    persone.add(new Contabile(nome, cognome, dipartimento,stip,dass));
                    System.out.println("Stipendio: " + stip);
                }
                
                if(role.equals("Project Manager")){
                    persone.add(new ProjectManager(nome, cognome, dipartimento,stip,dass));
                    System.out.println("Stipendio: " + stip);
                }
            }
        }
        catch (IOException e){
            System.out.println("Errore: " + e.getMessage());
        }
    } 
}
