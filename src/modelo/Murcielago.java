package modelo;

import contratos.*;

public class Murcielago extends Mamifero implements Volador, Caminante {
    public Murcielago(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Chillido"); }
    @Override public String obtenerTipoAnimal() { return "Murcielago"; }
    @Override public Murcielago copia() {
        Murcielago nuevo = new Murcielago(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void volar() { super.volar(); }
    @Override public void caminar() { super.caminar(); }
}
