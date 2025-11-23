package Menu;

import ClasesMapear.Matchs;
import Transacciones.DaoCrudMatchs;

import java.util.List;
import java.util.Scanner;

public class MenuDaoMatchs {

    public static void menu() {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("---CRUD MATCHS---");
            System.out.println("1. Crear partido");
            System.out.println("2. Leer partidos");
            System.out.println("3. Actualizar partido");
            System.out.println("4. Eliminar partido");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("ID partido: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("División: ");
                    String division = sc.nextLine();

                    System.out.print("Fecha: ");
                    String fecha = sc.nextLine();

                    System.out.print("Local: ");
                    String home = sc.nextLine();

                    System.out.print("Visitante: ");
                    String away = sc.nextLine();

                    System.out.print("Goles local: ");
                    double fthg = sc.nextDouble();

                    System.out.print("Goles visitante: ");
                    double ftag = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Resultado (H/D/A): ");
                    String ftr = sc.nextLine();

                    System.out.print("Temporada: ");
                    int season = sc.nextInt();

                    DaoCrudMatchs.create(new Matchs(id, division, fecha, home, away, ftag, fthg, ftr, season));
                    System.out.println("Partido creado.");
                    break;

                case 2:
                    List<Matchs> lista = DaoCrudMatchs.read();
                    System.out.println("\n--- LISTA DE PARTIDOS ---");
                    lista.forEach(m ->
                            System.out.println(m.toString())
                    );
                    break;

                case 3:
                    System.out.print("ID partido a actualizar: ");
                    int idUp = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Nuevos datos:");

                    System.out.print("División: ");
                    String divUp = sc.nextLine();

                    System.out.print("Fecha: ");
                    String dateUp = sc.nextLine();

                    System.out.print("Local: ");
                    String homeUp = sc.nextLine();

                    System.out.print("Visitante: ");
                    String awayUp = sc.nextLine();

                    System.out.print("Goles local: ");
                    double fthgUp = sc.nextDouble();

                    System.out.print("Goles visitante: ");
                    double ftagUp = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Resultado(H/D/A): ");
                    String ftrUp = sc.nextLine();

                    System.out.print("Temporada: ");
                    int seasonUp = sc.nextInt();

                    DaoCrudMatchs.update(new Matchs(idUp, divUp, dateUp, homeUp, awayUp, ftagUp, fthgUp, ftrUp, seasonUp));
                    System.out.println("Partido actualizado.");
                    break;

                case 4:
                    System.out.print("ID partido a eliminar: ");
                    int idDel = sc.nextInt();

                    DaoCrudMatchs.delete(idDel);
                    System.out.println("Partido eliminado.");
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }
}
