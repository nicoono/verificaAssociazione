/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package associazione;

/**
 *
 * @author onorati.nicolo
 */
public class Docente {
    
    private String nome,materia,docente, aula;
    
    public Docente(String nome, String materia){
        this.nome=nome;
        this.materia=materia;
    }
    
    public void assegnaAula(Aula aula){
        
    }
    

    public void rimuoviAula(){
        
    }
    
     @Override
    public String toString() {
        return "Docente{" + "nome='" + nome + '\'' +", materia='" + materia +'}';
    }
    
}
