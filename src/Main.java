public class Main {
    public static void main(String[] args) {

        Animal[] animales = new Animal[3];
        animales[0] = new Perro("Firulais", 4, "Carlos", "Labrador");
        animales[1] = new Gato("Michi", 2, "Ana", true);
        animales[2] = new Ave("Piolín", 1, "Luis", 50.0);

        for (Animal a : animales) {
            System.out.println(a.generarFicha());
        }

        Perro miPerro = new Perro("Max", 3, "Sofía", "Pastor Alemán");
        Gato miGato = new Gato("Luna", 5, "Pedro", false);

        miPerro.registrarVacuna("Rabia");
        miPerro.registrarVacuna("Parvovirus");
        miGato.registrarVacuna("Triple Felina");

        System.out.println("Vacunas perro: " + miPerro.getVacunasAplicadas());
        System.out.println("Vacunas gato: " + miGato.getVacunasAplicadas());

        Clinica vetCare = new Clinica("VetCare Central", "Calle 10");

        Asegurable[] asegurables = new Asegurable[3];
        asegurables[0] = (Perro) animales[0];
        asegurables[1] = (Gato) animales[1];
        asegurables[2] = vetCare;

        for (Asegurable aseg : asegurables) {
            System.out.println("Poliza: " + aseg.obtenerNumeroPoliza() + " | Prima: $" + aseg.calcularPrimaSeguro());
        }
    }
}