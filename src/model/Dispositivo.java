package model;

import exceptions.HorasInvalidasException;
import interfaces.Mostrable;
import interfaces.Presupuestable;

public abstract class Dispositivo implements Presupuestable, Mostrable {

	private String codigoOrden;
	private String nombreCliente;
	private String marca;
	private String modelo;
	private int horasEstimadas;
	
	public Dispositivo(String codigoOrden, String nombreCliente, String marca, String modelo, int horasEstimadas) throws HorasInvalidasException{ 
	
		validarTextoObligatorio(codigoOrden, "El código de orden");
		validarTextoObligatorio(nombreCliente, "El nombre del cliente");
		validarTextoObligatorio(marca, "La marca");
		validarTextoObligatorio(modelo, "El modelo");
		
		if (horasEstimadas <= 0) {
			throw new HorasInvalidasException("Las horas estimadas deben ser mayores a cero");
		}
		
		this.codigoOrden = codigoOrden.trim();
		this.nombreCliente = nombreCliente.trim();
		this.marca = marca.trim();
		this.modelo = modelo.trim();
		this.horasEstimadas = horasEstimadas;		
	
}

	private void validarTextoObligatorio(String valor, String nombreCampo) {
		
		if(valor == null || valor.trim().isEmpty()) {
			throw new IllegalArgumentException(nombreCampo + "no puede estar vacío.");
		}
	}
	
	//metodos abstractos
	public abstract int getUnidadesTrabajo();
	public abstract String getTipoDispositivo(); 
	
	//metodo de interface Presupuestable
	public abstract double calcularCosto();
	
	//Metodo de interface Mostrable
	public void mostrarDatos() {
		System.out.println("Dispositivo: " + getTipoDispositivo());
		System.out.println("Código de orden: " + codigoOrden);
		System.out.println("Cliente: " + nombreCliente);
		System.out.println("Marca: " + marca);
		System.out.println("Modelo: " + modelo);
		System.out.println("Horas estimadas: " + horasEstimadas);
		System.out.println("Unidades de trabajo: " + getUnidadesTrabajo());
		System.out.printf("Costo estimado: $%.2f%n", calcularCosto());		
	}
	
	public String getCodigoOrden() {
		return codigoOrden;
	}

	public String getNombreCliente() {
		return nombreCliente;
	}

	public String getMarca() {
		return marca;
	}

	public String getModelo() {
		return modelo;
	}

	public int getHorasEstimadas() {
		return horasEstimadas;
	}
	
	
	
}	
	