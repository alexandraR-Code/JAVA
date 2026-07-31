package com.krakedev;

public class TestPlato {

	public static void main(String[] args) {
		Plato platoA;
		platoA = new Plato();
		System.out.println("=====PlatoA======");
		platoA.nombre = "Ceviche de Pesca Blanca en Leche de Tigre de Curuba";
		platoA.tipo = "Entrada";
		platoA.precio = 14.50;
		platoA.disponible = true;
		System.out.println("Nombre: " + platoA.nombre);
		System.out.println("Tipo: " + platoA.tipo);
		System.out.println("Precio: " + platoA.precio);
		System.out.println("Disponibilidad: " + platoA.disponible);
		
		
		Plato platoB;
		platoB = new Plato();
		System.out.println("=====PlatoB======");
		platoB.nombre = "Stracciatella de Búfala con Reducción de Tamarindo";
		platoB.tipo = "Entrada";
		platoB.precio = 13.95;
		platoB.disponible = false;
		System.out.println("Nombre: " + platoB.nombre);
		System.out.println("Tipo: " + platoB.tipo);
		System.out.println("Precio:  " + platoB.precio);
		System.out.println("Disponibilidad: " + platoB.disponible);
		
		
		Plato platoC;
		platoC =  new Plato();
		System.out.println("====PlatoC====");
		platoC.nombre = "Tartaleta Líquida de Chocolate";
		platoC.tipo = "Postre";
		platoC.precio = 7.50;
		platoC.disponible = true;
		System.out.println("Nombre: " + platoC.nombre);
		System.out.println("Tipo: " + platoC.tipo);
		System.out.println("Precio: " + platoC.precio);
		System.out.println("Disponibilidad: " + platoC.disponible);	
	}
}
