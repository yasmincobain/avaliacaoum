import java.util.Scanner;

public class CalculadoraMediaAritmetica {
    public static void main(String[] args) {
        // Inicializa o Scanner para ler a entrada do usuário
        Scanner scanner = new Scanner(System.in);
        
        // Variáveis para o cálculo
        double soma = 0;
        int quantidade = 0;
        double numero;

        System.out.println("--- Calculadora de Média Aritmética ---");
        System.out.println("Digite os números (digite '0' para calcular a média e finalizar):");

        // Loop para ler os números até que '0' seja digitado
        do {
            System.out.print("Número: ");
            
            // Verifica se a próxima entrada é um número double
            if (scanner.hasNextDouble()) {
                numero = scanner.nextDouble();
                
                // Se o número for 0, saímos do loop, mas 0 não deve ser incluído na soma/contagem
                if (numero == 0 && quantidade > 0) {
                    break;
                } else if (numero == 0 && quantidade == 0) {
                     // Se o primeiro número digitado for 0
                    System.out.println("Nenhum número foi inserido. A média é 0.");
                    scanner.close();
                    return; // Encerra o programa
                }
                
                soma += numero; // Adiciona o número à soma
                quantidade++;   // Incrementa a quantidade de números
            } else {
                // Trata a entrada inválida (não numérica)
                String entradaInvalida = scanner.next();
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }

        } while (true); // Loop infinito, sai apenas com 'break'

        // Fecha o scanner após a leitura
        scanner.close();

        // 1. **Fórmula da Média Aritmética:** Soma de todos os valores / Quantidade de valores
        if (quantidade > 0) {
            double media = soma / quantidade;
            
            System.out.println("\n--- Resultado ---");
            System.out.printf("Soma total: %.2f\n", soma);
            System.out.println("Quantidade de números: " + quantidade);
            System.out.printf("A Média Aritmética é: %.2f\n", media);
        } else {
            // Caso, por algum motivo, a quantidade seja 0 (Embora o tratamento do '0' já evite isso)
            System.out.println("Nenhum número foi inserido. Não é possível calcular a média.");
        }
    }
}