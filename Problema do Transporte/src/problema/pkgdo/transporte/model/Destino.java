/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problema.pkgdo.transporte.model;

/**
 *
 * @author isadg
 */
public class Destino {
    private String nome;
    private int demanda;
    
    public Destino(String nome, int demanda){
        this.nome = nome;
        this.demanda = demanda;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDemanda() {
        return demanda;
    }

    public void setDemanda(int demanda) {
        if (demanda < 0 ){
            throw new IllegalArgumentException("Demanda não pode ser negativa");
        }
        this.demanda = demanda;
    }
    
    /*Como vai aparecer na interface*/
    @Override
    public String toString(){
        return nome + " (" + demanda + ")";
    }
    
}
