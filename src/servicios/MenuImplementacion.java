package servicios;

import controladores.Inicio;

/**
 * Clase dedicada al menu principal de la aplicación.
 * 
 * @author Rafacsi1
 */
public class MenuImplementacion implements InterfazImplementacion {

	// Método dedica a mostrar las opciones disponibles al usuario por consola.
	@Override
	public void MostrarMenuYOpciones() {

		System.out.println("---------");
		System.out.println("0) Cerrar menú.");
		System.out.println("1) Alta vehículo.");
		System.out.println("2) Listar vehículos.");
		System.out.println("3) Acceso administracion.");
		System.out.println("---------");

	}

	// Método que regista la opción que el usuario introduce por consola.
	@Override
	public byte registrarOpciones() {
		System.out.println("Intoduzca una opción. ");
		byte opcionUsuario = Inicio.sc.nextByte();
		return opcionUsuario;
	}
}
