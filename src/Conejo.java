public class Conejo extends Animal {

    public Conejo(String nombre, int edad, String nombreDuenio) {
        super(nombre, edad, nombreDuenio);
    }

    @Override
    public double calcularCostoConsulta() {
        // Regla: $35.000 fijos
        return 35000.0;
    }
}