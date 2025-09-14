public class Animal {
    public String especie;
    public String porte;
    public int idade;
    public String sexo;

    public void comer(String comida) {
        System.out.printf("O %s comeu %s\n", this.especie, comida);
    }

    public void dormir() {
        System.out.printf("O %s dormiu\n", this.especie);
    }

    @Override
    public String toString() {
        return String.format("<Animal: especie=%s, idade=%d>",especie, idade);
    }
}
