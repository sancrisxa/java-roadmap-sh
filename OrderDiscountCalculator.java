import java.math.BigDecimal;

/**
 * OrderDiscountCalculator
 */
public class OrderDiscountCalculator {

    BigDecimal valorPedido = BigDecimal.ZERO;
    boolean clienteVip = false;
    boolean cupomValido = false;
    int quantidadeProdutos = 0;
    String formatoPagamento = "";
    boolean pedidoAtivo = false;
    final BigDecimal DESCONTO_500 = BigDecimal.valueOf(0.1);
    final BigDecimal DESCONTO_200 = BigDecimal.valueOf(0.05);
    final BigDecimal DESCONTO_VIP = BigDecimal.valueOf(0.05);
    final BigDecimal DESCONTO_CUPOM = BigDecimal.valueOf(0.05);
    final BigDecimal DESCONTO_PIX = BigDecimal.valueOf(0.02);
    final String PIX = "PIX";
    final String CARTAO = "CARTAO";
    BigDecimal descontoFinal = BigDecimal.ZERO;
    BigDecimal valorTotalComDesconto = BigDecimal.ZERO;
    BigDecimal valorTotalPedido = BigDecimal.ZERO;

    public void validacao() {
        
        if (valorPedido.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Valor do pedido não pode ser negativo");
        }

        if (quantidadeProdutos <= 0) {
            throw new IllegalArgumentException("Quantidade de produtos não pode ser negativa");
        }

        if (formatoPagamento == null || formatoPagamento.isEmpty()) {
            throw new IllegalArgumentException("Formato de pagamento não pode ser nulo ou vazio");
        }

        if (pedidoAtivo == false) {
            throw new IllegalArgumentException("Pedido não está ativo");
        }
    }

    public BigDecimal descontoAplicado() {

         if (valorTotalPedido.compareTo(BigDecimal.valueOf(500)) > 0) {
            descontoFinal = descontoFinal.add(DESCONTO_500);
        }

         if (valorTotalPedido.compareTo(BigDecimal.valueOf(200)) > 0) {
            descontoFinal = descontoFinal.add(DESCONTO_200);
        }

        if (clienteVip) {
            descontoFinal = descontoFinal.add(DESCONTO_VIP);
        }

        if (cupomValido) {
            descontoFinal = descontoFinal.add(DESCONTO_CUPOM);
        }

        switch (formatoPagamento) {
            case PIX:
                descontoFinal = descontoFinal.add(DESCONTO_PIX);
                break;
            case CARTAO:
                break;
            default:
                throw new IllegalArgumentException("Formato de pagamento inválido");
        }

    
        BigDecimal limiteDesconto = new BigDecimal("0.20");
        BigDecimal descontoAplicado = descontoFinal.min(limiteDesconto);

        valorTotalComDesconto = valorTotalPedido.multiply(
            BigDecimal.ONE.subtract(descontoAplicado)
        );

        return valorTotalComDesconto;
    }

    public void criarPedido() {
        
        formatoPagamento = PIX;
        pedidoAtivo = true;
        valorPedido = BigDecimal.valueOf(600);
        cupomValido = false;
        clienteVip = false;
        quantidadeProdutos = 1;
        valorTotalPedido = valorPedido.multiply(BigDecimal.valueOf(quantidadeProdutos));
    }

    public void exibirResultado() {
        System.out.println("Situação do pedido: " + pedidoAtivo); 
        System.out.println("Formato de pagamento: " + formatoPagamento);
        System.out.println("Valor sem desconto: " + valorTotalPedido);
        System.out.println("valor com desconto: " + valorTotalComDesconto);
        System.out.println("Desconto final do pedido: " + descontoFinal);
    }

}