import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        ConsultaMoeda consulta = new ConsultaMoeda();
        int opcao = 0;

        while (opcao != 7) {
            try {
                System.out.println("""
                    ***************************************************
                    1) Dólar => Peso argentino
                    2) Peso argentino => Dólar
                    3) Dólar => Real brasileiro
                    4) Real brasileiro => Dólar
                    5) Dólar => Peso colombiano
                    6) Peso colombiano => Dólar
                    7) Sair
                    Escolha uma opção válida:
                    ***************************************************
                    """);

                opcao = leitura.nextInt();
                if (opcao == 7) break;

                if (opcao < 1 || opcao > 7) {
                    System.out.println("Opção inválida! Escolha de 1 a 7.");
                    continue;
                }

                String base = "", alvo = "";
                switch (opcao) {
                    case 1 -> { base = "USD"; alvo = "ARS"; }
                    case 2 -> { base = "ARS"; alvo = "USD"; }
                    case 3 -> { base = "USD"; alvo = "BRL"; }
                    case 4 -> { base = "BRL"; alvo = "USD"; }
                    case 5 -> { base = "USD"; alvo = "COP"; }
                    case 6 -> { base = "COP"; alvo = "USD"; }
                }

                System.out.println("Digite o valor que deseja converter:");
                double valor = leitura.nextDouble();

                double taxa = consulta.obterTaxa(base, alvo);
                System.out.printf("Valor %.2f [%s] corresponde ao valor final de =>>> %.2f [%s]%n",
                        valor, base, (valor * taxa), alvo);

            } catch (InputMismatchException e) {
                System.out.println("Erro: Você deve digitar apenas números!");
                leitura.nextLine(); // Isso "limpa" o erro do teclado para não travar o loop
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
        System.out.println("Programa encerrado com sucesso.");
    }
}