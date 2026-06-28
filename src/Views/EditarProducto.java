package Views;

import Interfaces.DAOProducto;
import Interfaces.DAOProveedor;
import Modelos.Proveedor;
import Modelos.ProveedorComboItem;
import inventariotienda2.DAOProductoImpl;
import inventariotienda2.DAOProveedorImpl;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import java.util.List;

public class EditarProducto extends javax.swing.JFrame {

    private int idProducto;
    private Producto ventanaPrincipal;
    
    public EditarProducto(Modelos.Producto producto, Producto ventanaPrincipal) {
        initComponents();
        this.setLocationRelativeTo(null);
        MostrarImagen();
        cargarProveedores();
        setTitle("Editar Producto");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
        
        this.ventanaPrincipal = ventanaPrincipal;
        this.idProducto = producto.getId();
        
        TxtNombre.setText(producto.getNombre());
        TxtDescripcion.setText(producto.getDescripcion());
        TxtPrecioCompra.setText(String.valueOf(producto.getPrecio_compra()));
        TxtPrecioVenta.setText(String.valueOf(producto.getPrecio_venta()));
        CbxTipo.setSelectedItem(producto.getTipo());
        CbxMedida.setSelectedItem(producto.getUnidad_medida());
        
        for (int i = 0; i < CbxProveedor.getItemCount(); i++) {
            ProveedorComboItem item = CbxProveedor.getItemAt(i);
            if (item.getId() == producto.getId_proveedor()) {
                CbxProveedor.setSelectedIndex(i);
                break;
            }
        }
    }
    
    private void MostrarImagen(){
        try{
            Icon regreso = new ImageIcon(getClass().getResource("/Imagenes/FlechaRegresar.png"));
            ImgRegreso.setIcon(regreso);
        }
        catch(Exception error){
            JOptionPane.showMessageDialog(null, "Error "+error);
        }
    }
    
    private boolean validarCampos() {
        String nombre = TxtNombre.getText().trim();
        String descripcion = TxtDescripcion.getText().trim();
        String precioCompra = TxtPrecioCompra.getText().trim();
        String precioVenta = TxtPrecioVenta.getText().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || precioCompra.isEmpty() || precioVenta.isEmpty()) {
            JOptionPane.showMessageDialog(null, "SE DEBEN LLENAR TODOS LOS CAMPOS");
            return false;
        }

        if (!precioCompra.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(null, "PRECIO DE COMPRA NO VALIDO. USA SOLO NUMEROS O DECIMALES.");
            return false;
        }

        if (!precioVenta.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(null, "PRECIO DE VENTA NO VALIDO. USA SOLO NUMEROS O DECIMALES.");
            return false;
        }

