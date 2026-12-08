package modelo;

import contratos.*;

public class Orca extends Mamifero implements Nadador, Buceador {
    public Orca(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Silbido"); }
    @Override public String obtenerTipoAnimal() { return "Orca"; }
    @Override public Orca copia() {
        Orca nuevo = new Orca(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
}
