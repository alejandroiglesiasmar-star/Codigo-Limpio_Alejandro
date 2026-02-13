
// PRINCIPIO 1: Nombres con intención
// Los atributos y métodos usan nombres que explican claramente qué son.

// PRINCIPIO 2: Responsabilidad Única (SRP)
// Esta clase SOLO representa a una persona. No pide datos, no imprime menús,
// no valida entradas. Su única responsabilidad es almacenar y mostrar información.
public class Persona {

	// Atributos con nombres claros → aplicamos nombres q tengan sentido"
	private String nombre;
	private int edad;
	private double altura;

	// Constructor simple → mantiene funciones cortas (Clean Code)
	public Persona(String nombre, int edad, double altura) {
		this.nombre = nombre;
		this.edad = edad;
		this.altura = altura;
	}

	// PRINCIPIO 3: Funciones pequeñas
	// Esta función solo muestra la información. Una única tarea, código limpio.
	public void mostrarInformacion() {
		System.out.println("\n--- Información de la Persona ---");
		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + edad + " años");
		System.out.println("Altura: " + altura + " metros");
	}

	// PRINCIPIO 4: Expresar intención en el nombre del método
	// El método esMayorDeEdad() deja claro qué pregunta responde.
	public boolean esMayorDeEdad() {
		return edad >= 18;
	}
}
