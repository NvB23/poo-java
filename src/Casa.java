import java.util.Arrays;

public class Casa {
    public Pessoa[] vetorDePessoas;
    public Veiculo[] vetorDeVeiculos;
    public Animal[] vetorDeAnimais;

    public Casa() {}

    public Casa(int quantPessoas, int quantVeiculos, int quantAnimais) {
        vetorDePessoas = new Pessoa[quantPessoas];
        vetorDeVeiculos = new Veiculo[quantVeiculos];
        vetorDeAnimais = new Animal[quantAnimais];
    }

    public void mostrarPessoas() {
        for (int i = 0; i < vetorDePessoas.length; i++) {
            System.out.println(vetorDePessoas[i]);
        }
    }

    public void mostrarVeiculos() {
        for (int i = 0; i < vetorDeVeiculos.length; i++) {
            System.out.println(vetorDeVeiculos[i]);
        }
    }

    public void mostrarAnimais() {
        for (int i = 0; i < vetorDeAnimais.length; i++) {
            System.out.println(vetorDeAnimais[i]);
        }
    }

    @Override
    public String toString() {
        System.out.println("=== PESSOAS ===");
        mostrarPessoas();
        System.out.println("=== VEÍCULOS ===");
        mostrarVeiculos();
        System.out.println("=== ANIMAIS ===");
        mostrarAnimais();
        return "";
    }
}
