package Menu;

import java.util.Scanner;

public class MenuPrincipal {

    public static void menu() {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("---MENU---");
            System.out.println("1. CRUD Divisions");
            System.out.println("2. CRUD Matchs");
            System.out.println("3. CRUD HQL");
            System.out.println("0. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    MenuDaoDivisions.menu();
                    break;
                case 2:
                    MenuDaoMatchs.menu();
                    break;
                case 3:
                    MenuDaoHQL.menu();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }
}
