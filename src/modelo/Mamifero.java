package modelo;

public abstract class Mamifero extends Animal {
    private String tipoPelaje;

    public Mamifero(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitat);
        this.tipoPelaje = tipoPelaje;
    }
    public String getTipoPelaje() { return tipoPelaje; }
    public void setTipoPelaje(String valor) { this.tipoPelaje = valor; }
}
