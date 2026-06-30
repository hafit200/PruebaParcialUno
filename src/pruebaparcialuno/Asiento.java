/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaparcialuno;

/**
 *
 * @author Asus
 */
public class Asiento {

    private String numeroAsiento;
    private String clase;
    private boolean estaOcupado;

    public Asiento() {
    }


    public Asiento(String numeroAsiento, String clase) {
        this.numeroAsiento = numeroAsiento;
        this.clase = clase;
        this.estaOcupado = false; 
    }

    public boolean ocuparAsiento() {
        if (this.estaOcupado) {
            return false; 
        }
        this.estaOcupado = true;
        return true;
    }

    public void liberarAsiento() {
        this.estaOcupado = false;
    }

   
    public String getNumeroAsiento() {
        return numeroAsiento;
    }

    public void setNumeroAsiento(String numeroAsiento) {
        this.numeroAsiento = numeroAsiento;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public boolean isEstaOcupado() {
        return estaOcupado;
    }

    public void setEstaOcupado(boolean estaOcupado) {
        this.estaOcupado = estaOcupado;
    }
}
