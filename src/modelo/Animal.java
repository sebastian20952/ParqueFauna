package modelo;

public abstract class Animal {
    private int id;
    private String nombre;
    private int edad;
    private double peso;
    private int energia;
    private String habitat;
    private int cantidadAlimentos;

    public Animal(int id, String nombre, int edad, double peso, int energia, String habitat) {
        setId(id); setNombre(nombre); setEdad(edad); setPeso(peso);
        setEnergia(energia); setHabitat(habitat); this.cantidadAlimentos = 0;
    }
    public int getId(){ return id; }
    public void setId(int v){ if(v<=0) throw new IllegalArgumentException("ID debe ser positivo"); id=v; }
    public String getNombre(){ return nombre; }
    public void setNombre(String v){ if(v==null || v.trim().isEmpty()) throw new IllegalArgumentException("Nombre vacío"); nombre=v; }
    public int getEdad(){ return edad; }
    public void setEdad(int v){ if(v<0) throw new IllegalArgumentException("Edad negativa"); edad=v; }
    public double getPeso(){ return peso; }
    public void setPeso(double v){ if(v<=0) throw new IllegalArgumentException("Peso debe ser mayor que cero"); peso=v; }
    public int getEnergia(){ return energia; }
    public void setEnergia(int v){ if(v<0 || v>100) throw new IllegalArgumentException("Energía entre 0 y 100"); energia=v; }
    public String getHabitat(){ return habitat; }
    public void setHabitat(String v){ if(v==null || v.trim().isEmpty()) throw new IllegalArgumentException("Hábitat vacío"); habitat=v; }
    public int getCantidadAlimentos(){ return cantidadAlimentos; }
    protected void cambiarEnergia(int cambio){ energia=Math.max(0,Math.min(100,energia+cambio)); }
    protected boolean consumir(int cantidad){ if(energia<cantidad){System.out.println("Energía insuficiente"); return false;} cambiarEnergia(-cantidad); return true; }
    public abstract void emitirSonido();
    public abstract String obtenerTipoAnimal();
    public abstract Animal copia();
    public void mostrarInformacion(){ System.out.println(toString()); }
    public void descansar(){ cambiarEnergia(10); }
    public void descansar(int minutos){ if(minutos<0) throw new IllegalArgumentException("Minutos negativos"); cambiarEnergia(minutos); }
    public void alimentar(){ cambiarEnergia(20); cantidadAlimentos++; }
    public void alimentar(int cantidad){ if(cantidad<0) throw new IllegalArgumentException("Cantidad negativa"); cambiarEnergia(5*cantidad); cantidadAlimentos++; }
    public void volar(){ if(consumir(15)) System.out.println("Actividad realizada"); }
    public void nadar(){ if(consumir(10)) System.out.println("Actividad realizada"); }
    public void caminar(){ if(consumir(5)) System.out.println("Actividad realizada"); }
    public void trepar(){ if(consumir(12)) System.out.println("Actividad realizada"); }
    public void correr(){ if(consumir(20)) System.out.println("Actividad realizada"); }
    public void bucear(){ if(consumir(18)) System.out.println("Actividad realizada"); }
    @Override public String toString(){ return obtenerTipoAnimal()+" | ID: "+id+" | "+nombre+" | edad: "+edad+" | peso: "+peso+" | energía: "+energia+" | hábitat: "+habitat+" | alimentaciones: "+cantidadAlimentos; }
}
