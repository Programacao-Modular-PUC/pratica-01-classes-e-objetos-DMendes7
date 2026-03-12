import java.util.Calendar;

public class Pessoa {
    private String nome;
    private String sobrenome;
    private int idade;
    private double altura;
    private double peso;
    private double imc;
    private Data dataNasc;

    public Pessoa(String nome, String sobrenome, double altura, double peso, Data dataNasc) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.altura = altura;
        this.peso = peso;
        this.dataNasc = dataNasc;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public double getAltura() { return altura; }
    public void setAltura(double altura) { this.altura = altura; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public double getImc() { return imc; }
    public void setImc(double imc) { this.imc = imc; }

    public Data getDataNasc() { return dataNasc; }
    public void setDataNasc(Data dataNasc) { this.dataNasc = dataNasc; }

    public int calculaIdade() {
        Calendar hoje = Calendar.getInstance();
        int anoAtual = hoje.get(Calendar.YEAR);
        int mesAtual = hoje.get(Calendar.MONTH) + 1;
        int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);

        idade = anoAtual - dataNasc.ano;
        if (mesAtual < dataNasc.mes || (mesAtual == dataNasc.mes && diaAtual < dataNasc.dia)) {
            idade--;
        }
        return idade;
    }

    public double CalculaIMC() {
        imc = peso / (altura * altura);
        return imc;
    }

    public String InformaObesidade() {
        if (imc < 18.5)
            return "Abaixo do peso";
        else if (imc < 25)
            return "Peso normal";
        else if (imc < 30)
            return "Sobrepeso";
        else if (imc < 35)
            return "Obesidade Grau I";
        else if (imc < 40)
            return "Obesidade Grau II";
        else
            return "Obesidade Grau III (Morbida)";
    }
}
