package controladores;

import java.util.ArrayList;
import java.util.Scanner;

import entidades.Vehiculo;
import servicios.MenuImplementacion;
import servicios.SubmenuImplementacion;
import servicios.VehiculoImplementacion;

/**
 * Clase que recoge los metodos necesarios para el control de la aplicación.
 * 
 * @author Rafacsi1
 */
public class Inicio {

	public static Scanner sc = new Scanner(System.in);
	public static ArrayList<Vehiculo> listaVehiculos = new ArrayList<>();
	public static int ultimoIdVehiculo = 0;

	/**
	 * Método dedicado al inicio y control de la aplicación.
	 * 
	 * @author Rafacsi1
	 * @param args
	 */
	public static void main(String[] args) {

		MenuImplementacion mi = new MenuImplementacion();
		SubmenuImplementacion si = new SubmenuImplementacion();
		VehiculoImplementacion vi = new VehiculoImplementacion();
		boolean esCerradoMenu = false;
		byte opcion;

		do {
			mi.MostrarMenuYOpciones();
			opcion = mi.registrarOpciones();

			switch (opcion) {
			case 0:
				System.out.println("Ha cerrado el menú.");
				esCerradoMenu = true;
				break;
			case 1:
				vi.registroNuevoVehiculo();
				break;
			case 2:
				vi.listarVehiculosPorMarca();
				break;
			case 3:
				si.activarSubmenu();
				break;
			default:
				System.out.println("La opcion " + opcion + " no existe.");
				break;

			}

		} while (!esCerradoMenu);
		Inicio.sc.close();
	}
	
}
