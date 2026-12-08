package modelo;

import contratos.*;

public class Iguana extends Reptil implements Caminante, Trepador {
    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 25.0);
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Iguana"; }
    @Override public Iguana copia() {
        Iguana nuevo = new Iguana(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void caminar() { super.caminar(); }
    @Override public void trepar() { super.trepar(); }
}
