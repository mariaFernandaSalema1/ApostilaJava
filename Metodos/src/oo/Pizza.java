package oo;

class Pizza {
	String sabor;
	String tamanho;
	Double preco;
	boolean bordasRecheadas;
double calcularPreco() {
	if(bordasRecheadas) {
		return preco+5.0;
	}
	return preco;


}
void exibirPedido() {
	System.out.println("Sabor:" + sabor);
	System.out.println("Tamanho: "+ tamanho);
	System.out.println("Bordas recheadas:" + bordasRecheadas);
	System.out.println("Preço final:"+calcularPreco());
	System.out.println();
}

public class Main{
	public static void main (String[] args) {
		Pizza pizza1 = new Pizza();
		pizza1.sabor= "Calabresa";
		pizza1.tamanho = "Médio";
		pizza1.preco = 50.00;
		pizza1.bordasRecheadas=true;
		Pizza pizza2= new Pizza();
		pizza2.sabor= "Portuguesa";
		pizza2.tamanho= "Pequeno";
		pizza2.preco=25.00;
		pizza2.bordasRecheadas=false;
		pizza1.exibirPedido();
		pizza2.exibirPedido();
	}
}
}
