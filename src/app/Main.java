package app;

import exceptions.CapacidadTallerInsuficienteException;
import exceptions.HorasInvalidasException;
import exceptions.OrdenDuplicadaException;
import exceptions.OrdenNoEncontradaException;
import java.util.Scanner;
import model.Celular;
import model.Consola;
import model.Dispositivo;
import model.Notebook;
import service.Taller;

public class Main {

    public static void main(String[] args) {
    	
        Scanner scanner = new Scanner(System.in);
        Taller taller = inicializarTaller(scanner);

        
        int opcion = -1;
        while (opcion != 7) {
            mostrarMenu();
            try {
                opcion = leerEntero(scanner, "Seleccione una opción: ");
                ejecutarOpcion(opcion, taller, scanner);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }

        System.out.println("Saliendo del sistema. ¡Hasta luego!");
        scanner.close();
    }

    
    
    private static Taller inicializarTaller(Scanner scanner) {
        while (true) {
            try {
                int capacidad = leerEntero(scanner, "Ingrese la capacidad máxima del taller (unidades de trabajo): ");
                Taller taller = new Taller(capacidad);
                System.out.println("Taller inicializado con capacidad máxima de " + capacidad + " unidades.\n");
                return taller;
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un número entero válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    
    
    private static void mostrarMenu() {
        System.out.println("====================================");
        System.out.println("SISTEMA DE REPARACIONES");
        System.out.println("====================================");
        System.out.println("1. Registrar dispositivo");
        System.out.println("2. Finalizar reparación y entregar");
        System.out.println("3. Listar dispositivos en reparación");
        System.out.println("4. Buscar orden");
        System.out.println("5. Consultar estado del taller");
        System.out.println("6. Generar reportes");
        System.out.println("7. Salir");
    }

    
    
    private static void ejecutarOpcion(int opcion, Taller taller, Scanner scanner)
            throws OrdenDuplicadaException, CapacidadTallerInsuficienteException,
                   OrdenNoEncontradaException, HorasInvalidasException {

        switch (opcion) {
            case 1:
                registrarDispositivo(taller, scanner);
                break;
            case 2:
                finalizarReparacion(taller, scanner);
                break;
            case 3:
                taller.listarDispositivos();
                break;
            case 4:
                buscarOrden(taller, scanner);
                break;
            case 5:
                taller.consultarEstadoTaller();
                break;
            case 6:
                taller.generarReportes();
                break;
            case 7:
                // Se sale del bucle en main
                break;
            default:
                System.out.println("Opción inválida. Elija un número entre 1 y 7.");
                break;
        }
    }

    
    
    private static void registrarDispositivo(Taller taller, Scanner scanner)
            throws OrdenDuplicadaException, CapacidadTallerInsuficienteException, HorasInvalidasException {

        System.out.println("=== REGISTRAR DISPOSITIVO ===");
        System.out.println("Tipos disponibles: 1) Celular | 2) Notebook | 3) Consola");
        int tipo = leerEntero(scanner, "Tipo (ingrese 1, 2 o 3): ");

        String codigo = leerTexto(scanner, "Código de orden: ");
        String cliente = leerTexto(scanner, "Cliente: ");
        String marca = leerTexto(scanner, "Marca: ");
        String modelo = leerTexto(scanner, "Modelo: ");
        int horas = leerEntero(scanner, "Horas estimadas: ");

        Dispositivo dispositivo = crearDispositivo(tipo, codigo, cliente, marca, modelo, horas);
        taller.registrarDispositivo(dispositivo);

        System.out.println("Dispositivo registrado correctamente.");
        System.out.println("Unidades de trabajo utilizadas: " + dispositivo.getUnidadesTrabajo());
        System.out.printf("Costo estimado: $%.2f%n", dispositivo.calcularCosto());
    }

    
    
    private static Dispositivo crearDispositivo(int tipo, String codigo, String cliente,
                                                String marca, String modelo, int horas)
            throws HorasInvalidasException {

        switch (tipo) {
            case 1:
                return new Celular(codigo, cliente, marca, modelo, horas);
            case 2:
                return new Notebook(codigo, cliente, marca, modelo, horas);
            case 3:
                return new Consola(codigo, cliente, marca, modelo, horas);
            default:
                throw new IllegalArgumentException("Tipo de dispositivo inválido. Debe elegir 1, 2 o 3.");
        }
    }

    
    
    private static void finalizarReparacion(Taller taller, Scanner scanner) throws OrdenNoEncontradaException {
        String codigo = leerTexto(scanner, "Código de orden a finalizar: ");
        taller.finalizarYEntregarDispositivo(codigo);
    }

    
    
    private static void buscarOrden(Taller taller, Scanner scanner) throws OrdenNoEncontradaException {
        System.out.println("=== BUSCAR ORDEN ===");
        String codigo = leerTexto(scanner, "Código de orden: ");
        Dispositivo encontrado = taller.buscarOrden(codigo);
        System.out.println("Orden encontrada:");
        encontrado.mostrarDatos();
    }

    
    
    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        String entrada = scanner.nextLine();
        return Integer.parseInt(entrada.trim());
    }

    
    
    private static String leerTexto(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }
}
