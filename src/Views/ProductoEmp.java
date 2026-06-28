package Views;

import Interfaces.DAOProductoEmp;
import inventariotienda2.DAOProductoEmpImpl;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class ProductoEmp extends javax.swing.JPanel {

    public ProductoEmp() {
        initComponents();
        MostrarImagen();
        LoadProductos();
    }
    
    private void MostrarImagen(){
        try{
            Icon regreso = new ImageIcon(getClass().getResource("/Imagenes/LupaBuscar.png"));
            ImgBuscar.setIcon(regreso);
        }
        catch(Exception error){
            JOptionPane.showMessageDialog(null, "Error "+error);
        }
    }
    
    private void LoadProductos(){
        try{
            DAOProductoEmp dao = new DAOProductoEmpImpl();
            DefaultTableModel model1 = (DefaultTableModel) TblProducto.getModel();
            model1.setRowCount(0);
            dao.listar().forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getTipo(), p.getUnidad_medida(), p.getPrecio_compra(), p.getPrecio_venta(), p.getStock(), p.getNombre_proveedor()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR");
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        PnlBackground = new javax.swing.JPanel();
        ScpProducto = new javax.swing.JScrollPane();
        TblProducto = new javax.swing.JTable();
        TxtBuscar = new javax.swing.JTextField();
        PnlBuscar = new javax.swing.JPanel();
        ImgBuscar = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(848, 470));
        setMinimumSize(new java.awt.Dimension(848, 470));
        setPreferredSize(new java.awt.Dimension(848, 470));

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));
        PnlBackground.setMaximumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setMinimumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setPreferredSize(new java.awt.Dimension(848, 470));

        TblProducto.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblProducto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Nombre", "Descripcion", "Tipo", "Unidad de medida", "Precio Compra", "Precio Venta", "Stock", "Proveedor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScpProducto.setViewportView(TblProducto);

        TxtBuscar.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtBuscar.setForeground(new java.awt.Color(204, 204, 204));
        TxtBuscar.setText("Buscar producto por nombre");
        TxtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                TxtBuscarFocusLost(evt);
            }
        });
        TxtBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtBuscarMouseClicked(evt);
            }
        });

        PnlBuscar.setBackground(new java.awt.Color(209, 206, 225));
        PnlBuscar.setMaximumSize(new java.awt.Dimension(30, 30));
        PnlBuscar.setMinimumSize(new java.awt.Dimension(30, 30));
        PnlBuscar.setPreferredSize(new java.awt.Dimension(30, 30));

        ImgBuscar.setBackground(new java.awt.Color(255, 255, 255));
        ImgBuscar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ImgBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgBuscar.setMaximumSize(new java.awt.Dimension(30, 30));
        ImgBuscar.setMinimumSize(new java.awt.Dimension(30, 30));
        ImgBuscar.setPreferredSize(new java.awt.Dimension(30, 30));
        ImgBuscar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImgBuscarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                ImgBuscarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                ImgBuscarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout PnlBuscarLayout = new javax.swing.GroupLayout(PnlBuscar);
        PnlBuscar.setLayout(PnlBuscarLayout);
        PnlBuscarLayout.setHorizontalGroup(
            PnlBuscarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBuscarLayout.createSequentialGroup()
                .addComponent(ImgBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PnlBuscarLayout.setVerticalGroup(
            PnlBuscarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ImgBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap(29, Short.MAX_VALUE)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ScpProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 794, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(ScpProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void TxtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_TxtBuscarFocusLost
        if (TxtBuscar.getText().trim().isEmpty()) {
            TxtBuscar.setText("Buscar producto por nombre");
            TxtBuscar.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtBuscarFocusLost

    private void TxtBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtBuscarMouseClicked
        if(TxtBuscar.getText().equals("Buscar producto por nombre")){
            TxtBuscar.setText("");
            TxtBuscar.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_TxtBuscarMouseClicked

    private void ImgBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseClicked
        String buscar = TxtBuscar.getText().trim();
        
        if(TxtBuscar.getText().equals("Buscar producto por nombre")){
            JOptionPane.showMessageDialog(null, "ESCRIBE EL NOMBRE DEL PRODUCTO A BUSCAR");
        } else{
            try {
                DAOProductoEmp dao = new DAOProductoEmpImpl();
                List<Modelos.Producto> lista = dao.buscar(buscar);

                DefaultTableModel modelo = (DefaultTableModel) TblProducto.getModel();
                modelo.setRowCount(0);

                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "NO SE ENCONTRO NINGUN PRODUCTO");
                    TxtBuscar.setText("");
                } else {
                    lista.forEach((p) -> modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getTipo(), p.getUnidad_medida(), p.getPrecio_compra(), p.getPrecio_venta(), p.getStock(), p.getNombre_proveedor()}));
                    JOptionPane.showMessageDialog(null, "PRODUCTOS ENCONTRADOS");
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error general: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_ImgBuscarMouseClicked

    private void ImgBuscarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseEntered
        PnlBuscar.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_ImgBuscarMouseEntered

    private void ImgBuscarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseExited
        PnlBuscar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_ImgBuscarMouseExited


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel ImgBuscar;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlBuscar;
    private javax.swing.JScrollPane ScpProducto;
    private javax.swing.JTable TblProducto;
    private javax.swing.JTextField TxtBuscar;
    private javax.swing.JComboBox<String> jComboBox1;
    // End of variables declaration//GEN-END:variables
}