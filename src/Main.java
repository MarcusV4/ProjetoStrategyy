import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CalculadoraImposto calculadora = new CalculadoraImposto();

        System.out.println("Escolha um imposto: \n 1 - ICMS \n 2 - IPI \n 3 - ISS");
        int escolha = scanner.nextInt();

        System.out.println("Digite o valor:");
        double valor = scanner.nextInt();

        switch (escolha){
            case 1:
                calculadora.setImposto(new ICMS());
                break;
            case 2:
                calculadora.setImposto(new IPI());
                break;
            case 3:
                calculadora.setImposto(new ISS());
            default:
                System.out.println("Imposto inválido");
                scanner.close();
                return;
        }

        double resultado = calculadora.calcularImposto(valor);
        System.out.println("Imposto calculado: R$" + resultado);

        scanner.close();
    }
}