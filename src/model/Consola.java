package model;

import exceptions.HorasInvalidasException;

public class Consola extends Dispositivo{
	
	private static final int UNIDADES_TRABAJO = 4;
	private static final double TARIFA_HORA = 15000.0;

	public Consola(String codigoOrden, String nombreCliente, String marca, String modelo, int horasEstimadas)
			throws HorasInvalidasException {
		super(codigoOrden, nombreCliente, marca, modelo, horasEstimadas);
	}

	
	@Override
	public int getUnidadesTrabajo() {
		return UNIDADES_TRABAJO;
	}

	@Override
	public String getTipoDispositivo() {
		return "Consola";
	}

	@Override
	public double calcularCosto() {
		return getHorasEstimadas() * TARIFA_HORA;
	}

}
