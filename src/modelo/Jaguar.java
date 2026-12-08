package modelo;

import contratos.*;

public class Jaguar extends Mamifero implements Trepador, Caminante, Corredor, Nadador {
    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Rugido"); }
    @Override public String obtenerTipoAnimal() { return "Jaguar"; }
    @Override public Jaguar copia() {
        Jaguar nuevo = new Jaguar(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void trepar() { super.trepar(); }
    @Override public void caminar() { super.caminar(); }
    @Override public void correr() { super.correr(); }
    @Override public void nadar() { super.nadar(); }
}
