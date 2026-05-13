package entidad;

import interfaz.Trabajable;

public abstract class Empleado implements Trabajable {

    // Encapsulamiento
    private int id;
    private String nombre;
    private int edad;
    private String departamento;

    // Constructor
    public Empleado(int id,
                    String nombre,
                    int edad,
                    String departamento) {

        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.departamento = departamento;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getDepartamento() {
        return departamento;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    // Métodos abstractos
    public abstract double calcularSalario();

    public abstract double calcularAguinaldo();

    public abstract void mostrarInformacion();
}