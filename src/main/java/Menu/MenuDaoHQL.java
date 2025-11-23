package Menu;

import Transacciones.DaoHQL;
import ClasesMapear.Matchs;
import ClasesMapear.Divisions;

import java.util.List;
import java.util.Scanner;

public class MenuDaoHQL {

    public static void menu() {
        int ganadosTenerife=0;
        int ganadosZaragoza=0;
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("---MENU HQL---");
            System.out.println("1. Partidos de España temporada 2007");
            System.out.println("2. Máximo de goles visitante");
            System.out.println("3. Conteo partidos por equipo y temporada");
            System.out.println("4. Divisiones con partidos de 5 goles o más");
            System.out.println("5. Partidos Tenerife vs Zaragoza");
            System.out.println("0. Volver");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    List<Matchs> esp = DaoHQL.partidosEspania2007();
                    esp.forEach(m -> System.out.println(m.toString()));
                    break;

                case 2:
                    Double max = DaoHQL.maxGolesVisitante();
                    System.out.println("Máximo goles visitante: " + max);
                    break;

                case 3:
                    List<String> conteos = DaoHQL.conteoPartidosPorEquipoYTemporada();
                    conteos.forEach(System.out::println);
                    break;

                case 4:
                    List<Divisions> divs = DaoHQL.divisionesCon5Goles();
                    divs.forEach(d ->
                            System.out.println(d.toString())
                    );
                    break;

                case 5:
                    List<Matchs> tenvszar = DaoHQL.partidosTenerifeZaragoza();
                    for (Matchs m : tenvszar) {
                        String home = m.getHomeTeam();
                        String away = m.getAwayTeam();
                        String r = m.getFtr();
                        System.out.println(m);
                        if (r.equals("D")) {
                        }
                        else if (r.equals("H")) {

                            if (home.equals("Tenerife")) {
                                ganadosTenerife++;
                            } else {
                                ganadosZaragoza++;
                            }

                        }
                        else if (r.equals("A")) {

                            if (away.equals("Tenerife")) {
                                ganadosTenerife++;
                            } else {
                                ganadosZaragoza++;
                            }
                        }
                    }
                    System.out.println("Tenerife ganó: " + ganadosTenerife + " partidos");
                    System.out.println("Zaragoza ganó: " + ganadosZaragoza + " partidos");
                    ganadosTenerife=0;
                    ganadosZaragoza=0;
                    break;
                case 0:
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }
}
