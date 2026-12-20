public class ExemploTryCatchFinally {
    public static void main(String[] args) {
        String valorInformado = "ABC";

        try {
            int quantidade = Integer.parseInt(valorInformado);
            System.out.println("Quantidade informada: " + quantidade);
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Digite um número inteiro.");
        } finally {
            System.out.println("Fim do processamento da conversão.");
        }
    }
}
