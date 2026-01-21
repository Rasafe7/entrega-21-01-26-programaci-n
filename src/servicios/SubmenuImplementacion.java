package servicios;

import controladores.Inicio;

/**
 * Clase dedicada al submenú de la aplicaión.
 * 
 * @author Rafacsi1
 */
public class SubmenuImplementacion implements InterfazImplementacion {
	
	// Método dedica al muestreo de opcion del submenú.
	public void MostrarMenuYOpciones() {

		System.out.println("---------");
		System.out.println("0) Cerrar Submenú.");
		System.out.println("1) Baja vehículo.");
		System.out.println("---------");
	}

	// Método dedicado a registrar la opción del usuario en el submenú.
	public byte registrarOpciones() {
		System.out.println("Introduzca una opción: ");
		byte opcionUsuario = Inicio.sc.nextByte();
		return opcionUsuario;
	}

	// Método dedicado a operar los metodos relacionados con el submenú.
	public void activarSubmenu() {
		VehiculoImplementacion vim = new VehiculoImplementacion();
		boolean esCerradoSub = false;
		byte opcion;

		do {
			MostrarMenuYOpciones();
			opcion = registrarOpciones();

			switch (opcion) {

			case 0:
				System.out.println("Ha cerrado el submenú. ");
				esCerradoSub = true;
				break;
			case 1:
				vim.bajavehiculo();
				break;
			default:
				System.out.println("la opción " + opcion + " no existe.");
				break;

			}

		} while (!esCerradoSub);

	}

}
