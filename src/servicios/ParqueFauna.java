package servicios;

import java.util.*;
import modelo.*;
import contratos.*;

public class ParqueFauna {
    private ArrayList<Animal> animales = new ArrayList<>();
    private HashMap<Integer, Animal> animalesPorId = new HashMap<>();
    private ArrayList<Volador> voladores = new ArrayList<>();
    private ArrayList<Nadador> nadadores = new ArrayList<>();
    private ArrayList<Caminante> caminantes = new ArrayList<>();
    private ArrayList<Trepador> trepadores = new ArrayList<>();
    private ArrayList<Corredor> corredores = new ArrayList<>();
    private ArrayList<Buceador> buceadores = new ArrayList<>();

    public void registrar(Animal a) {
        if(animalesPorId.containsKey(a.getId())) throw new IllegalArgumentException("ID repetido");
        animales.add(a); animalesPorId.put(a.getId(),a); clasificar(a);
    }
    private void clasificar(Animal a) {
        if(a instanceof Volador) voladores.add((Volador)a);
        if(a instanceof Nadador) nadadores.add((Nadador)a);
        if(a instanceof Caminante) caminantes.add((Caminante)a);
        if(a instanceof Trepador) trepadores.add((Trepador)a);
        if(a instanceof Corredor) corredores.add((Corredor)a);
        if(a instanceof Buceador) buceadores.add((Buceador)a);
    }
    private void reconstruir() {
        voladores.clear(); nadadores.clear(); caminantes.clear(); trepadores.clear(); corredores.clear(); buceadores.clear();
        for(Animal a: animales) clasificar(a);
    }
    public Animal buscar(int id){ return animalesPorId.get(id); }
    public Animal buscarNombre(String n){ for(Animal a:animales) if(a.getNombre().equalsIgnoreCase(n)) return a; return null; }
    public boolean eliminar(int id){ Animal a=animalesPorId.remove(id); if(a==null)return false; animales.remove(a); reconstruir(); return true; }
    public List<Animal> getAnimales(){ return Collections.unmodifiableList(animales); }
    public Animal duplicar(int id,int nuevoId){
        Animal original=buscar(id); if(original==null) return null;
        if(animalesPorId.containsKey(nuevoId)) throw new IllegalArgumentException("ID repetido");
        Animal copia=original.copia(); copia.setId(nuevoId); registrar(copia); return copia;
    }
    public void mostrarEstadisticas(){
        if(animales.isEmpty()){System.out.println("No hay animales registrados.");return;}
        double edad=0,peso=0,energia=0; int baja=0,alimentos=0; Animal pesado=animales.get(0),mayorEdad=animales.get(0);
        HashMap<String,Integer> tipos=new HashMap<>(); int una=0,dos=0,tresOMas=0;
        for(Animal a:animales){
            edad+=a.getEdad(); peso+=a.getPeso(); energia+=a.getEnergia();
            if(a.getEnergia()<20)baja++; alimentos+=a.getCantidadAlimentos();
            if(a.getPeso()>pesado.getPeso())pesado=a;
            if(a.getEdad()>mayorEdad.getEdad())mayorEdad=a;
            tipos.put(a.obtenerTipoAnimal(),tipos.getOrDefault(a.obtenerTipoAnimal(),0)+1);
            int c=0; if(a instanceof Volador)c++; if(a instanceof Nadador)c++; if(a instanceof Caminante)c++;
            if(a instanceof Trepador)c++; if(a instanceof Corredor)c++; if(a instanceof Buceador)c++;
            if(c==1)una++; else if(c==2)dos++; else if(c>=3)tresOMas++;
        }
        System.out.println("Total: "+animales.size()+" | Promedio edad: "+edad/animales.size()+" | Promedio peso: "+peso/animales.size()+" | Promedio energía: "+energia/animales.size());
        System.out.println("Por tipo: "+tipos);
        System.out.println("Mayor peso: "+pesado.getNombre()+" | Mayor edad: "+mayorEdad.getNombre());
        System.out.println("Energía menor a 20: "+baja+" | Alimentaciones: "+alimentos);
        System.out.println("Animales con capacidades: una "+una+", dos "+dos+", tres o más "+tresOMas);
        System.out.println("Capacidades: voladores "+voladores.size()+", nadadores "+nadadores.size()+", caminantes "+caminantes.size()+", trepadores "+trepadores.size()+", corredores "+corredores.size()+", buceadores "+buceadores.size());
    }
}
