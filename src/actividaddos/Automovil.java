package actividaddos;

import java.security.PublicKey;
import java.security.spec.EdECPublicKeySpec;

public class Automovil {
	/*------ATRIBUTOS------*/
	
	// Identificación
	String marca;
	String modelo;
	String nombreDueno;

	// Estado (Booleanos)
	boolean estaEncendido;
	boolean estaAbierto;
	boolean estaVacio = true;

	// Medición (Enteros)
	int kilometraje = 0;
	int nivelCombustible = 0;
	
	public void llenarTanque() {
		estaVacio = false;
		nivelCombustible = 100;
	}
	
	public void encender() {
		if (estaVacio || nivelCombustible==0) {
			System.err.println("ERROR: no hay combustible");
		} else {
	      System.out.println("Auto encendido");
			
			estaEncendido = true;
		}
	}
	 public void Avanzar() {
		 if (estaEncendido && !estaVacio) {
			kilometraje+=10;
			nivelCombustible-=20;
			System.out.println("Avanzaste."+ kilometraje + "km");
		} else {
         System.err.println("NO puedes avanzar.");
		}
	 }

	 public void mostrarDatos() {
		System.out.println( "Automovil [marca=" + marca + ", modelo=" + modelo + ", nombreDueno=" + nombreDueno + ", estaEncendido="
				+ estaEncendido + ", estaAbierto=" + estaAbierto + ", estaVacio=" + estaVacio + ", kilometraje="
				+ kilometraje + ", nivelCombustible=" + nivelCombustible + "]");
	 }

		public void abrirPuerta() {
		if(estaEncendido == false) {
			estaAbierto = true;
		}
			
	}
	}

