package modelo;

import contratos.*;

public class Pinguino extends Ave implements Nadador, Caminante {
    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }
    @Override public void emitirSonido() { System.out.println("Graznido"); }
    @Override public String obtenerTipoAnimal() { return "Pinguino"; }
    @Override public Pinguino copia() {
        Pinguino nuevo = new Pinguino(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void nadar() { super.nadar(); }
    @Override public void caminar() { super.caminar(); }
}
