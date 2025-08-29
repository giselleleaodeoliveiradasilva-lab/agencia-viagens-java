package agencia.de.viagensatividade1;


    public class PacoteDeViagem {
    public Transporte transporte;
    public Hospedagem hospedagem;
    public String destino;
    public int quantidadeDias;
    public float margemLucroPorcentagem ; 
    public float taxasAdicionais ; 

    public PacoteDeViagem(Transporte transporte, Hospedagem hospedagem, String destino, int quantidadeDias) {
        this.transporte = transporte;
        this.hospedagem = hospedagem;
        this.destino = destino;
        this.quantidadeDias = quantidadeDias;
        this.margemLucroPorcentagem = 0.0f; 
        this.taxasAdicionais = 0.0f; 
    }

    public float definirMargemLucro(float porcentagem) {
       return this.margemLucroPorcentagem = (this.hospedagem.valorDiaria * porcentagem)/100;
    }
    public void definirTaxasAdicionais(float valor) {
        this.taxasAdicionais = valor;
    }

    public float calcularTotalHospedagem() {
    return this.hospedagem.valorDiaria * this.quantidadeDias;
    }

    
    
    public float obterTotalPacoteDolarCalculado() {
        float totalHospedagem = calcularTotalHospedagem();
       
        float subtotal = this.transporte.valor + totalHospedagem ;

        float valorDoLucro = definirMargemLucro(5); 
      
        float totalFinal = subtotal - valorDoLucro - this.taxasAdicionais;

        return totalFinal;
    }

   
    public void exibirTotalPacoteDolar() {
        float totalFinal = obterTotalPacoteDolarCalculado(); 

        System.out.println("\n--- Detalhes do Pacote de Viagem ---");
        System.out.println("Destino: " + destino);
        System.out.println("Duração: " + quantidadeDias + " dias");
        System.out.println("------------------------------------");
        transporte.descrever();
        hospedagem.descrever();

        
        System.out.println("  Total Hospedagem: U$" + String.format("%.2f", calcularTotalHospedagem()));
        System.out.println("  Taxas Adicionais: U$" + String.format("%.2f", taxasAdicionais));
        System.out.println("  Margem de Lucro (" + (margemLucroPorcentagem * 100) + "%): U$" + String.format("%.2f", calcularLucro(transporte.obterValor() + calcularTotalHospedagem() + taxasAdicionais)));
        System.out.println("  TOTAL DO PACOTE (Dólar): U$" + String.format("%.2f", totalFinal));
        System.out.println("------------------------------------");
    }

        public float obterTotalPacoteDolar() {
        return obterTotalPacoteDolarCalculado();
    }
    
    }
    
    

    