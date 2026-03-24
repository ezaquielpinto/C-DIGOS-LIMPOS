
import java.util.Queue;
import java.util.LinkedList;
class processo{
    String nome;
    int tempo;
    public processo(String nome, int tempo){
        this.nome=nome;
        this.tempo=tempo;
    }
}
public class FilaCircularProcessos {
   public static void main (String[] args){
       Queue<processo> fila= new LinkedList <>();
       fila.offer(new processo("p1", 10));
        fila.offer(new processo("p2", 5));
         fila.offer(new processo("p3", 8));
         int quantum = 4;
         
         while(!fila.isEmpty()){
             processo p = fila.poll();
             System.out.println("Executando "+p.nome);
             if(p.tempo <=quantum){
                 System.out.println(p.nome+" finalizado");
             }
             else{
                 p.tempo -=quantum;
                 System.out.println(p.nome+" restante: "+p.tempo);
                 fila.offer(p);
             }
             System.out.println("=====:::::::::::::::::::::::::::::::::=====");
         }
         System.out.println("todos os processos foram executados");
        
   } 
}