package modelo;

import contratos.*;

public class Koala extends Mamifero implements Trepador, Caminante {
    public Koala(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Koala"; }
    @Override public Koala copia() {
        Koala nuevo = new Koala(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void trepar() { super.trepar(); }
    @Override public void caminar() { super.caminar(); }
}
