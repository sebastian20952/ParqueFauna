package modelo;

public abstract class Pez extends Animal {
    private String tipoAgua;

    public Pez(int id, String nombre, int edad, double peso, int energia, String habitat, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitat);
        this.tipoAgua = tipoAgua;
    }
    public String getTipoAgua() { return tipoAgua; }
    public void setTipoAgua(String valor) { this.tipoAgua = valor; }
}
