import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("🐾 Bem-vindo ao Pet Diary!");
        System.out.println("A vida do seu pet organizada em um só lugar.\n");

        System.out.print("Digite o nome do pet: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a espécie: ");
        String especie = scanner.nextLine();

        System.out.print("Digite a raça: ");
        String raca = scanner.nextLine();

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        Pet pet = new Pet(nome, especie, raca, idade);

        System.out.println("\n✅ Pet cadastrado com sucesso!");

        pet.mostrarInformacoes();

        scanner.close();
    }

    private static class Pet {
        public Pet(String nome, String especie, String raca, int idade) {
        }

        public void mostrarInformacoes() {
        }
    }
}
