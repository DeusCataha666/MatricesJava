/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;
import javax.swing.JOptionPane;


public class Matrices {

    int [][] m;
    
    public void CrearMatriz(int f, int c){
        m = new int[f][c];
        for (int fi=0; fi<f; fi++ ){
             for (int ci=0; ci<f; ci++ ){
                m[fi][ci] = Integer.parseInt(JOptionPane.showInputDialog("Candidato: "+(fi+1)+" Mesa: "+(ci+1)));
            }
        }
        JOptionPane.showMessageDialog(null, "No hay mas candidatos");
    }

    public void ConsMatriz(){
        for (int fi=0; fi<m.length; fi++ ){
            for (int ci=0; ci<m[fi].length; ci++ ){
                JOptionPane.showMessageDialog(null, "Resultados del candidatos: "+(fi+1)+" Mesa: "+(ci+1)+" Votos: "+m[fi][ci]);
            }
        }
    }
    
}

