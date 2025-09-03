package FundamentosPo;

public class Main {
    public static void main(String[] args){
        Carro miCarro = new Carro();
        miCarro.marca = "Toyota";
        miCarro.color = "Negro";
        miCarro.modelo = 2025;
        miCarro.kilometraje = 150;

        miCarro.mostrarInfo();

        System.out.println("Datos de mi carro1:");
        System.out.println(miCarro.color);
        System.out.println(miCarro.marca);
        System.out.println(miCarro.kilometraje);
        System.out.println(miCarro.modelo);


        Carro miCarro2 = new Carro();
        miCarro2.marca = "Toyota";
        miCarro2.color = "Negro";
        miCarro2.modelo = 2025;
        miCarro2.kilometraje = 150;

        miCarro2.mostrarInfo();

        System.out.println("Datos de mi carro2:");
        System.out.println(miCarro2.color);
        System.out.println(miCarro2.marca);
        System.out.println(miCarro2.kilometraje);
        System.out.println(miCarro2.modelo);


        //! Usando el constructor con parametros
        Carro miCarro3 = new Carro("BMW", "Rojo", 2025, 0);
        miCarro3.mostrarInfo();
        System.out.println(miCarro3.color);
        miCarro3.color = "Verde";
        miCarro3.mostrarInfo();
        System.out.println(miCarro3.color);
    }
}
