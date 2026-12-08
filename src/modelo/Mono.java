package modelo;

import contratos.*;

public class Mono extends Mamifero implements Trepador, Caminante {
    public Mono(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Chillido"); }
    @Override public String obtenerTipoAnimal() { return "Mono"; }
    @Override public Mono copia() {
        Mono nuevo = new Mono(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void trepar() { super.trepar(); }
    @Override public void caminar() { super.caminar(); }
}
