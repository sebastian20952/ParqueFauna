package modelo;

import contratos.*;

public class Hipopotamo extends Mamifero implements Nadador, Caminante {
    public Hipopotamo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Rugido"); }
    @Override public String obtenerTipoAnimal() { return "Hipopotamo"; }
    @Override public Hipopotamo copia() {
        Hipopotamo nuevo = new Hipopotamo(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void caminar() { super.caminar(); }
}
