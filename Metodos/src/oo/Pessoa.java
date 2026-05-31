package oo;

public class Pessoa {
	String nome;
	int idade;
	void apresentar() {
		System.out.println("Meu nome é " + nome);
		System.out.println("idade:"+ idade);
		
	}


public static void main(String[] args) {
	Pessoa p1 = new Pessoa();
	p1.nome = "Fernanda";
	p1.idade = 16;
	p1.apresentar();
}
}