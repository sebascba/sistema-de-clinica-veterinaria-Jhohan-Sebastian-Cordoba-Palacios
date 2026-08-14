public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String nombrePropietario;

    public Animal(String nombre, int edad, String nombrePropietario) {
        this.nombre = nombre;
        this.edad = edad;
        this.nombrePropietario = nombrePropietario;
    }

    public abstract double calcularCostoConsulta();

    public String generarFicha() {
        return "Ficha Animal: " + nombre + "  Edad: " + edad + "años" + "  Dueño: " + nombrePropietario + " Costo Consulta: $" + calcularCostoConsulta();
    }

}






