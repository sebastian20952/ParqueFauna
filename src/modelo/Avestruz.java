package modelo;

import contratos.*;

public class Avestruz extends Ave implements Caminante, Corredor {
    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitat) {
        super(id, nombre, edad, peso, energia, habitat, 0.5);
    }
    @Override public void emitirSonido() { System.out.println("Este animal no tiene un sonido definido"); }
    @Override public String obtenerTipoAnimal() { return "Avestruz"; }
    @Override public Avestruz copia() {
        Avestruz nuevo = new Avestruz(this.getId(), this.getNombre(), this.getEdad(), this.getPeso(), this.getEnergia(), this.getHabitat());
        for(int i=0;i<this.getCantidadAlimentos();i++) nuevo.alimentar(0);
        return nuevo;
    }
    @Override public void caminar() { super.caminar(); }
    @Override public void correr() { super.correr(); }
}
