package modelo;

import contratos.*;

public class Pulpo extends Invertebrado implements Nadador, Buceador {
    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 8);
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Pulpo"; }
    @Override public Pulpo copia() {
        Pulpo nuevo = new Pulpo(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
}
