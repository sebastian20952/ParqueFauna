package modelo;

import contratos.*;

public class Cisne extends Ave implements Volador, Nadador, Caminante {
    public Cisne(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }
    @Override public void emitirSonido() { System.out.println("Graznido"); }
    @Override public String obtenerTipoAnimal() { return "Cisne"; }
    @Override public Cisne copia() {
        Cisne nuevo = new Cisne(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void volar() { super.volar(); }
    @Override public void nadar() { super.nadar(); }
    @Override public void caminar() { super.caminar(); }
}
