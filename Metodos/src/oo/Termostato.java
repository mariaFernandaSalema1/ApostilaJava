package oo;

public class Termostato {
	double temperaturaAtual;
	void aumentarTemperatura (double valor){
		temperaturaAtual+=valor;
		System.out.println("Nova temperatura: " + temperaturaAtual + "C");
	}
	void diminuirTemperatura(double valor) {
		temperaturaAtual-= valor;
		System.out.println("Nova temperatura:" +temperaturaAtual+ "C");
	}
	void exibirStatus() {
		System.out.println("Temperatura atual: " + temperaturaAtual+ "C");
		if(temperaturaAtual<20) {
			System.out.println ("Frio");
		}else if(temperaturaAtual <=25) {
			System.out.println("Quente");
				
			}
		}
	
public class Main {
	public static void main (String[] args) {
		Termostato t = new Termostato();
		t.temperaturaAtual = 22;
		t.exibirStatus();
		t.aumentarTemperatura(5);
		t.exibirStatus();
		t.diminuirTemperatura(10);
		t.exibirStatus();
	}
}
}
		
		
	


