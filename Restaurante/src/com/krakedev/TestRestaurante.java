package com.krakedev;

public class TestRestaurante {

	public static void main(String[] args) {
		Restaurante rest1;
		rest1 = new Restaurante();
		System.out.println("====Restaurante 1====");
		rest1.nombre = "ORIGEN by Jorge Rausch";
		rest1.direccion = "Eugenio Espejo y Julio Moreno";
		rest1.calificacion = 7.8;
		System.out.println("Nombre: " + rest1.nombre);
		System.out.println("Direccion:" + rest1.direccion);
		System.out.println("Calificacion: " + rest1.calificacion);
		 
		
		Restaurante rest2;
		rest2 =  new Restaurante();
		System.out.println("====Restaurante 2 ====");
		rest2.nombre = "Andrés Carne de Res";
		rest2.direccion = "Cra. 11 # 16-28";
		rest2.calificacion = 8.3;
		System.out.println("Nombre: " + rest2.nombre);
		System.out.println("Direccion: " + rest2.direccion);
		System.out.println("Calificacion: " + rest2.calificacion);		

	}

}
