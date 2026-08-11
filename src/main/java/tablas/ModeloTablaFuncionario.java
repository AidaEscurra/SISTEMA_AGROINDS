package tablas;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import modelo.FuncionarioModelo;

public class ModeloTablaFuncionario extends AbstractTableModel {

	private String[] columnas = { "Código", "Funcionario", "Cargo", "Sector", "Estado" };

	private List<FuncionarioModelo> lista = new ArrayList<FuncionarioModelo>();

	public void setLista(List<FuncionarioModelo> lista) {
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

		FuncionarioModelo funcionario = lista.get(fila);

		switch (columna) {

		case 0:
			return funcionario.getIdFuncionario();

		case 1:
			return funcionario.getPersona().getNombre() + " " + funcionario.getPersona().getApellido();

		case 2:
			return funcionario.getCargo();

		case 3:
			return funcionario.getSector();

		case 4:
			return funcionario.isEstado() ? "ACTIVO" : "INACTIVO";

		default:
			return null;
		}

	}

}