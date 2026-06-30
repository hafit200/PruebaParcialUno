/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebaparcialuno;

/**
 *
 * @author Asus
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Empleado[] listaNomina = new Empleado[21];

        for (int i = 0; i < 20; i++) {
            String lenguaje = "Java";
            if (i % 2 == 0) {
                lenguaje = "Python";
            }
            Desarrollador nuevoDev = new Desarrollador("Programador" + i, 100 + i, 2000.0, lenguaje);
            listaNomina[i] = nuevoDev;
        }

        Gerente jefe = new Gerente("Pedro Gerente", 999, 4000.0, 1000.0);
        listaNomina[20] = jefe;

        for (Empleado emp : listaNomina) {
            System.out.println("Nombre: " + emp.getNombre() + " | Salario Final: $" + emp.calcularSalario());
        }

        // --- EJERCICIO DEL AVION ---
        Vuelo vuelo = new Vuelo("AR1302", "Miami", 10);

        for (int i = 0; i < 10; i++) {
            String tipo = "Economica";
            if (i % 3 == 0) {
                tipo = "Ejecutiva";
            }
            vuelo.getListaAsientos()[i] = new Asiento((i + 1) + "A", tipo);
        }

        System.out.println("Libres al inicio");
        vuelo.mostrarAsientosDisponibles();

        String nombreUsuario = javax.swing.JOptionPane.showInputDialog("Ingrese su nombre:");
        String asientoAReservar = javax.swing.JOptionPane.showInputDialog("Ingrese el asiento que desea reservar:");

        System.out.println("Procesando Reserva");
        if (asientoAReservar != null) {
            vuelo.reservarAsiento(asientoAReservar.toUpperCase(), new Pasajero(nombreUsuario, 1002587462));
        }

        System.out.println("Libres al final");
        vuelo.mostrarAsientosDisponibles();

    }

}
