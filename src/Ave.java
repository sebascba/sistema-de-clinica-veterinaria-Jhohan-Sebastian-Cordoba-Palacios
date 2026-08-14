public class Ave extends Animal {
    private double pesoGramos;

    public Ave(String nombre, int edad, String nombrePropietario, double pesoGramos) {
        super(nombre, edad, nombrePropietario);
        this.pesoGramos = pesoGramos;
    }

    @Override
    public double calcularCostoConsulta() {
        return 28000.0 + (100.0 * pesoGramos);
    }
}