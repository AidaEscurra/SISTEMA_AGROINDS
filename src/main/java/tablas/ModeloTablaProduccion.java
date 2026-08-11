package tablas;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import modelo.ProduccionModelo;

public class ModeloTablaProduccion extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private String[] columnas = { "Código", "Fecha", "Producto", "Cantidad", "Funcionario" };

	private List<ProduccionModelo> lista = new ArrayList<ProduccionModelo>();

	public void setLista(List<ProduccionModelo> lista) {
		this.lista = lista;
		fireTableDataChanged();
	}

	@Override
	public int getRowCount() {
		return lista.size();
	}

	@Override
	public int getColumnCount() {
		return columnas.length;
	}

	@Override
	public String getColumnName(int column) {
		return columnas[column];
	}

	@Override
	public Object getValueAt(int fila, int columna) {

		ProduccionModelo produccion = lista.get(fila);

		switch (columna) {

		case 0:
			return produccion.getIdProduccion();

		case 1:
			return produccion.getFechaProduccion();

		case 2:
			return produccion.getProducto() != null ? produccion.getProducto().getNombreProducto() : "";

		case 3:
			return produccion.getCantidadProducida();

		case 4:
			return (produccion.getFuncionario() != null && produccion.getFuncionario().getPersona() != null)
					? produccion.getFuncionario().getPersona().getNombre() + " "
							+ produccion.getFuncionario().getPersona().getApellido()
					: "";

		default:
			return null;
		}

	}

}