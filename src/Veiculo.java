public class Veiculo {
    public String tipo;
    public String cor;
    public int ano;
    public String cilindrada;

    public void andar() {
        System.out.printf("O %s andou.\n", this.tipo);
    }

    public void parar() {
        System.out.printf("O %s freiou.\n", this.tipo);
    }

    @Override
    public String toString() {
        return String.format("<Veiculo: tipo=%s, cor=%s>",tipo, cor);
    }
}
