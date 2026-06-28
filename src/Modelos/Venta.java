package Modelos;

public class Venta {
    private int id;
    private int cantidad;
    private float precio_unitario;
    private float precio_total;
    private int id_producto;
    private int id_usuario;
    private String nombre_producto;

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

    public int getId_usuario() {
        return id_usuario;
    }

    public String getNombre_producto() {
        return nombre_producto;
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

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public void setNombre_producto(String nombre_producto) {
        this.nombre_producto = nombre_producto;
    }
}