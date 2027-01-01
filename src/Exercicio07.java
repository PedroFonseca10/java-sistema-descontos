import java.util.Scanner;

public class Exercicio07 {
    public Exercicio07() {
    }

    public static void main(String[] args) {
        System.out.print("============================\n");
        System.out.print("SISTEMA DE DESCONTOS\n");
        System.out.print("============================\n");
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o nome do Cliente: ");
        String nome = teclado.nextLine();
        System.out.print("Digite o valor da compra: ");
        double valorCompra = teclado.nextDouble();
        teclado.close();
        int percentualDesconto;
        if (valorCompra < (double)100.0F) {
            percentualDesconto = 0;
        } else if (valorCompra < (double)300.0F) {
            percentualDesconto = 5;
        } else if (valorCompra < (double)500.0F) {
            percentualDesconto = 10;
        } else if (valorCompra < (double)1000.0F) {
            percentualDesconto = 15;
        } else {
            percentualDesconto = 20;
        }

        double valorDesconto = valorCompra * (double)percentualDesconto / (double)100.0F;
        double valorFinal = valorCompra - valorDesconto;
        System.out.print("==============================\n");
        System.out.print("COMPROVANTE DE COMPRA\n");
        System.out.print("==============================\n");
        System.out.printf("Cliente: %s%n", nome);
        System.out.printf("Valor original: %.2f%n", valorCompra);
        System.out.printf("Desconto aplicado: %d%%%n", percentualDesconto);
        System.out.printf("Valor econimizado: R$ %.2f%n", valorDesconto);
        System.out.printf("Valor Final: %.2f%n", valorFinal);
    }
}
