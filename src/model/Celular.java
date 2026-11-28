package model;

import exceptions.HorasInvalidasException;

public class Celular extends Dispositivo {
	
	private static final int UNIDADES_TRABAJO = 1;
	private static final double TARIFA_HORA = 7000.0;
	

	public Celular(String codigoOrden, String nombreCliente, String marca, String modelo, int horasEstimadas)
			throws HorasInvalidasException {
		super(codigoOrden, nombreCliente, marca, modelo, horasEstimadas);
	}


	@Override
	public int getUnidadesTrabajo() {
		return UNIDADES_TRABAJO;
	}


	@Override
	public String getTipoDispositivo() {
		return "Celular";
	}


	@Override
	public double calcularCosto() {
		return getHorasEstimadas() * TARIFA_HORA;
	}

}
