import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {

	// PRINCIPIO 5: Función main como orquestador
	// La función main NO mezcla lógicas complejas. Organiza el flujo,
	// delega responsabilidades y mantiene el código fácil de leer.
	public static void main(String[] args) {

		BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("=== Registro de Persona ===");

		try {

			// PRINCIPIO 6: Código claro y ordenado utilizo la regla descendete
			// Primero pedimos datos → luego creamos el objeto → luego mostramos resultados.
			String nombre = pedirTexto(lector, "Introduce el nombre: ");
			int edad = pedirEntero(lector, "Introduce la edad: ");
			double altura = pedirDecimal(lector, "Introduce la altura en metros (ej: 1.75): ");

			Persona persona = new Persona(nombre, edad, altura);

			persona.mostrarInformacion();
			mostrarMayorEdad(persona);

		} catch (IOException e) {
			// PRINCIPIO 7: Usar excepciones en lugar de códigos de error
			System.out.println("Error al leer datos: " + e.getMessage());
		}
	}

	// PRINCIPIO 8 (de los añadidos): DRY - Don't Repeat Yourself
	// Las funciones pedirTexto, pedirEntero y pedirDecimal evitan repetir código
	// de lectura de datos y validación.

	private static String pedirTexto(BufferedReader lector, String mensaje) throws IOException {
		System.out.print(mensaje);
		return lector.readLine();
	}

	private static int pedirEntero(BufferedReader lector, String mensaje) throws IOException {
		while (true) {
			try {
				System.out.print(mensaje);
				return Integer.parseInt(lector.readLine());
			} catch (NumberFormatException e) {
				System.out.println("Error: introduce un número entero válido.");
			}
		}
	}

	private static double pedirDecimal(BufferedReader lector, String mensaje) throws IOException {
		while (true) {
			try {
				System.out.print(mensaje);
				return Double.parseDouble(lector.readLine());
			} catch (NumberFormatException e) {
				System.out.println("Error: introduce un número decimal válido.");
			}
		}
	}

	// PRINCIPIO 9: Una función = una responsabilidad
	// Esta función solo evalúa y muestra si la persona es mayor de edad.

	private static void mostrarMayorEdad(Persona persona) {
		if (persona.esMayorDeEdad()) {
			System.out.println("La persona es mayor de edad.");
		} else {
			System.out.println("La persona es menor de edad.");
		}
	}
}
