package Modelos;

public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private String tipo;
    private String unidad_medida;
    private float precio_compra;
    private float precio_venta;
    private int stock;
    private int id_proveedor;
    private String nombre_proveedor;

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getUnidad_medida() {
        return unidad_medida;
    }

    public float getPrecio_compra() {
        return precio_compra;
    }

    public float getPrecio_venta() {
        return precio_venta;
    }

    public int getStock() {
        return stock;
    }

    public int getId_proveedor() {
        return id_proveedor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setUnidad_medida(String unidad_medida) {
        this.unidad_medida = unidad_medida;
    }

    public void setPrecio_compra(float precio_compra) {
        this.precio_compra = precio_compra;
    }

    public void setPrecio_venta(float precio_venta) {
        this.precio_venta = precio_venta;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void setId_proveedor(int id_proveedor) {
        this.id_proveedor = id_proveedor;
    }
    
    public String getNombre_proveedor() {
        return nombre_proveedor;
    }

    public void setNombre_proveedor(String nombre_proveedor) {
        this.nombre_proveedor = nombre_proveedor;
    }
}