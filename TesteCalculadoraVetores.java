import java.util.Arrays;

public class TesteCalculadoraVetores {
    public static void main(String[] args) {
        double[] v1 = {1.0, 2.0, 3.0};
        double[] v2 = {4.0, 5.0, 6.0};

        System.out.println("Vetor 1: " + Arrays.toString(v1));
        System.out.println("Vetor 2: " + Arrays.toString(v2));

        // Testando soma
        double[] soma = VetorUtils.soma(v1, v2);
        System.out.println("Soma: " + Arrays.toString(soma));

        // Testando subtração
        double[] subtracao = VetorUtils.subtracao(v1, v2);
        System.out.println("Subtração: " + Arrays.toString(subtracao));

        // Testando produto escalar
        double produto = VetorUtils.produtoEscalar(v1, v2);
        System.out.println("Produto Escalar: " + produto);

        // Testando exceção com vetores de tamanhos diferentes
        double[] v3 = {7.0, 8.0};
        System.out.println("\nTestando exceção com vetores de tamanhos diferentes...");
        try {
            VetorUtils.soma(v1, v3);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao tentar somar vetores: " + e.getMessage());
        }
    }
}
