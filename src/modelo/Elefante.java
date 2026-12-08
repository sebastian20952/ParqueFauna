package modelo;

import contratos.*;

public class Elefante extends Mamifero implements Caminante {
    public Elefante(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, "corto");
    }
    @Override public void emitirSonido() { System.out.println("Barrito"); }
    @Override public String obtenerTipoAnimal() { return "Elefante"; }
    @Override public Elefante copia() {
        Elefante nuevo = new Elefante(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void caminar() { super.caminar(); }
}
