package model;

import exceptions.HorasInvalidasException;

public class Notebook extends Dispositivo{
	
	private static final int UNIDADES_TRABAJO = 2;
	private static final double TARIFA_HORA = 10000.0;
	
	
	public Notebook(String codigoOrden, String nombreCliente, String marca, String modelo, int horasEstimadas)
			throws HorasInvalidasException {
		super(codigoOrden, nombreCliente, marca, modelo, horasEstimadas);
	}


	@Override
	public int getUnidadesTrabajo() {
		return UNIDADES_TRABAJO;
	}


	@Override
	public String getTipoDispositivo() {
		return "Notebook";
	}


	@Override
	public double calcularCosto() {
		return getHorasEstimadas() * TARIFA_HORA;
	}

}
