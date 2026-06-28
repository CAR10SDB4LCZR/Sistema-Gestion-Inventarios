package Views;

import Interfaces.DAOProveedorEmp;
import inventariotienda2.DAOProveedorEmpImpl;
import java.awt.Color;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class ProveedorEmp extends javax.swing.JPanel {

    public ProveedorEmp() {
        initComponents();
        MostrarImagen();
        LoadProveedores();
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
    
    private void LoadProveedores(){
        try{
            DAOProveedorEmp dao = new DAOProveedorEmpImpl();
            DefaultTableModel model1 = (DefaultTableModel) TblProveedor.getModel();
            model1.setRowCount(0);
            dao.listar().forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getNombre(), p.getCorreo(), p.getTelefono(), p.getDireccion()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScpProveedor = new javax.swing.JScrollPane();
        TblProveedor = new javax.swing.JTable();
        TxtBuscar = new javax.swing.JTextField();
        PnlBuscar = new javax.swing.JPanel();
        ImgBuscar = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(848, 470));

        TblProveedor.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblProveedor.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Nombre", "Correo", "Telefono", "Direccion"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScpProveedor.setViewportView(TblProveedor);

        TxtBuscar.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtBuscar.setForeground(new java.awt.Color(204, 204, 204));
        TxtBuscar.setText("Buscar proveedor por nombre");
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 723, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(ScpProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 759, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(ScpProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void TxtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_TxtBuscarFocusLost
        if (TxtBuscar.getText().trim().isEmpty()) {
            TxtBuscar.setText("Buscar proveedor por nombre");
            TxtBuscar.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtBuscarFocusLost

    private void TxtBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtBuscarMouseClicked
        if(TxtBuscar.getText().equals("Buscar proveedor por nombre")){
            TxtBuscar.setText("");
            TxtBuscar.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_TxtBuscarMouseClicked

    private void ImgBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseClicked
        String buscar = TxtBuscar.getText().trim();
        
        if(TxtBuscar.getText().equals("Buscar proveedor por nombre")){
            JOptionPane.showMessageDialog(null, "ESCRIBE EL NOMBRE DEL PROVEEDOR A BUSCAR");
        } else{
            try {
                DAOProveedorEmp dao = new DAOProveedorEmpImpl();
                List<Modelos.Proveedor> lista = dao.buscar(buscar);
                DefaultTableModel modelo = (DefaultTableModel) TblProveedor.getModel();
                modelo.setRowCount(0);

                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "NO SE ENCONTRO NINGUN PROVEEDOR");
                    TxtBuscar.setText("");
                } else {
                    lista.forEach((p) -> modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getCorreo(), p.getTelefono(), p.getDireccion()}));
                    JOptionPane.showMessageDialog(null, "PROVEEDORES ENCONTRADOS");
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
    private javax.swing.JPanel PnlBuscar;
    private javax.swing.JScrollPane ScpProveedor;
    private javax.swing.JTable TblProveedor;
    private javax.swing.JTextField TxtBuscar;
    // End of variables declaration//GEN-END:variables
}