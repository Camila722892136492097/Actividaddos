package actividaddos;

public class Main {
public static void main(String[] args) {
	Automovil auto1 = new Automovil() ;

	//Auto 1 
	auto1.marca = "BMW";
	auto1.modelo = "Z3";
	auto1.nombreDueno = "Pepe";
	
	auto1.llenarTanque();
	auto1.encender();
	auto1.mostrarDatos();
	
	Automovil auto2 = new Automovil() ;

	//Auto 2 
		auto2.marca = "TOTOYA";
		auto2.modelo = "322";
		auto2.nombreDueno = "Pepa";
		
		auto2.llenarTanque();
		auto2.encender();
		auto2.mostrarDatos();
	
}
}
