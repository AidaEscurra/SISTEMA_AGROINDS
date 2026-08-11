package dao;

import modelo.DetalleProduccionModelo;
import util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class DetalleProduccionDAO {

	public void eliminar(DetalleProduccionModelo objeto) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.remove(objeto);
			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			throw e;
		}
	}

	public List<DetalleProduccionModelo> buscarPorProduccion(Long idProduccion) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery(
					"SELECT d FROM DetalleProduccionModelo d " + "JOIN FETCH d.materiaPrima "
							+ "JOIN FETCH d.produccion " + "WHERE d.produccion.idProduccion = :id",
					DetalleProduccionModelo.class).setParameter("id", idProduccion).list();
		}
	}

	public List<DetalleProduccionModelo> buscarPorFiltro(String filtro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<DetalleProduccionModelo> lista = new ArrayList<>();
		try {
			String hql = "SELECT d FROM DetalleProduccionModelo d " + "JOIN FETCH d.materiaPrima m "
					+ "JOIN FETCH d.produccion p " + "WHERE LOWER(m.nombre) LIKE :filtro "
					+ "OR CAST(p.idProduccion AS string) LIKE :filtro";
			Query<DetalleProduccionModelo> query = session.createQuery(hql, DetalleProduccionModelo.class);
			query.setParameter("filtro", "%" + filtro.toLowerCase().trim() + "%");
			lista = query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return lista;
	}

	public void guardar(DetalleProduccionModelo objeto) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.persist(objeto);
			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			throw e;
		}
	}
}