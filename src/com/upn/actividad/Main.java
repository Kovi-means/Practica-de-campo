package com.upn.actividad;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		ArrayList<Producto> lista = new ArrayList<>();
		int i = 0;
		
		System.out.print("Ingrese la cantidad de productos: ");
		int cant_productos = teclado.nextInt();
		teclado.nextLine();
		
		for (i = 0; i < cant_productos; i++) {
			System.out.println("\n- - - Producto " + (i+1) + " - - -");
			
			Producto p = new Producto();
			
			System.out.print("* Código: ");
			String codigo = teclado.nextLine();
			p.setCodigo(codigo);
			
			System.out.print("* Nombre: ");
			String nombre = teclado.nextLine();
			p.setNombre(nombre);
			
			System.out.print("* Precio: ");
			double precio = teclado.nextDouble();
			teclado.nextLine();
			p.setPrecioBase(precio);
			
			lista.add(p);
			
		}
		
		System.out.println("\n- - - Lista de productos - - -");
		i = 1;
		
		for (Producto p: lista) {
			
			System.out.println("\n---Producto " + (i++) + "---");
			
			System.out.println("* Código: " +p.getCodigo());
			System.out.println("* Nombre: " + p.getNombre());
			System.out.println("* Precio: " + p.getPrecioBase());
			
			double precioFinal = Producto.calcularPrecioFinal(p);
			System.out.println("* Precio final (+IGV): " + precioFinal);
			
			Producto.verificarLimite(precioFinal);
			
		}
		
		teclado.close();
		
	}

}
