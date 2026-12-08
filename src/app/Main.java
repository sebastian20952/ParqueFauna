package app;

import java.util.*;
import modelo.*;
import servicios.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static ParqueFauna parque = new ParqueFauna();
    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n--- PARQUE DE FAUNA ---");
            System.out.println("1. Registrar animal\n2. Mostrar todos\n3. Buscar por ID\n4. Buscar por nombre\n5. Modificar información\n6. Eliminar\n7. Escuchar sonidos\n8. Clasificar por tipo\n9. Clasificar por capacidad\n10. Ejecutar actividad\n11. Alimentar\n12. Descansar\n13. Duplicar\n14. Animales con varias capacidades\n15. Estadísticas\n0. Salir");
            op=leerInt("Opción: ");
            try {
                switch(op){
                    case 1: registrar(); break;
                    case 2: for(Animal a:parque.getAnimales())a.mostrarInformacion(); break;
                    case 3: mostrar(parque.buscar(leerInt("ID: "))); break;
                    case 4: mostrar(parque.buscarNombre(leer("Nombre: "))); break;
                    case 5: modificar(); break;
                    case 6: System.out.println(parque.eliminar(leerInt("ID: "))?"Eliminado":"No encontrado"); break;
                    case 7: for(Animal a:parque.getAnimales()){System.out.print(a.getNombre()+": ");a.emitirSonido();} break;
                    case 8: for(Animal a:parque.getAnimales())System.out.println(a.obtenerTipoAnimal()+" - "+a.getNombre()); break;
                    case 9: clasificarCapacidad(); break;
                    case 10: actividad(); break;
                    case 11: alimentar(); break;
                    case 12: descansar(); break;
                    case 13: System.out.println(parque.duplicar(leerInt("ID original: "),leerInt("Nuevo ID: "))); break;
                    case 14: for(Animal a:parque.getAnimales()) if(capacidades(a)>=2)System.out.println(a); break;
                    case 15: parque.mostrarEstadisticas(); break;
                    case 0: System.out.println("Hasta luego"); break;
                    default: System.out.println("Opción inválida");
                }
            } catch(Exception e){System.out.println("Error: "+e.getMessage());}
        } while(op!=0);
    }
    static int leerInt(String m){System.out.print(m);while(!sc.hasNextInt()){sc.next();System.out.print("Ingrese un número: ");}int n=sc.nextInt();sc.nextLine();return n;}
    static double leerDouble(String m){System.out.print(m);while(!sc.hasNextDouble()){sc.next();System.out.print("Ingrese un número: ");}double n=sc.nextDouble();sc.nextLine();return n;}
    static String leer(String m){System.out.print(m);return sc.nextLine();}
    static void mostrar(Animal a){if(a==null)System.out.println("Animal no encontrado");else a.mostrarInformacion();}
    static void registrar(){
        System.out.println("Tipos: "+String.join(", ",Arrays.asList("Pato","Aguila","Pinguino","Tortuga","Delfin","Ganso","Cisne","Foca","Elefante","Murcielago","Avestruz","Tiburon","Cocodrilo","Hipopotamo","Flamenco","Perro","Orca","Pelicano","Mono","Jaguar","Guepardo","Koala","Nutria","Pulpo","Leon","Loro","Iguana")));
        String t=leer("Tipo: "); int id=leerInt("ID: "); String n=leer("Nombre: "); int e=leerInt("Edad: "); double p=leerDouble("Peso: "); int en=leerInt("Energía: "); String h=leer("Hábitat: ");
        Animal a=crear(t,id,n,e,p,en,h); if(a==null)System.out.println("Tipo no válido");else{parque.registrar(a);System.out.println("Registrado correctamente");}
    }
    static Animal crear(String t,int id,String n,int e,double p,int en,String h){
        switch(t.toLowerCase()){
            case "pato": return new Pato(id,n,e,p,en,h);
            case "aguila": return new Aguila(id,n,e,p,en,h);
            case "pinguino": return new Pinguino(id,n,e,p,en,h);
            case "tortuga": return new Tortuga(id,n,e,p,en,h);
            case "delfin": return new Delfin(id,n,e,p,en,h);
            case "ganso": return new Ganso(id,n,e,p,en,h);
            case "cisne": return new Cisne(id,n,e,p,en,h);
            case "foca": return new Foca(id,n,e,p,en,h);
            case "elefante": return new Elefante(id,n,e,p,en,h);
            case "murcielago": return new Murcielago(id,n,e,p,en,h);
            case "avestruz": return new Avestruz(id,n,e,p,en,h);
            case "tiburon": return new Tiburon(id,n,e,p,en,h);
            case "cocodrilo": return new Cocodrilo(id,n,e,p,en,h);
            case "hipopotamo": return new Hipopotamo(id,n,e,p,en,h);
            case "flamenco": return new Flamenco(id,n,e,p,en,h);
            case "perro": return new Perro(id,n,e,p,en,h);
            case "orca": return new Orca(id,n,e,p,en,h);
            case "pelicano": return new Pelicano(id,n,e,p,en,h);
            case "mono": return new Mono(id,n,e,p,en,h);
            case "jaguar": return new Jaguar(id,n,e,p,en,h);
            case "guepardo": return new Guepardo(id,n,e,p,en,h);
            case "koala": return new Koala(id,n,e,p,en,h);
            case "nutria": return new Nutria(id,n,e,p,en,h);
            case "pulpo": return new Pulpo(id,n,e,p,en,h);
            case "leon": return new Leon(id,n,e,p,en,h);
            case "loro": return new Loro(id,n,e,p,en,h);
            case "iguana": return new Iguana(id,n,e,p,en,h);
            default:return null;
        }
    }
    static void modificar(){Animal a=parque.buscar(leerInt("ID: "));if(a==null){System.out.println("No encontrado");return;}a.setNombre(leer("Nuevo nombre: "));a.setEdad(leerInt("Nueva edad: "));a.setPeso(leerDouble("Nuevo peso: "));a.setHabitat(leer("Nuevo hábitat: "));}
    static void alimentar(){Animal a=parque.buscar(leerInt("ID: "));if(a==null)return;int c=leerInt("Cantidad (0 para alimentación normal): ");if(c==0)a.alimentar();else a.alimentar(c);}
    static void descansar(){Animal a=parque.buscar(leerInt("ID: "));if(a==null)return;int m=leerInt("Minutos (0 para descanso normal): ");if(m==0)a.descansar();else a.descansar(m);}
    static int capacidades(Animal a){int c=0;if(a instanceof contratos.Volador)c++;if(a instanceof contratos.Nadador)c++;if(a instanceof contratos.Caminante)c++;if(a instanceof contratos.Trepador)c++;if(a instanceof contratos.Corredor)c++;if(a instanceof contratos.Buceador)c++;return c;}
    static void clasificarCapacidad(){System.out.println("Capacidad: volador/nadador/caminante/trepador/corredor/buceador");String x=leer("Ingrese: ").toLowerCase();for(Animal a:parque.getAnimales()){boolean ok=(x.equals("volador")&&a instanceof contratos.Volador)||(x.equals("nadador")&&a instanceof contratos.Nadador)||(x.equals("caminante")&&a instanceof contratos.Caminante)||(x.equals("trepador")&&a instanceof contratos.Trepador)||(x.equals("corredor")&&a instanceof contratos.Corredor)||(x.equals("buceador")&&a instanceof contratos.Buceador);if(ok)System.out.println(a);}}
    static void actividad(){Animal a=parque.buscar(leerInt("ID: "));if(a==null)return;String x=leer("Actividad (volar/nadar/caminar/trepar/correr/bucear): ").toLowerCase();switch(x){case "volar":if(a instanceof contratos.Volador)a.volar();else System.out.println("Capacidad no soportada");break;case "nadar":if(a instanceof contratos.Nadador)a.nadar();else System.out.println("Capacidad no soportada");break;case "caminar":if(a instanceof contratos.Caminante)a.caminar();else System.out.println("Capacidad no soportada");break;case "trepar":if(a instanceof contratos.Trepador)a.trepar();else System.out.println("Capacidad no soportada");break;case "correr":if(a instanceof contratos.Corredor)a.correr();else System.out.println("Capacidad no soportada");break;case "bucear":if(a instanceof contratos.Buceador)a.bucear();else System.out.println("Capacidad no soportada");break;default:System.out.println("Actividad inválida");}}
}
