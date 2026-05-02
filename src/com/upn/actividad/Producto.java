
package com.upn.actividad;

public class Producto {
	
	private String codigo;
	private String nombre;
	private double precioBase;
	private static int contador = 0;
	
	public Producto() {
		contador++;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		
		if (codigo == null || codigo.isEmpty()) {
			this.codigo = String.valueOf(contador);
		}
		else {
			this.codigo = codigo;
		}
		
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		
		if (nombre == null || nombre.isEmpty()) {
			this.nombre = "Unknown";
		}
		else {
			this.nombre = nombre;
		}
		
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		
		if (precioBase < 0) {
			this.precioBase = 0;
		}
		else {
			this.precioBase = precioBase;
		}
		
	}
	
	public static double calcularPrecioFinal (Producto p) {
		return p.getPrecioBase() + (p.getPrecioBase() * 0.18);
	}
	
	public static void verificarLimite (double precioFinal) {
		
		if (precioFinal > 1000) {
			System.out.println("El producto supera el precio límite de 1000");
		}
		else {
			System.out.println("El producto NO supera el precio límite de 1000");
		}
		
	}
	
}
