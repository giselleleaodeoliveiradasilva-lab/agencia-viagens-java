package agencia.de.viagensatividade1;

import java.util.Scanner;

public class AgenciaDeViagensAtividade1 {

    public static void main(String[] args) {
        //Informações sobre a classe Transporte//

         Scanner entrada = new Scanner(System.in);
         System.out.print("\nDigite o tipo de transporte: ");
        String tipo=  entrada.nextLine();
         System.out.print("\nDigite o valor do transporte: ");
        float valor =  entrada.nextInt();
        
         Transporte transporte = new Transporte(tipo, valor);
         entrada = new Scanner(System.in);
         
       System.out.print("\nDigite a descricao da hospedagem: ");
        String descricao=  entrada.nextLine();
         System.out.print("\nDigite o valor da hospedagem: ");
        float valorH =  entrada.nextInt();
       
      
        Hospedagem quarto = new Hospedagem(descricao, valorH);
        entrada = new Scanner(System.in);
        
        System.out.print("\nDigite o destino ");
        String destino=  entrada.nextLine();
         System.out.print("\nDigite quantidade de dias: ");
        int quantidadeDias =  entrada.nextInt();

       PacoteDeViagem pacoteCriado = new PacoteDeViagem(transporte, quarto, destino, quantidadeDias);
       entrada = new Scanner(System.in);
       
        System.out.print("\nDigite a porcentagem  ");
        float porcentagem=  entrada.nextInt();
        
         pacoteCriado.definirMargemLucro(porcentagem);
     
         System.out.print("\nDigite a taxa  ");
        float taxa=  entrada.nextInt();
        
         pacoteCriado.definirTaxasAdicionais(taxa);
         
         entrada = new Scanner(System.in);
         
         System.out.print("\nDigite nomeCliente  ");
        String nomeCliente=  entrada.nextLine();
        
        entrada = new Scanner(System.in);
        
        System.out.print("\nDigite a forma Pagamento  ");
        String formaPagamento=  entrada.nextLine();
         
        Venda venda = new  Venda(nomeCliente, formaPagamento, pacoteCriado);
        entrada = new Scanner(System.in);
        
        System.out.print("\nDigite a  cotação do dolar  ");
        float cotacao=  entrada.nextInt();
        
       
       
        venda.exibirDetalhesVenda(cotacao);
        
        
     
        
        
       
     

        
      

    }

}
