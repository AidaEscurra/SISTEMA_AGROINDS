package dao;

import modelo.MateriaPrimaModelo;
import util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class MateriaPrimaDAO {

	// Búsqueda por filtro según el nombre, descripción o unidad de medida
	public List<MateriaPrimaModelo> buscarPorFiltro(String filtro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<MateriaPrimaModelo> lista = new ArrayList<>();
		try {
			String texto = (filtro != null) ? filtro.trim() : "";
			Long idBuscado = null;
			if (!texto.isEmpty()) {
				try {
					idBuscado = Long.parseLong(texto);
				} catch (NumberFormatException ignored) {
					idBuscado = null;
				}
			}

			String hql = "SELECT m FROM MateriaPrimaModelo m "
					+ "WHERE LOWER(m.nombre) LIKE :filtro "
					+ "OR LOWER(m.descripcion) LIKE :filtro "
					+ "OR LOWER(m.unidadMedida) LIKE :filtro "
					+ (idBuscado != null ? "OR m.idMateriaPrima = :id " : "");

			Query<MateriaPrimaModelo> query = session.createQuery(hql, MateriaPrimaModelo.class);
			query.setParameter("filtro", "%" + texto.toLowerCase() + "%");
			if (idBuscado != null) {
				query.setParameter("id", idBuscado);
			}
			lista = query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return lista;
	}

	public void guardar(MateriaPrimaModelo materia) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.persist(materia);
			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public List<MateriaPrimaModelo> listarTodo() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery("FROM MateriaPrimaModelo", MateriaPrimaModelo.class).list();
		}
	}

	public void eliminar(MateriaPrimaModelo objeto) {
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

}
