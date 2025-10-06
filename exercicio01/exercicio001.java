public class exercicio001 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30};


        try {
            System.out.println("Tentando acessar o elemento no indice");
            int valor = numeros[5];
            System.out.println("Valor encontrado: " + valor);
       
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: Voce tentou acessar um indice que nao existe no array!");
       
        } finally {
            System.out.println("Fim do programa.");
        }
    }
}
