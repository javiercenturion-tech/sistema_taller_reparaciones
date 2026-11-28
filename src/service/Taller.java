package service;

import exceptions.CapacidadTallerInsuficienteException;
import exceptions.OrdenDuplicadaException;
import exceptions.OrdenNoEncontradaException;
import java.util.ArrayList;
import model.Celular;
import model.Consola;
import model.Dispositivo;
import model.Notebook;

public class Taller {
	
	private final int capacidadMaxima;
    private final ArrayList<Dispositivo> dispositivos;
    
    public Taller(int capacidadMaxima) {
        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException("La capacidad máxima del taller debe ser mayor a cero.");
        }
        this.capacidadMaxima = capacidadMaxima;
        this.dispositivos = new ArrayList<>();
    }
    
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getUnidadesOcupadas() {
        int ocupadas = 0;
        for (Dispositivo d : dispositivos) {
            ocupadas += d.getUnidadesTrabajo();
        }
        return ocupadas;
    }

    public int getUnidadesDisponibles() {
        return capacidadMaxima - getUnidadesOcupadas();
    }

    public void registrarDispositivo(Dispositivo dispositivo)
            throws OrdenDuplicadaException, CapacidadTallerInsuficienteException {

        if (dispositivo == null) {
            throw new IllegalArgumentException("El dispositivo no puede ser nulo.");
        }

        if (existeOrdenActiva(dispositivo.getCodigoOrden())) {
            throw new OrdenDuplicadaException(
                    "Ya existe una orden activa con el código: " + dispositivo.getCodigoOrden());
        }

        int unidadesNecesarias = dispositivo.getUnidadesTrabajo();
        
        if (getUnidadesDisponibles() < unidadesNecesarias) {
            throw new CapacidadTallerInsuficienteException(
                    "Capacidad insuficiente. Disponibles: " + getUnidadesDisponibles()
                            + ", necesarias: " + unidadesNecesarias);
        }

        dispositivos.add(dispositivo);
    }

    public Dispositivo buscarOrden(String codigoOrden) throws OrdenNoEncontradaException {
        if (codigoOrden == null || codigoOrden.trim().isEmpty()) {
            throw new OrdenNoEncontradaException("Debe indicar un código de orden válido.");
        }

        String codigoBuscado = codigoOrden.trim();
        for (Dispositivo d : dispositivos) {
            if (d.getCodigoOrden().equalsIgnoreCase(codigoBuscado)) {
                return d;
            }
        }

        throw new OrdenNoEncontradaException("No se encontró ninguna orden activa con el código: " + codigoBuscado);
    }

    public void finalizarYEntregarDispositivo(String codigoOrden) throws OrdenNoEncontradaException {
        Dispositivo dispositivo = buscarOrden(codigoOrden);

        System.out.println("=== FINALIZAR REPARACIÓN ===");
        System.out.println("Código de orden: " + dispositivo.getCodigoOrden());
        System.out.println("Orden encontrada.");
        System.out.println("Dispositivo: " + dispositivo.getTipoDispositivo());
        System.out.println("Cliente: " + dispositivo.getNombreCliente());
        System.out.println("Marca: " + dispositivo.getMarca());
        System.out.println("Modelo: " + dispositivo.getModelo());
        System.out.println("Horas estimadas: " + dispositivo.getHorasEstimadas());
        System.out.printf("Costo de reparación: $%.2f%n", dispositivo.calcularCosto());

        dispositivos.remove(dispositivo);

        System.out.println("Reparación finalizada correctamente.");
        System.out.println("Dispositivo entregado.");
        System.out.println("Unidades de trabajo liberadas: " + dispositivo.getUnidadesTrabajo());
    }

    public void listarDispositivos() {
        System.out.println("=== DISPOSITIVOS EN REPARACIÓN ===");
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos en reparación actualmente.");
            return;
        }

        for (Dispositivo d : dispositivos) {
            System.out.println("------------------------------------");
            d.mostrarDatos();
        }
        System.out.println("------------------------------------");
    }

    public void consultarEstadoTaller() {
        System.out.println("=== ESTADO DEL TALLER ===");
        System.out.println("Capacidad máxima: " + capacidadMaxima);
        System.out.println("Unidades de trabajo ocupadas: " + getUnidadesOcupadas());
        System.out.println("Unidades de trabajo disponibles: " + getUnidadesDisponibles());
    }

    public void generarReportes() {
        int totalCelulares = 0;
        int totalNotebooks = 0;
        int totalConsolas = 0;
        double facturacionEstimada = 0.0;

        for (Dispositivo d : dispositivos) {
            facturacionEstimada += d.calcularCosto();

            if (d instanceof Celular) {
                totalCelulares++;
            } else if (d instanceof Notebook) {
                totalNotebooks++;
            } else if (d instanceof Consola) {
                totalConsolas++;
            }
        }

        System.out.println("=== REPORTES GENERALES ===");
        System.out.println("Cantidad total de dispositivos en reparación: " + dispositivos.size());
        System.out.println("  - Celulares: " + totalCelulares);
        System.out.println("  - Notebooks: " + totalNotebooks);
        System.out.println("  - Consolas: " + totalConsolas);
        System.out.println("Total de unidades de trabajo ocupadas: " + getUnidadesOcupadas());
        System.out.println("Total de unidades de trabajo disponibles: " + getUnidadesDisponibles());
        System.out.printf("Facturación total estimada: $%.2f%n", facturacionEstimada);
    }

    private boolean existeOrdenActiva(String codigoOrden) {
        for (Dispositivo d : dispositivos) {
            if (d.getCodigoOrden().equalsIgnoreCase(codigoOrden.trim())) {
                return true;
            }
        }
        return false;
    }

}
