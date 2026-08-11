package tablas;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import modelo.ProductoModelo;

public class ModeloTablaProducto extends AbstractTableModel {

	private static final long serialVersionUID = 1L;

	private String[] columnas = { "Código", "Nombre", "Tipo", "Descripción", "Estado" };

	private List<ProductoModelo> lista = new ArrayList<ProductoModelo>();

	public void setLista(List<ProductoModelo> lista) {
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

		ProductoModelo producto = lista.get(fila);

		switch (columna) {

		case 0:
			return producto.getIdProducto();

		case 1:
			return producto.getNombreProducto();

		case 2:
			return producto.getTipoProducto();

		case 3:
			return producto.getDescripcion();

		case 4:
			return producto.isEstado() ? "ACTIVO" : "INACTIVO";

		default:
			return null;
		}

	}

}