package Menu;

import ClasesMapear.Divisions;
import Transacciones.DaoCrudDivisions;

import java.util.List;
import java.util.Scanner;

public class MenuDaoDivisions {

    public static void menu() {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("---CRUD DIVISIONS---");
            System.out.println("1. Crear división");
            System.out.println("2. Leer divisiones");
            System.out.println("3. Actualizar división");
            System.out.println("4. Eliminar división");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Código división: ");
                    String div = sc.nextLine();

                    System.out.print("Nombre: ");
                    String name = sc.nextLine();

                    System.out.print("País: ");
                    String country = sc.nextLine();

                    DaoCrudDivisions.create(new Divisions(div, name, country));
                    System.out.println("División creada.");
                    break;

                case 2:
                    List<Divisions> lista = DaoCrudDivisions.read();
                    System.out.println("--- LISTA DE DIVISIONES ---");
                    lista.forEach(d ->
                            System.out.println(d.toString())
                    );
                    break;

                case 3:
                    System.out.print("Código división a actualizar: ");
                    String divUp = sc.nextLine();

                    System.out.print("Nuevo nombre: ");
                    String newName = sc.nextLine();

                    System.out.print("Nuevo país: ");
                    String newCountry = sc.nextLine();

                    DaoCrudDivisions.update(new Divisions(divUp, newName, newCountry));
                    System.out.println("División actualizada.");
                    break;

                case 4:
                    System.out.print("Código división a eliminar: ");
                    String divDel = sc.nextLine();

                    DaoCrudDivisions.delete(divDel);
                    System.out.println("División eliminada.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}
