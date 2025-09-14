public class Main {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa();
        Pessoa pessoa2 = new Pessoa();

        pessoa1.nome = "Paulo";
        System.out.println(pessoa1);
        pessoa2.nome = "José";
        System.out.println(pessoa2);

        pessoa1.falar(String.format("Olá, %s\n", pessoa2.nome));
        pessoa2.falar(String.format("Olá, %s", pessoa1.nome));

        Veiculo carro = new Veiculo();
        Veiculo moto = new Veiculo();
        Veiculo bicicleta = new Veiculo();
        Veiculo aviao = new Veiculo();
        Veiculo barco = new Veiculo();

        System.out.println(carro);

        carro.cor = "Azul";
        bicicleta.cor = "Verde";
        moto.cor = "Amarelo";
        aviao.cor = "Branco";
        barco.cor = "Vermelho";

        carro.ano = 2016;
        bicicleta.ano = 2021;
        moto.ano = 2020;
        aviao.ano = 2015;
        barco.ano = 2000;

        carro.tipo = "Carro";
        bicicleta.tipo = "Bicicleta";
        moto.tipo = "Moto";
        aviao.tipo = "Avião";
        barco.tipo = "Barco";

        carro.cilindrada = "1000";
        bicicleta.cilindrada = "0";
        moto.cilindrada = "160";
        aviao.cilindrada = "15000";
        barco.cilindrada = "2000";

        carro.andar();
        bicicleta.andar();
        moto.andar();
        aviao.andar();
        barco.andar();

        carro.parar();
        bicicleta.parar();
        moto.parar();
        aviao.parar();
        barco.parar();

        Animal leao = new Animal();
        Animal macaco = new Animal();

        Casa casa = new Casa(2,1,1);

        casa.vetorDePessoas[0] = pessoa1;
        casa.vetorDePessoas[1] = pessoa2;
        casa.vetorDeVeiculos[0] = carro;
        casa.vetorDeAnimais[0] = leao;

        System.out.println(casa);
    }
}
