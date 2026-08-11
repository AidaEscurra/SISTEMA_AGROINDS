package dao;

import modelo.ProduccionModelo;
import util.HibernateUtil;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ProduccionDAO {

	public void guardar(ProduccionModelo produccion) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();

			session.persist(produccion);

			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public void eliminar(ProduccionModelo objeto) {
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

	public List<ProduccionModelo> buscarPorFiltro(String filtro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<ProduccionModelo> lista = new ArrayList<>();
		try {
			String hql = "SELECT DISTINCT p FROM ProduccionModelo p " + "JOIN FETCH p.funcionario f "
					+ "JOIN FETCH p.producto pr " + "JOIN FETCH f.persona pe "
					+ "WHERE LOWER(pr.nombreProducto) LIKE :filtro " + "OR LOWER(pe.nombre) LIKE :filtro "
					+ "OR LOWER(pe.apellido) LIKE :filtro";
			Query<ProduccionModelo> query = session.createQuery(hql, ProduccionModelo.class);
			query.setParameter("filtro", "%" + filtro.toLowerCase().trim() + "%");
			lista = query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return lista;
	}
}