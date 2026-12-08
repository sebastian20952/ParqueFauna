package modelo;

public abstract class Invertebrado extends Animal {
    private int numeroTentaculos;

    public Invertebrado(int id, String nombre, int edad, double peso, int energia, String habitat, int numeroTentaculos) {
        super(id, nombre, edad, peso, energia, habitat);
        this.numeroTentaculos = numeroTentaculos;
    }
    public int getNumeroTentaculos() { return numeroTentaculos; }
    public void setNumeroTentaculos(int valor) { this.numeroTentaculos = valor; }
}
