package modelo;

import contratos.*;

public class Delfin extends Mamifero implements Nadador, Buceador {
    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Silbido"); }
    @Override public String obtenerTipoAnimal() { return "Delfin"; }
    @Override public Delfin copia() {
        Delfin nuevo = new Delfin(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
}
