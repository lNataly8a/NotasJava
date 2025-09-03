package Colecciones;

import java.util.HashSet;
import java.util.Set;

public class HashSetClase {
    public static void llamarLista(){
        System.out.println("Momento de llamar lista... ¿Estás?");
        Set<String> nombresLearners = new HashSet<>();
        nombresLearners.add("David");
        nombresLearners.add("Miguel");
        nombresLearners.add("Johana");
        nombresLearners.add("Yohana");
        nombresLearners.add("Daniel");
        nombresLearners.add("Sergio");
        if(nombresLearners.contains("Luis")){
            System.out.println("Si, si asistió a clase");
        } else {
            System.out.println("Al parecer Luis capo clase");
        }
        //! Llegó tarde
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        nombresLearners.add("Andres");
        //! Miguel tenía que irse
        nombresLearners.remove("Miguel");
        //! Si Migue no estuviera
        if(nombresLearners.contains("Miguel")){
            System.out.println("Si, si asistió a clase");
        } else {
            System.out.println("Al parecer capo clase");
        }
        nombresLearners.add("Valeria");
        System.out.println(nombresLearners);
        //! Comprobar si la estrcutura está vacia
        if(nombresLearners.isEmpty()){
            System.out.println("No hay nadie");
        } else {
            System.out.println("Si aún están " + nombresLearners.size() + " learners en clase");
        }
        System.out.println(nombresLearners);
        System.out.println("Lista de quienes siguen en clase");
        for(String nombreLearner : nombresLearners){
            System.out.println("- " + nombreLearner);
        }
    }
}
