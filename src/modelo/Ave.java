package modelo;

public abstract class Ave extends Animal {
    private double envergaduraAlas;

    public Ave(int id, String nombre, int edad, double peso, int energia, String habitat, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitat);
        this.envergaduraAlas = envergaduraAlas;
    }
    public double getEnvergaduraAlas() { return envergaduraAlas; }
    public void setEnvergaduraAlas(double valor) { this.envergaduraAlas = valor; }
}
