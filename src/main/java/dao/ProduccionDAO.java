package dao;

import modelo.DetalleProduccionModelo;
import modelo.MateriaPrimaModelo;
import modelo.ProduccionModelo;
import util.HibernateUtil;

import java.time.LocalDate;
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
	
	public List<ProduccionModelo> buscarPorRangoFechas(LocalDate fechaDesde, LocalDate fechaHasta) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<ProduccionModelo> lista = new ArrayList<>();
		try {
			String hql = "SELECT DISTINCT p FROM ProduccionModelo p "
					+ "JOIN FETCH p.funcionario f "
					+ "JOIN FETCH p.producto pr "
					+ "JOIN FETCH f.persona pe "
					+ "WHERE p.fechaProduccion BETWEEN :fechaDesde AND :fechaHasta "
					+ "ORDER BY p.fechaProduccion ASC, p.idProduccion ASC";
			Query<ProduccionModelo> query = session.createQuery(hql, ProduccionModelo.class);
			query.setParameter("fechaDesde", fechaDesde);
			query.setParameter("fechaHasta", fechaHasta);
			lista = query.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			session.close();
		}
		return lista;
	}

	// MÉTODO TRANSACCIONAL PARA PROCESAR PRODUCCIÓN Y REBAJAR STOCK
	public void guardarTransaccional(ProduccionModelo produccion) throws Exception {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();

			// 1. Validar y descontar stock de cada materia prima en el detalle
			for (DetalleProduccionModelo detalle : produccion.getDetalles()) {
				MateriaPrimaModelo mp = session.get(MateriaPrimaModelo.class,
						detalle.getMateriaPrima().getIdMateriaPrima());

				if (mp == null) {
					throw new Exception("Materia prima no encontrada en la base de datos.");
				}

				if (mp.getStockActual() < detalle.getCantidadUtilizada()) {
					throw new Exception("Stock insuficiente para: " + mp.getNombre() + ". Disponible: "
							+ mp.getStockActual() + " " + mp.getUnidadMedida());
				}

				// Restar stock actual de la materia prima
				mp.setStockActual(mp.getStockActual() - detalle.getCantidadUtilizada());
				session.merge(mp);
			}

			// 2. Guardar cabecera y detalles en un solo paso gracias a CascadeType.ALL
			session.persist(produccion);

			tx.commit(); // Confirmar la transacción completa
		} catch (Exception e) {
			if (tx != null)
				tx.rollback(); // Revertir cambios si hay algún error
			throw e;
		}
	}

}