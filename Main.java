import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculator App");
        
        // Captura das entradas
        double num1 = scanner.nextDouble();
        double num2 = scanner.nextDouble(); 

        // Processamento das operações
        double sum = num1 + num2;
        double difference = num1 - num2;
        double product = num1 * num2;
        double quotient = num1 / num2;

        // Saída formatada (2 casas decimais)
        System.out.printf("Sum: %.2f\n", sum);
        System.out.printf("Difference: %.2f\n", difference);
        System.out.printf("Product: %.2f\n", product);
        System.out.printf("Quotient: %.2f\n", quotient);

        // Liberação do recurso do Scanner
        scanner.close();
    }
}
