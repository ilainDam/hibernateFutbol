package Transacciones;

import ClasesMapear.Divisions;
import org.example.Conexion;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DaoCrudDivisions {

    public static void create(Divisions division) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            session.persist(division);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static List<Divisions> read() {
        List<Divisions> divisionsList = null;
        Session session = Conexion.getInstance().getSession();
        try {
            divisionsList = session.createQuery("from Divisions", Divisions.class).list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return divisionsList;
    }

    public static void update(Divisions division) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            session.merge(division);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void delete(String divisionName) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            Divisions division = new Divisions();
            division.setDivision(divisionName);
            session.remove(division);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
