public class Pessoa {
    public String nome;
    public int idade;
    public String genero;
    public double altura;
    public String numeroDoc;

    public void andar() {
        System.out.println("Andando\n");
    }

    public void comer(String comida) {
        System.out.printf("Comendo %s\n", comida);
    }

    public void falar(String frase) {
        System.out.printf("%s: %s\n", this.nome, frase);
    }

    @Override
    public String toString() {
        return String.format("<Pessoa: nome=%s, idade=%d, genero=%s, altura=%.2f, doc=%s> ", nome, idade, genero, altura, numeroDoc);
    }
}
