package Colecciones;

import java.util.HashMap;
import java.util.Map;

public class HashMapClase {
    public static void ejemploHashMap(){
        //! Clave : Valor K, V
        System.out.println("Bienvenidx a Papitas");
        Map<String, Double> inventario = new HashMap<>();
        //! No agrego con Add, sino que lo hago con put
        inventario.put("Papitas de limon", 2.50);
        inventario.put("Papitas de pollo", 2.50);
        inventario.put("Papitas tropical", 2.50);
        inventario.put("Papitas saladas", 2.50);

        System.out.println("Inventario: ");
        for(String papitas : inventario.keySet()){
            System.out.println(papitas + ":$" + inventario.get(papitas));
        }

        //! Sergio va a comprar unas papitas
        String sergioPregunta = "Papitas saladas";
        System.out.println("El cliente está pidiendo: " + sergioPregunta);
        if(inventario.containsKey(sergioPregunta)){
            System.out.println("Si lo tenemos disponible");
        } else {
            System.out.println("Lo sentimos, vualva otro día");
        }

        //! Sergio si compró
        System.out.println("Compra realizada");
        inventario.remove(sergioPregunta);

        //! Inventario Actualizado
        System.out.println("Inventario Actualizado: ");
        for(String papitas : inventario.keySet()){
            System.out.println(papitas + ":$" + inventario.get(papitas));
        }

        System.out.println("Ahora tengo en inventario: " + inventario.size());
    }
}
