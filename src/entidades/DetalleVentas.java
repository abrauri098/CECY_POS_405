package entidades;

import data.DataDetalleVentas;

public class DetalleVentas {
	
	private int idDetalle;
	private int idVenta;
	private int idProducto;
	private int cantidad;
	private double precioVenta;

	DataDetalleVentas dp = new DataDetalleVentas();

	public DetalleVentas() {
		super();
	}

	public DetalleVentas(int idDetalle, int idVenta, int idProducto, int cantidad, double precioVenta) {
		super();
		this.idDetalle = idDetalle;
		this.idVenta = idVenta;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
		this.precioVenta = precioVenta;
	}
	public DetalleVentas(int idVenta, int idProducto, int cantidad, double precioVenta) {
		super();
		this.idVenta = idVenta;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
		this.precioVenta = precioVenta;
	}

	
	public boolean insertarDetalle() {
		return dp.insertarDetalle(this);
	}

	public int getIdDetalle() {
		return idDetalle;
	}

	public void setIdDetalle(int idDetalle) {
		this.idDetalle = idDetalle;
	}

	public int getIdVenta() {
		return idVenta;
	}

	public void setIdVenta(int idVenta) {
		this.idVenta = idVenta;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public double getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(double precioVenta) {
		this.precioVenta = precioVenta;
	}
}