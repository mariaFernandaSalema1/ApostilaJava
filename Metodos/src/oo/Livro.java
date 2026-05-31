package oo;

public class Livro {
	String titulo;
	String autor;
	boolean Estaemprestado;
	void emprestar() {
		if (!Estaemprestado) {
			Estaemprestado = true;
		System.out.println(titulo+"Foi emprestado");
		}else {
			System.out.println("O livro" + titulo +"Já está emprestado");
	}
	}
	void devolver () {
		if (Estaemprestado) {
			Estaemprestado = false;
			System.out.println(titulo+"foi devolvido com sucesso");
		}else {
			System.out.println("Erro: O livro" + titulo+ "Não estava emprestado.");
		}
			
		
		
	}
	public static void main (String [] args) {
		Livro meuLivro= new Livro ();
		meuLivro.titulo="Dom Casmurro";
		meuLivro.autor="Machado de Assis";
		System.out.println("-Simulando cenários-");
		meuLivro.emprestar();
		meuLivro.devolver();
		meuLivro.emprestar();
		meuLivro.devolver();
		
		
		
	}

}
