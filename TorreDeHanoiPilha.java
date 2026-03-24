/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication32;

import java.util.Scanner;
import java.util.Stack;
class HanoiFrame {
    int n;
    char origem, destino, auxiliar;
    int estado;
    public HanoiFrame(int n, char origem,char destino, char auxiliar){
        this.n=n;
        this.origem= origem;
        this.destino=destino;
        this.auxiliar=auxiliar;
        this.estado=0;
    }
}
public class TorreDeHanoiPilha{
    static int contador=0;
    
    public static void hanoiIterativo(int n, char origem, char destino, char auxiliar){
      Stack<HanoiFrame>pilha =new Stack<>();
      pilha.push(new HanoiFrame(n, origem,destino,auxiliar));
      while(!pilha.isEmpty()){
          HanoiFrame atual=pilha.peek();
          if(atual.n==1){
              System.out.println("mover disco 1 de "+atual.origem + " para "+ atual.destino);
              contador++;
              pilha.pop();
          } 
          else if (atual.estado==0){
              atual.estado=1;
              pilha.push(new HanoiFrame(atual.n-1,atual.origem,atual.auxiliar,atual.destino));  
          }else if(atual.estado==1){
              System.out.println("mover disco "+atual.n+" de "+atual.origem+" para "+atual.destino);
              contador++;
              atual.estado=2;
              pilha.push(new HanoiFrame (atual.n-1,atual.auxiliar,atual.destino,atual.origem));             
          }else{
              pilha.pop();
          }
      }
    }
    public static void main(String[] args){
        Scanner Scanner = new Scanner(System.in);
        int numDisco;
        System.out.println("informe o numero de discos: ");
        numDisco = Scanner.nextInt();
        hanoiIterativo(numDisco, 'A','C', 'B');
        System.out.println("\nQuantidade de movimentos: "+contador);
        Scanner.close();
    }
}

