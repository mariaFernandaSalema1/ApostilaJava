package oo;

public class Semafaro {
	String corAtual ;
	void mudarParaVermelho(){
		corAtual ="Vermeleho";
		System.out.println(corAtual);
		
	}
	void mudarParaAmarelo() {
		corAtual= "Amarelo";
		System.out.println(corAtual);
		
		
	}
	void mudarParaVerde() {
		corAtual="Verde";
		System.out.println(corAtual);
		
	}
	public static void main (String [] args) {
		Semafaro cores= new Semafaro ();
		cores.mudarParaVermelho();
		cores.mudarParaAmarelo();
		cores.mudarParaVerde();
		
		
	}
	
	

}
