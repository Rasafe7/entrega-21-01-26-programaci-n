package servicios;

/**
 * Interfaz que contiene los metodos a usar por los distintos menús.
 * 
 * @author Rafacsi1
 */
public interface InterfazImplementacion {

	/**
	 * Metodo dedicado al muestreo por consola de las opciones de los menus.
	 */

	public void MostrarMenuYOpciones();

	/**
	 * Método dedicado al registro de las opciones del usuario.
	 * 
	 * @return
	 */
	public byte registrarOpciones();
}