        return true;
    }

    private void cargarProveedores() {
        try {
            DAOProveedor daoProveedor = new DAOProveedorImpl();
            List<Proveedor> proveedores = daoProveedor.listar();
            CbxProveedor.removeAllItems();

            for (Proveedor p : proveedores) {
                ProveedorComboItem item = new ProveedorComboItem(p.getId(), p.getNombre());
                CbxProveedor.addItem(item);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar proveedores: " + ex.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PnlBackground = new javax.swing.JPanel();
        PnlTitulo = new javax.swing.JPanel();
        LblTitulo = new javax.swing.JLabel();
        PnlRegreso = new javax.swing.JPanel();
        ImgRegreso = new javax.swing.JLabel();
        LblMensaje = new javax.swing.JLabel();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblDesripcion = new javax.swing.JLabel();
        TxtDescripcion = new javax.swing.JTextField();
        LblPrecioCompra = new javax.swing.JLabel();
        TxtPrecioCompra = new javax.swing.JTextField();
        LblPrecioVenta = new javax.swing.JLabel();
        TxtPrecioVenta = new javax.swing.JTextField();
        LblTipo = new javax.swing.JLabel();
        CbxTipo = new javax.swing.JComboBox<>();
        LblMedida = new javax.swing.JLabel();
        CbxMedida = new javax.swing.JComboBox<>();
        LblProveedor = new javax.swing.JLabel();
        BtnGuardar = new javax.swing.JButton();
        CbxProveedor = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(544, 400));
        setUndecorated(true);
        setResizable(false);

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));

        PnlTitulo.setBackground(new java.awt.Color(251, 225, 52));
        PnlTitulo.setMaximumSize(new java.awt.Dimension(224, 80));
        PnlTitulo.setMinimumSize(new java.awt.Dimension(224, 80));
        PnlTitulo.setPreferredSize(new java.awt.Dimension(224, 80));

        LblTitulo.setFont(new java.awt.Font("Tw Cen MT", 1, 36)); // NOI18N
        LblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblTitulo.setText("Editar Producto");

        PnlRegreso.setBackground(new java.awt.Color(251, 225, 52));
        PnlRegreso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PnlRegreso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PnlRegresoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PnlRegresoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PnlRegresoMouseExited(evt);
            }
        });

        ImgRegreso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ImgRegreso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgRegreso.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ImgRegreso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImgRegresoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ImgRegresoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ImgRegresoMouseExited(evt);
            }
        });

        javax.swing.GroupLayout PnlRegresoLayout = new javax.swing.GroupLayout(PnlRegreso);
        PnlRegreso.setLayout(PnlRegresoLayout);
        PnlRegresoLayout.setHorizontalGroup(
            PnlRegresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlRegresoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImgRegreso, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PnlRegresoLayout.setVerticalGroup(
            PnlRegresoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlRegresoLayout.createSequentialGroup()
                .addComponent(ImgRegreso, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 7, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PnlTituloLayout = new javax.swing.GroupLayout(PnlTitulo);
        PnlTitulo.setLayout(PnlTituloLayout);
        PnlTituloLayout.setHorizontalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(LblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PnlTituloLayout.createSequentialGroup()
                .addComponent(PnlRegreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        PnlTituloLayout.setVerticalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlTituloLayout.createSequentialGroup()
                .addComponent(PnlRegreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        LblMensaje.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMensaje.setForeground(new java.awt.Color(204, 204, 204));
        LblMensaje.setText("Puedes editar los datos");

        LblNombre.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblNombre.setText("Nombre:");

        TxtNombre.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblDesripcion.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblDesripcion.setText("Descripcion:");

        TxtDescripcion.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblPrecioCompra.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblPrecioCompra.setText("Precio Compra:");

        TxtPrecioCompra.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblPrecioVenta.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblPrecioVenta.setText("Precio Venta:");

        TxtPrecioVenta.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblTipo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTipo.setForeground(new java.awt.Color(11, 13, 12));
        LblTipo.setText("Tipo:");

        CbxTipo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxTipo.setForeground(new java.awt.Color(11, 13, 12));
        CbxTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bebida", "Comestible", "Fruta/Verdura", "Producto de limpieza" }));
        CbxTipo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        LblMedida.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMedida.setForeground(new java.awt.Color(11, 13, 12));
        LblMedida.setText("Unidad Medida:");

        CbxMedida.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxMedida.setForeground(new java.awt.Color(11, 13, 12));
        CbxMedida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Unidad", "Kilos" }));
        CbxMedida.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        LblProveedor.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblProveedor.setText("Proveedor:");

        BtnGuardar.setBackground(new java.awt.Color(209, 206, 225));
        BtnGuardar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnGuardar.setText("Guardar");
        BtnGuardar.setBorder(null);
        BtnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnGuardar.setMaximumSize(new java.awt.Dimension(77, 23));
        BtnGuardar.setMinimumSize(new java.awt.Dimension(77, 23));
        BtnGuardar.setPreferredSize(new java.awt.Dimension(77, 23));
        BtnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnGuardarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnGuardarMouseExited(evt);
            }
        });
        BtnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGuardarActionPerformed(evt);
            }
        });

        CbxProveedor.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxProveedor.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(213, 213, 213)
                .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblMensaje)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblNombre)
                            .addComponent(LblDesripcion)
                            .addComponent(LblTipo)
                            .addComponent(LblProveedor))
                        .addGap(24, 24, 24)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(TxtNombre)
                                            .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblPrecioVenta)
                                            .addComponent(LblPrecioCompra)))
                                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                        .addComponent(CbxTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(LblMedida)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(TxtPrecioVenta, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TxtPrecioCompra, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(CbxMedida, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(CbxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(26, 26, 26))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addComponent(PnlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(LblMensaje)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNombre)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(LblPrecioCompra)
                                .addGap(15, 15, 15)
                                .addComponent(LblPrecioVenta))
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(9, 9, 9)
                                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(LblDesripcion))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CbxTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblMedida)
                            .addComponent(LblTipo)))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(TxtPrecioCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtPrecioVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(CbxMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblProveedor)
                    .addComponent(CbxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(66, 66, 66))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ImgRegresoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgRegresoMouseClicked
        JOptionPane.showMessageDialog(null, "NO SE EDITO LA INFORMACION");
        this.dispose();
    }//GEN-LAST:event_ImgRegresoMouseClicked

    private void BtnGuardarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseEntered
        BtnGuardar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnGuardarMouseEntered

    private void BtnGuardarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnGuardarMouseExited
        BtnGuardar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnGuardarMouseExited

    private void ImgRegresoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgRegresoMouseEntered
        PnlRegreso.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_ImgRegresoMouseEntered

    private void PnlRegresoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PnlRegresoMouseEntered
        PnlRegreso.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_PnlRegresoMouseEntered

    private void PnlRegresoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PnlRegresoMouseExited
        PnlRegreso.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_PnlRegresoMouseExited

    private void ImgRegresoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgRegresoMouseExited
        PnlRegreso.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_ImgRegresoMouseExited

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        String nombre = TxtNombre.getText().trim();
        float precioCompra = Float.parseFloat(TxtPrecioCompra.getText().trim());
        String descripcion = TxtDescripcion.getText().trim();
        float precioVenta = Float.parseFloat(TxtPrecioVenta.getText().trim());
        String tipo = CbxTipo.getSelectedItem().toString();
        String unidadMedida = CbxMedida.getSelectedItem().toString();
        ProveedorComboItem seleccionado = (ProveedorComboItem) CbxProveedor.getSelectedItem();

        if (!validarCampos()) return;

        try {
            Modelos.Producto producto = new Modelos.Producto();
            producto.setId(idProducto);
            producto.setNombre(nombre);
            producto.setPrecio_compra(precioCompra);
            producto.setDescripcion(descripcion);
            producto.setPrecio_venta(precioVenta);
            producto.setId_proveedor(seleccionado.getId());
            producto.setTipo(tipo);
            producto.setUnidad_medida(unidadMedida);

            DAOProducto dao = new DAOProductoImpl();
            dao.editar(producto);

            JOptionPane.showMessageDialog(null, "PRODUCTO EDITADO CORRECTAMENTE");
            ventanaPrincipal.LoadProductos();
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL EDITAR EL PRODUCTO");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void PnlRegresoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PnlRegresoMouseClicked
        JOptionPane.showMessageDialog(null, "NO SE EDITO LA INFORMACION");
        this.dispose();
    }//GEN-LAST:event_PnlRegresoMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnGuardar;
    private javax.swing.JComboBox<String> CbxMedida;
    private javax.swing.JComboBox<ProveedorComboItem> CbxProveedor;
    private javax.swing.JComboBox<String> CbxTipo;
    private javax.swing.JLabel ImgRegreso;
    private javax.swing.JLabel LblDesripcion;
    private javax.swing.JLabel LblMedida;
    private javax.swing.JLabel LblMensaje;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblPrecioCompra;
    private javax.swing.JLabel LblPrecioVenta;
    private javax.swing.JLabel LblProveedor;
    private javax.swing.JLabel LblTipo;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlRegreso;
    private javax.swing.JPanel PnlTitulo;
    private javax.swing.JTextField TxtDescripcion;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JTextField TxtPrecioCompra;
    private javax.swing.JTextField TxtPrecioVenta;
    // End of variables declaration//GEN-END:variables
}