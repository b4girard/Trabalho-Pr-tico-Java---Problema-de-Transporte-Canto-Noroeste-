/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;


import java.util.ArrayList;
import java.util.List;
import problema.pkgdo.transporte.model.*;

/**
 *
 * @author isadg
 */
public class CantoNoroeste {
    private final ProblemaTransporte problema;
    private final int[][] alocacao;
    private final List<Passo> passos = new ArrayList<>();
    
    public CantoNoroeste(ProblemaTransporte problema){
        this.problema = problema;
        
       
        alocacao = new int [problema.getOrigens().length][problema.getDestinos().length];
        
    }

    public ProblemaTransporte getProblema() {
        return problema;
    }

    public int[][] getAlocacao() {
        return alocacao;
    }

    public List<Passo> getPassos() {
        return passos;
    }
    
    public void calcular() {
    int i = 0;
    int j = 0;
    
    
    passos.clear();

   
    int[] ofertasTemporarias = new int[problema.getOrigens().length];
    for (int k = 0; k < ofertasTemporarias.length; k++) {
        ofertasTemporarias[k] = problema.getOrigens()[k].getOferta();
    }

    int[] demandasTemporarias = new int[problema.getDestinos().length];
    for (int k = 0; k < demandasTemporarias.length; k++) {
        demandasTemporarias[k] = problema.getDestinos()[k].getDemanda();
    }

    while (i < problema.getOrigens().length && j < problema.getDestinos().length) {
      
        int min = Math.min(ofertasTemporarias[i], demandasTemporarias[j]);

        alocacao[i][j] = min;
        passos.add(new Passo(i, j, min));

        ofertasTemporarias[i] -= min;
        demandasTemporarias[j] -= min;

        if (ofertasTemporarias[i] == 0) {
            i++;
        }
        if (j < problema.getDestinos().length && demandasTemporarias[j] == 0) {
            j++;
        }
    }
    }}

            
          
