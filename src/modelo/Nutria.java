package modelo;

import contratos.*;

public class Nutria extends Mamifero implements Nadador, Buceador, Caminante {
    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Chillido"); }
    @Override public String obtenerTipoAnimal() { return "Nutria"; }
    @Override public Nutria copia() {
        Nutria nuevo = new Nutria(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
    @Override public void caminar() { super.caminar(); }
}
