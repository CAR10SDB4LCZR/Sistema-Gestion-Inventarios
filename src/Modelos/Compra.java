package Modelos;

public class Compra {
    private int id;
    private int cantidad;
    private float precio_unitario;
    private float precio_total;
    private int id_producto;
    private int id_proveedor;
    private String nombre_producto;
    private String nombre_proveedor;

    public int getId() {
        return id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public float getPrecio_unitario() {
        return precio_unitario;
    }

    public float getPrecio_total() {
        return precio_total;
    }

    public int getId_producto() {
        return id_producto;
    }

    public int getId_proveedor() {
        return id_proveedor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio_unitario(float precio_unitario) {
        this.precio_unitario = precio_unitario;
    }

    public void setPrecio_total(float precio_total) {
        this.precio_total = precio_total;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public void setId_proveedor(int id_proveedor) {
        this.id_proveedor = id_proveedor;
    }

    public String getNombre_producto() {
        return nombre_producto;
    }

    public String getNombre_proveedor() {
        return nombre_proveedor;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }

    public void setNombre_proveedor(String nombre_proveedor) {
        this.nombre_proveedor = nombre_proveedor;
    }
}