package oo;

public class Estudante {

private String nome;
private int idade;
public Estudante (String nome, int idade) {
	this.nome = nome;
	this.idade= idade;
}
	public String getNome() {
		return nome;
	}
	public int getIdade(){
		return idade;
	}
	public void setIdade(int novaIdade) {
		if(novaIdade >0 && novaIdade<120) {
			idade = novaIdade;
		}else {
			System.out.println("Idade inválida");
		}
	}
	public static void main(String [] args) {
		Estudante estudante = new Estudante("Fernanda", 16);
		System.out.println("Idade atual:" + estudante.getIdade());
		estudante.setIdade(-5);
		System.out.println("idade:" + estudante.getIdade());
		estudante.setIdade(150);
		System.out.println("Idade" + estudante.getIdade());
		estudante.setIdade(18);
		System.out.println("Idade:" + estudante.getIdade());
		
		
	}
	
}
