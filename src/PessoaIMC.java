public class PessoaIMC {

    private String nome;
    private double peso;
    private double altura;

    public PessoaIMC(String nome, double peso, double altura) {
        this.nome = nome;
        this.peso = peso;
        this.altura = altura;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if (altura <= 0) {
            this.altura = 1.5;
        } else {
            this.altura = altura;
        }
    }

    public double calcularIMC() {
        return this.peso / (this.altura * this.altura);

    }

    public void resultadoIMC() {
        double imc = calcularIMC();

        if (imc < 18.5) {
            System.out.println("O IMC está abaixo do peso!");
        } else if (imc <= 24.9) {
            System.out.println("Peso Normal!");
        } else if (imc <= 29.9) {
            System.out.println("Sobrepeso!");
        } else {
            System.out.println("Obesidade!");
        }
    }
}