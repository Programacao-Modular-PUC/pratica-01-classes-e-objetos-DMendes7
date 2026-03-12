import java.util.Locale;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        Pessoa[] pessoas = new Pessoa[10];
        int total = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Nome: ");
            String nome = sc.next();

            System.out.print("Sobrenome: ");
            String sob = sc.next();

            System.out.print("Data de nascimento (dd/mm/aaaa): ");
            String dtStr = sc.next();
            String[] partes = dtStr.split("/");
            Data dt = new Data(Integer.parseInt(partes[0]), Integer.parseInt(partes[1]), Integer.parseInt(partes[2]));

            System.out.print("Altura (ex: 1.75): ");
            double alt = sc.nextDouble();

            System.out.print("Peso (ex: 70.5): ");
            double peso = sc.nextDouble();

            Pessoa p = new Pessoa(nome, sob, alt, peso, dt);
            p.calculaIdade();
            p.CalculaIMC();
            pessoas[i] = p;
            total++;

            if (i > 0) {
                String nomeAtual = pessoas[i].getNome() + pessoas[i].getSobrenome();
                String nomeAnt = pessoas[i - 1].getNome() + pessoas[i - 1].getSobrenome();
                if (nomeAtual.equalsIgnoreCase(nomeAnt)) {
                    break;
                }
            }
        }

        System.out.println();
        for (int i = 0; i < total; i++) {
            Pessoa p = pessoas[i];
            System.out.println("Cadastro " + (i + 1) + ":");
            System.out.println("Nome completo: " + p.getNome() + " " + p.getSobrenome());
            System.out.println("Nome de referencia: " + p.getSobrenome() + ", " + p.getNome().toUpperCase());
            System.out.println("Idade: " + p.getIdade());
            System.out.println("Peso: " + p.getPeso());
            System.out.println("Altura: " + p.getAltura());
            System.out.println("IMC: " + String.format(Locale.US, "%.2f", p.getImc()));
            System.out.println("Classificacao: " + p.InformaObesidade());
            System.out.println();
        }

        sc.close();
    }
}
