package agencia.de.viagensatividade1;

public class Hospedagem {

    String descricao;
    float valorDiaria;
    

    public Hospedagem(String descricao, float valorDiaria) {
        this.descricao = descricao;
        this.valorDiaria = valorDiaria;

    }

    public float calcularValorDiaria(int numeroDias) {
        return this.valorDiaria * numeroDias;
    }
    
   

    public void descrever() {
        System.out.println("Exibir Informações sobre Hospedagens:\n");
        System.out.println("Descrição da hospedagem : " + descricao);
        System.out.println("valorDiaria:"+String.format("%.2f",valorDiaria));
        System.out.println("\n");
    }
}
