import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TrianguloRetangulo t = new TrianguloRetangulo();

        System.out.print("Digite o cateto 1: ");
        t.c1 = sc.nextDouble();

        System.out.print("Digite o cateto 2: ");
        t.c2 = sc.nextDouble();

        double hip = t.CalculaHipotenusa();
        double area = t.CalculaArea();

        System.out.println("Hipotenusa: " + hip);
        System.out.println("Area: " + area);

        sc.close();
    }
}
