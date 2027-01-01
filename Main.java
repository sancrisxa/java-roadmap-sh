public class Main {
    public static void main(String[] args) {
        OrderDiscountCalculator orderDiscountCalculator = new OrderDiscountCalculator();

        orderDiscountCalculator.criarPedido();
        orderDiscountCalculator.validacao();
        orderDiscountCalculator.descontoAplicado();
        orderDiscountCalculator.exibirResultado();
    }
}
