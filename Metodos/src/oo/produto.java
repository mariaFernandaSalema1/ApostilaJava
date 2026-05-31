package oo;

public class produto {
	String nome;
	double preco;
	int estoque; 
	void natura () {
		System.out.println("O nome do produto é:" +nome);
		System.out.println("O preço do produto é:"+ preco);
		System.out.println("A quantidade em estoque é:"+estoque);
		
		
		
	}
	public static void main (String []args) {
	produto p2 =new  produto ();
	p2.nome="puruvudo";
	p2.preco = 200.0;
	p2.estoque= 30 ;
	p2.natura();
	}

}
