package FlujoDeControl.TipoAnimal;

import java.util.Scanner;

    public class Switch {
        public static void tipoAnimal() {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingrese un animal: ");
            String animal = scanner.nextLine();
            switch (animal) {
                case "gato, perro, hamster":
                    System.out.println("Es Domestico!");
                    break;
                case "leon, tigre, leopardo":
                    System.out.println("Es Salvaje!");
                    break;
                case "ballena, tiburon, pez":
                    System.out.println("Es Acuatico!");
                    break;
                case "canario, palomma, aguila":
                    System.out.println("Es ave!");
                    break;
                default:
                    System.out.println("Ingrese un animal valido");
            }
        }
    }
