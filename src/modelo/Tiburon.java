package modelo;

import contratos.*;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "salada");
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Tiburon"; }
    @Override public Tiburon copia() {
        Tiburon nuevo = new Tiburon(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
}
