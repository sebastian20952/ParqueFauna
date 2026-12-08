package modelo;

import contratos.*;

public class Pato extends Ave implements Volador, Nadador, Caminante {
    public Pato(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }
    @Override public void emitirSonido() { System.out.println("Cuac"); }
    @Override public String obtenerTipoAnimal() { return "Pato"; }
    @Override public Pato copia() {
        Pato nuevo = new Pato(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void volar() { super.volar(); }
    @Override public void nadar() { super.nadar(); }
    @Override public void caminar() { super.caminar(); }
}
