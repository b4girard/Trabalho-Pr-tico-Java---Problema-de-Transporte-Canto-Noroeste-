/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problema.pkgdo.transporte.model;

/**
 *
 * @author isadg
 */
public class Origem {
    private String nome;
    private int oferta;
    
    public Origem(String nome, int oferta){
        this.nome = nome;
        this.oferta = oferta;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getOferta() {
        return oferta;
    }

    public void setOferta(int oferta) {
        if (oferta < 0 ){
            throw new IllegalArgumentException("Oferta não pode ser negativa");
        }
        this.oferta = oferta;
    }
    
    @Override
    public String toString(){
        return nome + " (" + oferta + ")";
    }
    
}
