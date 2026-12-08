package modelo;

import contratos.*;

public class Cocodrilo extends Reptil implements Nadador, Caminante {
    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 25.0);
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Cocodrilo"; }
    @Override public Cocodrilo copia() {
        Cocodrilo nuevo = new Cocodrilo(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void caminar() { super.caminar(); }
}
