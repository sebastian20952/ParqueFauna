package modelo;

import contratos.*;

public class Tortuga extends Reptil implements Caminante, Nadador {
    public Tortuga(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 25.0);
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Tortuga"; }
    @Override public Tortuga copia() {
        Tortuga nuevo = new Tortuga(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void caminar() { super.caminar(); }
    @Override public void nadar() { super.nadar(); }
}
