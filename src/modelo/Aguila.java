package modelo;

import contratos.*;

public class Aguila extends Ave implements Volador {
    public Aguila(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }
    @Override public void emitirSonido() { System.out.println("Chillido"); }
    @Override public String obtenerTipoAnimal() { return "Aguila"; }
    @Override public Aguila copia() {
        Aguila nuevo = new Aguila(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void volar() { super.volar(); }
}
