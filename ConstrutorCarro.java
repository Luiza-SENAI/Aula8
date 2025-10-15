package Aula8;

public class ConstrutorCarro {

	public static void main(String[] args) {
		
		Carro carro = new Carro("LUI-1508");
		Carro carro1 = new Carro(150808);
		Carro carro2 = new Carro("LUI-1508", 150808);
		
		System.out.println(carro.getPlaca());
		System.out.println(carro1.getNumChassi());
		System.out.println(carro2.getPlaca() + ", " + carro2.getNumChassi());


	}

}
