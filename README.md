# Sistema de Gestión de Reparaciones

Aplicación desarrollada en Java para administrar órdenes de reparación de dispositivos electrónicos, controlar la capacidad disponible del taller y generar reportes.

## Funcionalidades principales
- Inicialización del taller indicando la capacidad máxima en unidades de trabajo.
- Registro de dispositivos admitidos: **Celular** (1 unidad, $7.000/h), **Notebook** (2 unidades, $10.000/h) y **Consola** (4 unidades, $15.000/h).
- Validación de códigos de orden únicos, campos obligatorios, horas estimadas positivas y capacidad disponible antes de modificar el estado del taller.
- Finalización de reparaciones y entrega de dispositivos con resumen de orden, cálculo de costo y liberación de unidades de trabajo.
- Listado de dispositivos activos, búsqueda de órdenes por código, consulta de estado del taller y reportes generales.

## Requisitos
- **Java JDK** (se desarrollado con JDK 21).
- Opcional: **Eclipse IDE** para abrir y ejecutar el proyecto directamente.

## Cómo ejecutar el sistema

### Desde Eclipse
1. Abrí el proyecto `sistema_taller_reparaciones` en Eclipse.
2. Ubicá la clase `Main` dentro del paquete `app` (`src/app/Main.java`).
3. Hacé clic derecho sobre `Main.java` → **Run As** → **Java Application**.

## Repositorio
El código fuente y el historial de versiones se encuentran en el repositorio Git del proyecto:
https://github.com/javiercenturion-tech/sistema_taller_reparaciones