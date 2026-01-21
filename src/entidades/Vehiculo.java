package entidades;

import java.time.LocalDate;
import java.time.LocalTime;

import controladores.Inicio;

/**
 * Clase dedicada a la gestión de atributos de los vehículos.
 * 
 * @author Rafacsi1
 */
public class Vehiculo {

	// Id autonumérico.
	public Vehiculo() {
		super();
		this.idVehiculo = Inicio.ultimoIdVehiculo + 1;
		Inicio.ultimoIdVehiculo = this.idVehiculo;
	}

	// Atributos.

	int idVehiculo;
	String marca;
	String modelo;
	String matricula;
	String tipoVehiculo;
	LocalDate fechaAlta;
	LocalTime horaAlta;
	// Getters y setters de los atributos del vehiculo.
	public int getIdVehiculo() {
		return idVehiculo;
	}

	public void setIdVehiculo(int idVehiculo) {
		this.idVehiculo = idVehiculo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMatricula() {
		return matricula;
	}

	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public String getTipoVehiculo() {
		return tipoVehiculo;
	}

	public void setTipoVehiculo(String tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}

	public LocalDate getFechaAlta() {
		return fechaAlta;
	}

	public void setFechaAlta(LocalDate fechaAlta) {
		this.fechaAlta = fechaAlta;
	}

	public LocalTime getHoraAlta() {
		return horaAlta;
	}

	public void setHoraAlta(LocalTime horaAlta) {
		this.horaAlta = horaAlta;
	}

	@Override
	public String toString() {
		return "Vehiculo [matricula=" + matricula + ", fechaAlta=" + fechaAlta+ "]";
	}



	// Método toString para
	

}
