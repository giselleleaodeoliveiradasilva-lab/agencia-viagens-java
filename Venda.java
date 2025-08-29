package agencia.de.viagensatividade1;

public class Venda {

    String nomeCliente;
    String formaPagamento;
    PacoteDeViagem pacoteDeViagem;

    //Metodo construtorString
    public Venda(String nomeCliente, String formaPagamento, PacoteDeViagem pacoteDeViagem) {
        this.nomeCliente = nomeCliente;
        this.formaPagamento = formaPagamento;
        this.pacoteDeViagem =pacoteDeViagem;
        
    }
    //Metodo para converter dolar em real
    public float converterDolarParaReal(float cotacaoDolar){
       
        float totalEmDolar =  this.pacoteDeViagem.obterTotalPacoteDolarCalculado();
       
       return totalEmDolar * cotacaoDolar;
        
    }
   public void exibirDetalhesVenda(float cotacaoDolar){
            System.out.println("Detalhes da venda");
            System.out.println("Cliente"+nomeCliente);
            System.out.println("Forma de pagamento"+formaPagamento);
            System.out.println("Pacote adqurido");
            
                     
           float totalDolar= pacoteDeViagem.obterTotalPacoteDolar();
           float totalReal =converterDolarParaReal(cotacaoDolar);
           
            
           System.out.println("Cotação do Dólar utilizada: R$" + String.format("%.2f", cotacaoDolar));
                   System.out.println("TOTAL DO PACOTE (Dolar): R$" + String.format("%.2f", this.pacoteDeViagem.obterTotalPacoteDolarCalculado()));
        System.out.println("TOTAL DO PACOTE (Reais): R$" + String.format("%.2f", totalReal));
        System.out.println("==========================");
    }
   }

