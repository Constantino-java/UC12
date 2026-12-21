import java.util.LinkedList;

public class ExercicioLinkedListCidades {
    public static void main(String[] args) {
        LinkedList<String> cidades = new LinkedList<>();

        cidades.add("Porto Alegre");
        cidades.add("Canoas");
        cidades.add("Gravataí");
        cidades.add("Viamão");
        cidades.add("Novo Hamburgo");

        System.out.println("=== LISTA DE CIDADES ===");
        exibirCidades(cidades);

        cidades.remove("Gravataí");

        System.out.println("\n=== LISTA APÓS REMOÇÃO ===");
        exibirCidades(cidades);
        System.out.println("Quantidade restante: " + cidades.size());
    }

    private static void exibirCidades(LinkedList<String> cidades) {
        for (int i = 0; i < cidades.size(); i++) {
            System.out.println((i + 1) + ". " + cidades.get(i));
        }
    }
}
