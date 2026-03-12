package actividad3;

public class Persona {
	String nombre;
	String apellidos;
	int edad;
	boolean casado;
	String numeroDocumentoIdentidad;

	public Persona() {
	}

	public Persona(String nombre, String apellidos, String numeroDocumentoIdentidad) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public boolean isCasado() {
		return casado;
	}

	public void setCasado(boolean casado) {
		this.casado = casado;
	}

	public String getNumeroDocumentoIdentidad() {
		return numeroDocumentoIdentidad;
	}

	public void setNumeroDocumentoIdentidad(String numeroDocumentoIdentidad) {
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}

	public String toString() {
		return "Persona [nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad + ", casado=" + casado
				+ ", numeroDocumentoIdentidad=" + numeroDocumentoIdentidad + "]";
	}

	public void mostrarDatos() {
		System.out.println(toString());
	}
}
