package servicios;

import java.time.LocalDate;
import java.time.LocalTime;
import controladores.Inicio;
import entidades.Vehiculo;

public class VehiculoImplementacion {
	/*
	 * Método dedicado a registrar en la lista un nuevo vehículo.
	 */
	public void registroNuevoVehiculo() {

		Vehiculo nuevoVehiculo = new Vehiculo();
		//boolean matriculaExiste = false;
		// Registro de la marca.
		System.out.println("Introduzca la marca del vehículo: ");
		String nuevaMarca = Inicio.sc.nextLine();
		nuevoVehiculo.setMarca(nuevaMarca);
		Inicio.sc.nextLine();

		// Registro del modelo
		System.out.println("Introduzca el modelo del vehículo: ");
		String nuevoModelo = Inicio.sc.nextLine();
		nuevoVehiculo.setModelo(nuevoModelo);

		// Registro de la matrícula.
		System.out.println("Introduzca la matrícula del vehículo: ");
		String nuevaMatricula = Inicio.sc.next();
		nuevoVehiculo.setMatricula(nuevaMatricula);

		// registro del tipo de vehículo.
		System.out.println("Introduzca el tipo de vehículo: ");
		String nuevoTipo = Inicio.sc.next();
		nuevoVehiculo.setTipoVehiculo(nuevoTipo);

		// Registro del instante de alta.
		nuevoVehiculo.setHoraAlta(LocalTime.now());
		nuevoVehiculo.setFechaAlta(LocalDate.now());


			Inicio.listaVehiculos.add(nuevoVehiculo);
			System.out.println("Se ha añadido un nuevo vehículo.");
			}
			
			
		
		
		// Hacemos efectivo el registro.
		

	

	/**
	 * Metodo dedicado a listar los vehículos de la marca solicitada por el usuario.
	 */
	public void listarVehiculosPorMarca() {
		
		  System.out.println("Introduzca la marca a listar: ");
		 
		Inicio.sc.next();
		String marcaListar = Inicio.sc.nextLine();
		 
		for (Vehiculo u : Inicio.listaVehiculos) {
			
			 if (u.getMarca() == marcaListar) {
				 System.out.println(u.toString());
				
			} else {

			 }
			 
		}
	}

	public void bajavehiculo() {
		System.out.println("Introduzca la matricula del coche: ");
		String matriculaBorrar = Inicio.sc.next();
		boolean matriculaEncotrada = false;
		for(int i=0; i<Inicio.listaVehiculos.size();i++){
			
			if(Inicio.listaVehiculos.get(i).getMatricula() == matriculaBorrar){
				Inicio.listaVehiculos.remove(i);
				matriculaEncotrada = true;
			}
			
			if(matriculaEncotrada) {
				System.out.println("Se ha borrado el vehiculo.");
			}
			if(matriculaEncotrada = false) {
				System.out.println("No existe la matricula. ");
			}
		}

	}
}
