package oo;

 class Carro {
	String marca;
	String modelo;
	int ano;
	void apresentar () {
		System.out.println("A marca do carro é:" + marca);
		System.out.println("O modelo do carro é"+ modelo);
		System.out.println("O ano do carro é" + ano);
		
	}

}
 class Main {
	public static void main(String [] args) {
		Carro c1 = new Carro();
		c1.marca="Volkswagem";
		c1.modelo="fox";
		c1.ano=2022;
		c1.apresentar();
		
		
	}
}
