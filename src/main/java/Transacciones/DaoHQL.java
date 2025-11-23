package Transacciones;

import ClasesMapear.Divisions;
import ClasesMapear.Matchs;
import org.example.Conexion;
import org.hibernate.Session;

import java.util.ArrayList;
import java.util.List;

public class DaoHQL {

    public static List<Matchs> partidosEspania2007() {
        List<Matchs> resultados = null;
        Session session = Conexion.getInstance().getSession();
        try {
            resultados = session.createQuery(
                            "select m " +
                                    "from Matchs m, Divisions d " +
                                    "where m.division = d.division " +
                                    "and d.country = :country " +
                                    "and m.season = :season", Matchs.class)
                    .setParameter("country", "Spain")
                    .setParameter("season", 2007)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return resultados;
    }

    public static Double maxGolesVisitante() {
        Double maxGoles = null;
        Session session = Conexion.getInstance().getSession();
        try {
            maxGoles = session.createQuery(
                            "select max(m.ftag) from Matchs m", Double.class)
                    .uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return maxGoles;
    }

    public static List<String> conteoPartidosPorEquipoYTemporada() {
        List<String> resultados = null;
        Session session = Conexion.getInstance().getSession();
        try {
            resultados = session.createQuery(
                    "select concat(m.homeTeam, ' | ', m.season, ' | ', count(m.id_match)) " +
                            "from Matchs m " +
                            "group by m.homeTeam, m.season " +
                            "order by m.homeTeam, m.season",
                    String.class
            ).list();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return resultados;
    }



    public static List<Divisions> divisionesCon5Goles() {
        List<Divisions> divisiones = null;
        Session session = Conexion.getInstance().getSession();
        try {
            divisiones = session.createQuery(
                            "select distinct d " +
                                    "from Divisions d, Matchs m " +
                                    "where m.division = d.division " +
                                    "and (m.fthg >= 5 or m.ftag >= 5)", Divisions.class)
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return divisiones;
    }

    public static List<Matchs> partidosTenerifeZaragoza() {
        List<Matchs> partidos = null;
        Session session = Conexion.getInstance().getSession();
        try {
            partidos = session.createQuery(
                            "from Matchs m " +
                                    "where (m.homeTeam = :equipo1 and m.awayTeam = :equipo2) " +
                                    "   or (m.homeTeam = :equipo2 and m.awayTeam = :equipo1)",
                            Matchs.class)
                    .setParameter("equipo1", "Tenerife")
                    .setParameter("equipo2", "Zaragoza")
                    .list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return partidos;
    }
}
