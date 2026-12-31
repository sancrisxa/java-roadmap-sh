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
        String formatoPagamento = "PIX";
        boolean pedidoAtivo = false;
        final BigDecimal DESCONTO_500 = BigDecimal.valueOf(0.1);
        final BigDecimal DESCONTO_200 = BigDecimal.valueOf(0.05);
        final BigDecimal DESCONTO_VIP = BigDecimal.valueOf(0.05);
        final BigDecimal DESCONTO_CUPOM = BigDecimal.valueOf(0.05);
        BigDecimal valorFinal = BigDecimal.ZERO;

    

        if (valorPedido.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Valor do pedido não pode ser negativo");
        }

        if (quantidadeProdutos < 0) {
            throw new IllegalArgumentException("Quantidade de produtos não pode ser negativa");
        }

        pedidoAtivo = true;

        if (pedidoAtivo == false) {
            throw new IllegalArgumentException("Formato de pagamento não pode ser nulo ou vazio");
        }
        valorPedido = BigDecimal.valueOf(200);
        quantidadeProdutos = 2;

        BigDecimal valorTotalPedido = valorPedido.multiply(BigDecimal.valueOf(quantidadeProdutos));
        
        if (valorTotalPedido.compareTo(BigDecimal.valueOf(500)) > 0) {
            valorFinal = valorTotalPedido.subtract(valorTotalPedido.multiply(DESCONTO_500));

        }

         if (valorTotalPedido.compareTo(BigDecimal.valueOf(200)) > 0) {
            valorFinal = valorTotalPedido.subtract(valorTotalPedido.multiply(DESCONTO_200));

        }

        if (clienteVip) {
            valorFinal = valorTotalPedido.subtract(valorTotalPedido.multiply(DESCONTO_VIP));
        }

        if (cupomValido) {
            valorFinal = valorTotalPedido.subtract(valorTotalPedido.multiply(DESCONTO_CUPOM));
        }

        System.out.println("Valor final do pedido: " + valorFinal);

    }

}