/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package problema.pkgdo.transporte.model;

/**
 *
 * @author isadg
 */
public class ProblemaTransporte {
    private int[][] custos;
    private Origem[] origens;
    private Destino[] destinos;
    
    public ProblemaTransporte(int[][] custos, Origem[] origens, Destino[] destinos){
        
        /*Garante que a matriz dos custos é consistente com os numeros de origem e destino*/
        if (custos.length != origens.length) {
            throw new IllegalArgumentException("Linhas != origens");
        }

        if (custos[0].length != destinos.length) {
            throw new IllegalArgumentException("Colunas != destinos");
        }
        
        this.custos = custos;
        this.origens = origens;
        this.destinos = destinos;
    }

    public int[][] getCustos() {
        return custos;
    }

    public Origem[] getOrigens() {
        return origens;
    }

    public Destino[] getDestinos() {
        return destinos;
    }

    
}
