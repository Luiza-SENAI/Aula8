package Aula8;

public class ConstrutorAnimal {

	public static void main(String[] args) {
		
		Animal animal1 = new Animal(15);
		Animal animal2 = new Animal("branco");
		Animal animal3 = new Animal(15, "branco");
		
		System.out.println(animal1.getTamanho());
		System.out.println(animal2.getCor());
		System.out.println(animal3.getTamanho() + ", " + animal3.getCor());
		

	}

}
