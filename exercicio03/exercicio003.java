class DivisaoPorZeroException extends Exception {
    public DivisaoPorZeroException(String mensagem) {
        super(mensagem);
    }
}


public class exercicio003 {


    public static double dividir(int a, int b) throws DivisaoPorZeroException {
        if (b == 0) {
            throw new DivisaoPorZeroException("Nao e possivel dividir um numero por zero.");
        }
        return (double) a / b;
    }


    public static void main(String[] args) {
        try {
            double resultado1 = dividir(10, 2);
            System.out.println("Resultado de 10 / 2: " + resultado1);


            double resultado2 = dividir(5, 0);
            System.out.println("Resultado de 5 / 0: " + resultado2);


        } catch (DivisaoPorZeroException e) {
            System.out.println("Erro na operacao: " + e.getMessage());
        }
    }
}

