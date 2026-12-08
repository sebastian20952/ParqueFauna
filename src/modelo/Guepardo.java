package modelo;

import contratos.*;

public class Guepardo extends Mamifero implements Caminante, Corredor {
    public Guepardo(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Rugido"); }
    @Override public String obtenerTipoAnimal() { return "Guepardo"; }
    @Override public Guepardo copia() {
        Guepardo nuevo = new Guepardo(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void caminar() { super.caminar(); }
    @Override public void correr() { super.correr(); }
}
