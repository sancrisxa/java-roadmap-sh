import java.math.BigDecimal;

/**
 * OrderDiscountCalculator
 */
public class OrderDiscountCalculator {

    public static void main(String[] args) {
        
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
        double descontoFinal = 0.00;

        formatoPagamento = PIX;
        pedidoAtivo = true;
        valorPedido = BigDecimal.valueOf(600);
        cupomValido = false;
        clienteVip = false;
        quantidadeProdutos = 1;
        BigDecimal valorTotalPedido = valorPedido.multiply(BigDecimal.valueOf(quantidadeProdutos));
        BigDecimal valorTotalComDesconto = BigDecimal.ZERO;

        if (valorPedido.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do pedido não pode ser negativo");
        }

        if (quantidadeProdutos < 0) {
            throw new IllegalArgumentException("Quantidade de produtos não pode ser negativa");
        }

        if (pedidoAtivo == false) {
            throw new IllegalArgumentException("Formato de pagamento não pode ser nulo ou vazio");
        }

        if (valorTotalPedido.compareTo(BigDecimal.valueOf(500)) > 0) {
            descontoFinal += DESCONTO_500.doubleValue();
        }

         if (valorTotalPedido.compareTo(BigDecimal.valueOf(200)) > 0) {
            descontoFinal += DESCONTO_200.doubleValue();
        }

        if (clienteVip) {
            descontoFinal += DESCONTO_VIP.doubleValue();
        }

        if (cupomValido) {
            descontoFinal += DESCONTO_CUPOM.doubleValue();
        }

        if (formatoPagamento.equals(PIX)) {
            descontoFinal += DESCONTO_PIX.doubleValue();
        }

    
        if (descontoFinal > 0.20) {
            valorTotalComDesconto = valorTotalPedido.multiply(BigDecimal.valueOf(1 - 0.20));
        } else {
            valorTotalComDesconto = valorTotalPedido.multiply(BigDecimal.valueOf(1 - descontoFinal));
        }
       
        System.out.println("Situação do pedido: " + pedidoAtivo); 
        System.out.println("Valor sem desconto: " + valorPedido.multiply(BigDecimal.valueOf(quantidadeProdutos)));
        System.out.println("valor com desconto: " + valorTotalComDesconto);
        System.out.println("Desconto final do pedido: " + descontoFinal);

    }

}