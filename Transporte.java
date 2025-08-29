package agencia.de.viagensatividade1;

public class Transporte {

    String tipo;
    float valor;//dolar
    
    //metodos//
    
    public Transporte(){
    }

    public Transporte(String tipo, float valor) {
        this.tipo= tipo;
        this.valor=valor;

    }
public void descrever(){
    System.out.println("Exibir informações sobre Transportes:\n");
    System.out.println("Transporte:"+tipo);
    System.out.println("Passagem:"+String.format("%.2f", valor));
    System.out.println("\n");
}
public float obterValor(){
   return valor;
}
}
