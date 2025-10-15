package Aula8;

public class Consulta {

	private String data;
	private String paciente;
	private String nomeDents;
	
	public Consulta(String data) {
		this.data = data;
	}
	
    public Consulta(String paciente, String nomeDents) {
        this.paciente = paciente;
        this.nomeDents = nomeDents;
    }
	
	public Consulta(String data, String paciente, String nomeDents) {
		this.data = data;
		this.paciente = paciente;
		this.nomeDents = nomeDents;
	}

	public String getData() {
		return data;
	}
	
	public String getPaciente() {
		return paciente;
	}
	
	public String getNomeDents() {
		return nomeDents;
	}
}
