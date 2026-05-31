package oo;

 class Calculadora {
int somar (int a, int b) {
	return a+b;
}
int subtrair (int a, int b) {
return a-b;
	
}
int multiplicar (int a , int b) {
return a*b;
}
double dividir (int a , int b) {
	return a/b;
}
 
 
	public static void main (String[] args) {
		Calculadora minhaCalculadora = new Calculadora();
		System.out.println("Soma:" + minhaCalculadora.somar(10, 5));
		System.out.println ("Subtrair:" + minhaCalculadora.subtrair(10,2));
		System.out.println("Multiplicar:" + minhaCalculadora.multiplicar(10, 5));
		System.out.println("Dividir:" + minhaCalculadora.multiplicar(5, 5));
	}
 }
 
 
		
	
