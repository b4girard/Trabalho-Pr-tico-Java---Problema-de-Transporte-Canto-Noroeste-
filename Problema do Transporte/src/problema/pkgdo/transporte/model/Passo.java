/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problema.pkgdo.transporte.model;

/**
 *
 * @author isadg
 */
public class Passo {
    private final int i;
    private final int j;
    private final int valor;
    
    public Passo(int i, int j, int valor){
        this.i = i;
        this.j = j;
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public int getI() {
        return i;
    }

    public int getJ() {
        return j;
    }
    
}
