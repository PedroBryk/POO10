class IdadeInvalidaException extends Exception {
    public IdadeInvalidaException(String mensagem) {
        super(mensagem);
    }
}


public class exercicio002 {


    public static void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException {
        if (idade < 18) {
            throw new IdadeInvalidaException("Idade invalida. O usuario deve ter no minimo 18 anos.");
        }
       
        System.out.println("Usuario " + nome + " cadastrado com sucesso!");
    }


    public static void main(String[] args) {
        try {
            System.out.println("Tentando cadastrar o primeiro usuario");
            cadastrarUsuario("Maria", 25);


            System.out.println("\nTentando cadastrar o segundo usuario");
            cadastrarUsuario("Pedro", 16);


        } catch (IdadeInvalidaException e) {
            System.out.println("Erro ao cadastrar: " + e.getMessage());
        }
    }
}

