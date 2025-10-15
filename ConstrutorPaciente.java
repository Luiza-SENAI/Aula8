package Aula8;

public class ConstrutorPaciente {

	public static void main(String[] args) {
		
		Consulta con1 = new Consulta("12/06/2026"); 
		Consulta con2 = new Consulta("Maria", "Dr. João");
		Consulta con3 = new Consulta("Maria", "Dr. João", "12/06/2026");
		
		System.out.println(con1.getData());
		System.out.println(con2.getPaciente() + ", " + con2.getNomeDents());
		System.out.println(con3.getData() + ", " + con3.getPaciente() + ", " + con3.getNomeDents());

	}

}
