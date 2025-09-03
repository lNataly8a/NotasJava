package JavaPooAvanzado.cuartaParte.app;

import JavaPooAvanzado.cuartaParte.model.Cliente;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        //Lista de clientes
        ArrayList<Cliente> clientes = new ArrayList<>();

        //! Agregar clientes
        clientes.add(new Cliente("Pepito", 30));
        clientes.add(new Cliente("Papita", 35));
        clientes.add(new Cliente("Pepita", 32));

        for(Cliente cliente : clientes){
            System.out.println(cliente);
        }

        //! Obtener la info
        Cliente primerCliente = clientes.get(1);
        System.out.println(primerCliente.getNombre());
    }
}
