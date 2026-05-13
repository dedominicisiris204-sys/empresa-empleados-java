package entidad;

public class EmpleadoPorHora extends Empleado {

    private int horasTrabajadas;
    private double valorHora;

    // Constructor
    public EmpleadoPorHora(int id,
                           String nombre,
                           int edad,
                           String departamento,
                           int horasTrabajadas,
                           double valorHora) {

        super(id, nombre, edad, departamento);

        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    // Getters
    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    // Setters
    public void setHorasTrabajadas(int horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    // Sobreescritura
    @Override
    public double calcularSalario() {

        return horasTrabajadas * valorHora;
    }

    @Override
    public double calcularAguinaldo() {

        return calcularSalario() / 12;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("=== EMPLEADO POR HORA ===");

        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Edad: " + getEdad());
        System.out.println("Departamento: " + getDepartamento());

        System.out.println("Horas trabajadas: "
                + horasTrabajadas);

        System.out.println("Valor por hora: $"
                + valorHora);

        System.out.println("Salario total: $"
                + calcularSalario());

        System.out.println("Aguinaldo: $"
                + calcularAguinaldo());
    }

    @Override
    public void trabajar() {

        System.out.println(getNombre()
                + " está trabajando por horas.");
    }
}