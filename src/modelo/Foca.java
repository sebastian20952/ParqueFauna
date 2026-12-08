package modelo;

import contratos.*;

public class Foca extends Mamifero implements Nadador, Buceador, Caminante {
    public Foca(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Ladrido"); }
    @Override public String obtenerTipoAnimal() { return "Foca"; }
    @Override public Foca copia() {
        Foca nuevo = new Foca(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void bucear() { super.bucear(); }
    @Override public void caminar() { super.caminar(); }
}
