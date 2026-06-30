/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaparcialuno;

/**
 *
 * @author Asus
 */
public class Gerente extends Empleado {
    private double bonoGerencial;

    public Gerente() {
    }

    public Gerente(double bonoGerencial) {
        this.bonoGerencial = bonoGerencial;
    }

    
    public Gerente(String nombre, int id, double salarioBase, double bonoGerencial) {
        super(nombre, id, salarioBase); // Envía los datos al papá (Empleado) para que los guarde
        this.bonoGerencial = bonoGerencial; // Guarda el bono en esta clase hija
    }

    //get y set
    public double getBonoGerencial() {
        return bonoGerencial;
    }

    public void setBonoGerencial(double bonoGerencial) {
        this.bonoGerencial = bonoGerencial;
    }
    
    @Override
    public double calcularSalario() {
        double salarioFinal = getSalarioBase() + bonoGerencial;
        return salarioFinal;
    }
}
