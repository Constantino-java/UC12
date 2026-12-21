public class ExemplosConversoes {
    public static void main(String[] args) {
        int quantidade = 10;
        double quantidadeDecimal = quantidade; // Conversão implícita (int para double).

        double preco = 99.90;
        int precoInteiro = (int) preco; // Casting explícito: descarta a parte decimal.

        String idadeTexto = "18";
        int idade = Integer.parseInt(idadeTexto);

        String precoTexto = "150.75";
        double precoConvertido = Double.parseDouble(precoTexto);

        String quantidadeTexto = String.valueOf(quantidade);

        System.out.println("Conversão implícita: " + quantidadeDecimal);
        System.out.println("Casting explícito: " + precoInteiro);
        System.out.println("Parse para inteiro: " + idade);
        System.out.printf(java.util.Locale.forLanguageTag("pt-BR"),
                "Parse para double: R$ %.2f%n", precoConvertido);
        System.out.println("Número para texto: " + quantidadeTexto);
    }
}
