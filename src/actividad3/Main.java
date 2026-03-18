package actividad3;
public class Main {
	public static void main(String[] args) {
	    //CONSTRUCTOR CON PARAMETROS (PERSONA 1)
		Persona persona1= new Persona("Luis", "Romero Nose",43124132);		
		
		//MUESTRA (PERSONA 1)
		System.out.println("Nombre: "+persona1.getNombre());
		System.out.println("Apellidos: "+persona1.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona1.getNumeroDocumentoIdentidad());

		//CAMBIA (PERSONA 1)
		persona1.setNombre("Sebas");
		persona1.setApellidos("Muñoz Nose");
		persona1.setNumeroDocumentoIdentidad(23324231);
		
		//MUESTRA CAMBIOS (PERSONA 1)
		System.out.println("Nombre: "+persona1.getNombre());
		System.out.println("Apellidos: "+persona1.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona1.getNumeroDocumentoIdentidad());		
	
		//CONSTRUCTOR VACIO + SETTERS (PERSONA2)
		Persona persona2= new Persona();
		persona1.setNombre("Alan");
		persona1.setApellidos("Mancini");
		persona1.setNumeroDocumentoIdentidad(32145312);
		
		//MUESTRA (PERSONA 2)
		System.out.println("Nombre: "+persona2.getNombre());
		System.out.println("Apellidos: "+persona2.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona2.getNumeroDocumentoIdentidad());		
	
	
		 //CONSTRUCTOR CON PARAMETROS (PERSONA3)
		Persona persona3= new Persona("Ariel", "Alegria",32132413);
		
		//MUESTRA (PERSONA 3)
		System.out.println("Nombre: "+persona3.getNombre());
		System.out.println("Apellidos: "+persona3.getApellidos());
		System.out.println("Numero Documento Identidad: "+persona3.getNumeroDocumentoIdentidad());		
	
	
	}	
}
