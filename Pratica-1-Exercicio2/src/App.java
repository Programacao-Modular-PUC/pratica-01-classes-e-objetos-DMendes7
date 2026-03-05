import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Sobrenome: ");
        String sob = sc.nextLine();

        System.out.print("Idade: ");
        int idade = sc.nextInt();

        System.out.print("Altura (ex: 1,75): ");
        double alt = sc.nextDouble();

        System.out.print("Peso (ex: 70,5): ");
        double peso = sc.nextDouble();

        Pessoa p = new Pessoa(nome, sob, idade, alt, peso);
        double imc = p.CalculaIMC();

        System.out.println("IMC: " + String.format("%.2f", imc));
        System.out.println("Classificacao: " + p.InformaObesidade());

        sc.close();
    }
}
