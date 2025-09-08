import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Cadastro do usuário
        System.out.println("Digite o nome do usuário:");
        String nome = sc.nextLine();
        System.out.println("Digite a idade do usuário:");
        int idade = sc.nextInt();
        sc.nextLine(); // Limpar buffer

        Usuario u = new Usuario(nome, idade);

        // Cadastro do evento
        System.out.println("Digite o nome do evento:");
        String nomeEvento = sc.nextLine();
        System.out.println("Digite o endereço do evento:");
        String enderecoEvento = sc.nextLine();
        System.out.println("Digite a categoria do evento:");
        String categoriaEvento = sc.nextLine();

        Evento e = new Evento(nomeEvento, enderecoEvento, categoriaEvento);

        // Exibir informações cadastradas
        System.out.println("\nUsuário: " + u.nome + ", " + u.idade + " anos");
        System.out.println("Evento: " + e.nome + ", " + e.endereco + ", " + e.categoria);
    }
}
