package dao;

import modelo.ProductoModelo;
import util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

	public void guardar(ProductoModelo producto) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();
			session.persist(producto);
			tx.commit();
		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public List<ProductoModelo> listarProductos() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery("FROM ProductoModelo", ProductoModelo.class).list();
		}
	}

	public List<ProductoModelo> buscarPorFiltro(String filtro) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<ProductoModelo> lista = new ArrayList<>();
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

			String hql = "SELECT p FROM ProductoModelo p "
					+ "WHERE LOWER(p.nombreProducto) LIKE :filtro "
					+ "OR LOWER(p.tipoProducto) LIKE :filtro "
					+ "OR LOWER(p.descripcion) LIKE :filtro "
					+ (idBuscado != null ? "OR p.idProducto = :id " : "");

			Query<ProductoModelo> query = session.createQuery(hql, ProductoModelo.class);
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

	public void eliminar(ProductoModelo objeto) {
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