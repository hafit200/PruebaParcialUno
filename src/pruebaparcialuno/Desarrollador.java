/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebaparcialuno;

/**
 *
 * @author Asus
 */
public class Desarrollador extends Empleado {
    private String lenguajePrincipal;

    public Desarrollador() {
    }

    public Desarrollador(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    
    public Desarrollador(String nombre, int id, double salarioBase, String lenguajePrincipal) {
        super(nombre, id, salarioBase);
        this.lenguajePrincipal = lenguajePrincipal;
    }

    public String getLenguajePrincipal() {
        return lenguajePrincipal;
    }

    public void setLenguajePrincipal(String lenguajePrincipal) {
        this.lenguajePrincipal = lenguajePrincipal;
    }

    @Override
    public double calcularSalario() {
        double salarioFinal = getSalarioBase();

        if ("Python".equals(lenguajePrincipal)) {
            salarioFinal = salarioFinal + (getSalarioBase() * 0.10);
        } 
        else if ("Java".equals(lenguajePrincipal)) {
            salarioFinal = salarioFinal + (getSalarioBase() * 0.15);
        }
        return salarioFinal;
    }
}
