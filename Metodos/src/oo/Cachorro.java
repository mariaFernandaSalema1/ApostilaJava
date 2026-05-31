package oo;

public class Cachorro {
	String nome;
	String raça;
	
	void latir() {
		System.out.println(nome+" Está latindo:Au Au!");
		
	}
	void comer() {
		System.out.println(nome + " Está comendo");
	}
	public static void main (String[] args) {
		Cachorro meuCachorro = new Cachorro();
		meuCachorro.nome= "Pitoco";
		meuCachorro.raça="Golden";
		System.out.println("Nome:" +meuCachorro.nome);
		System.out.println("Raça:" + meuCachorro.raça);
		meuCachorro.latir();
		meuCachorro.comer();
		
	}

}
