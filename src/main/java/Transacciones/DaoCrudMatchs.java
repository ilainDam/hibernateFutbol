package Transacciones;

import ClasesMapear.Matchs;
import org.example.Conexion;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DaoCrudMatchs {

    public static void create(Matchs match) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            session.persist(match);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static List<Matchs> read() {
        List<Matchs> matchsList = null;
        Session session = Conexion.getInstance().getSession();
        try {
            matchsList = session.createQuery("from Matchs", Matchs.class).list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return matchsList;
    }

    public static void update(Matchs match) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            session.merge(match);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    public static void delete(int id_match) {
        Session session = Conexion.getInstance().getSession();
        Transaction ts = null;
        try {
            ts = session.beginTransaction();
            Matchs match = new Matchs();
            match.setId_match(id_match);
            session.remove(match);
            ts.commit();
        } catch (Exception e) {
            if (ts != null) ts.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
