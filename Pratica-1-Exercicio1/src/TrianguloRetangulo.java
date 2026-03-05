public class TrianguloRetangulo {
    double h;
    double c1;
    double c2;

    public double CalculaHipotenusa() {
        h = Math.sqrt(Math.pow(c1, 2) + Math.pow(c2, 2));
        return h;
    }

    public double CalculaArea() {
        return (c1 * c2) / 2;
    }
}
