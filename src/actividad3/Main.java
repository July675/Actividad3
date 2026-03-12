package actividad3;

public class Main {
	public static void main(String[] args) {
		Persona persona1= new Persona("Luis", "Romero Nose", "43.124.132");
		
		System.out.println("Nombre: "+persona1.getNombre());
		System.out.println("Apellidos: "+persona1.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona1.getNumeroDocumentoIdentidad());

		persona1.setNombre("Sebas");
		persona1.setApellidos("Muñoz Nose");
		persona1.setNumeroDocumentoIdentidad("23.324.231");
		
		System.out.println("Nombre: "+persona1.getNombre());
		System.out.println("Apellidos: "+persona1.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona1.getNumeroDocumentoIdentidad());		
	}	
}
