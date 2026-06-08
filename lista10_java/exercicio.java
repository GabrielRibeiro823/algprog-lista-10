package lista10_java;

public class exercicio {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa(
                "Gabriel",
                20,
                "123.456.789-00",
                "gabriel@email.com"
        );

        Carro carro = new Carro(
                "Toyota",
                "Corolla",
                "Prata",
                "ABC-1234"
        );

        Aluno aluno = new Aluno(
                "João",
                "2026001",
                "ADS",
                9.5
        );

        pessoa.andar();
        pessoa.falar();

        carro.ligar();
        carro.acelerar();

        aluno.estudar();
        aluno.fazerProva();
    }
}

