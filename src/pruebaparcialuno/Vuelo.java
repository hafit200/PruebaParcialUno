/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaparcialuno;

/**
 *
 * @author Asus
 */
public class Vuelo {

    private String numeroVuelo;
    private String destino;
    private Asiento[] listaAsientos;

    public Vuelo() {
    }

    public Vuelo(String numeroVuelo, String destino, int cantidadAsientos) {
        this.numeroVuelo = numeroVuelo;
        this.destino = destino;
        this.listaAsientos = new Asiento[cantidadAsientos];
    }

    public Asiento[] getListaAsientos() {
        return listaAsientos;
    }

    public void mostrarAsientosDisponibles() {
        System.out.println("Asientos libres para el vuelo " + numeroVuelo);

        for (Asiento asi : listaAsientos) {
            if (asi != null && asi.isEstaOcupado() == false) {
                System.out.println("Numero: " + asi.getNumeroAsiento() + " | Clase: " + asi.getClase());
            }
        }
    }

    public void reservarAsiento(String numeroAsiento, Pasajero pasajero) {
        boolean encontrado = false;

        for (Asiento asi : listaAsientos) {
            if (asi != null && asi.getNumeroAsiento().equals(numeroAsiento)) {
                encontrado = true;

                if (asi.isEstaOcupado() == false) {
                    asi.ocuparAsiento();
                    System.out.println("Reserva hecha para: " + pasajero.getNombre());
                } else {
                    System.out.println("Error: El asiento ya esta ocupado");
                }
                break;
            }
        }

        if (encontrado == false) {
            System.out.println("Error: El asiento no existe");
        }
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }

    public void setNumeroVuelo(String numeroVuelo) {
        this.numeroVuelo = numeroVuelo;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }
    
    
}
