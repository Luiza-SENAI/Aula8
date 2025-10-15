package Aula8;

public class ConstrutorPessoa {

	public static void main(String[] args) {
		
		Pessoa jogador1 = new Pessoa("Crhis Evans");
		Pessoa jogador2 = new Pessoa(41);
		Pessoa jogador3 = new Pessoa("Chirs Evans", 41);
		
		System.out.println(jogador1.getNome());
		System.out.println(jogador2.getIdade() + " anos");
		System.out.println(jogador3.getNome() + ", " + jogador3.getIdade() + " anos" );

	}

}
