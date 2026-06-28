package Views;

import Interfaces.DAOProveedor;
import inventariotienda2.DAOProveedorImpl;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Proveedor extends javax.swing.JPanel {

    public Proveedor() {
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

    private boolean validarCampos() {
        String nombre = TxtNombre.getText().trim();
        String correo = TxtCorreo.getText().trim();
        String telefono = TxtTelefono.getText().trim();
        String direccion = TxtDireccion.getText().trim();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(null, "SE DEBEN LLENAR TODOS LOS CAMPOS");
            return false;
        }

        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+")) {
            JOptionPane.showMessageDialog(null, "EL NOMBRE SOLO DEBE CONTENER LETRAS Y ESPACIOS");
            return false;
        }

        if (!correo.matches("^[a-zA-Z0-9._%+-]+@(gmail\\.com|upsin\\.edu\\.mx)$")) {
            JOptionPane.showMessageDialog(null, "CORREO NO VALIDO. SOLO SE PERMITEN @gmail.com O @upsin.edu.mx");
            return false;
        }

        if (!telefono.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(null, "EL TELEFONO DEBE TENER 10 DIGITOS NUMERICOS");
            return false;
        }

        if (!direccion.matches("[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s#\\.,-]+")) {
            JOptionPane.showMessageDialog(null, "LA DIRECCION SOLO DEBE CONTENER LETRAS, NUMEROS Y CARACTERES VALIDOS (#,.,-)");
            return false;
        }

        return true;
    }
    
    public void LoadProveedores(){
        try{
            DAOProveedor dao = new DAOProveedorImpl();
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
        PnlMenu1 = new javax.swing.JPanel();
        BtnAniadir = new javax.swing.JButton();
        BtnEditar = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        PnlMenu2 = new javax.swing.JPanel();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblTelefono = new javax.swing.JLabel();
        TxtTelefono = new javax.swing.JTextField();
        LblCorreo = new javax.swing.JLabel();
        TxtCorreo = new javax.swing.JTextField();
        LblDireccion = new javax.swing.JLabel();
        TxtDireccion = new javax.swing.JTextField();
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

        PnlMenu1.setBackground(new java.awt.Color(70, 73, 90));

        BtnAniadir.setBackground(new java.awt.Color(209, 206, 225));
        BtnAniadir.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnAniadir.setText("Añadir");
        BtnAniadir.setBorder(null);
        BtnAniadir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnAniadir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnAniadirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnAniadirMouseExited(evt);
            }
        });
        BtnAniadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAniadirActionPerformed(evt);
            }
        });

        BtnEditar.setBackground(new java.awt.Color(209, 206, 225));
        BtnEditar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnEditar.setText("Editar");
        BtnEditar.setBorder(null);
        BtnEditar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEditar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnEditarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnEditarMouseExited(evt);
            }
        });
        BtnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEditarActionPerformed(evt);
            }
        });

        BtnEliminar.setBackground(new java.awt.Color(209, 206, 225));
        BtnEliminar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setBorder(null);
        BtnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnEliminarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnEliminarMouseExited(evt);
            }
        });
        BtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlMenu1Layout = new javax.swing.GroupLayout(PnlMenu1);
        PnlMenu1.setLayout(PnlMenu1Layout);
        PnlMenu1Layout.setHorizontalGroup(
            PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnAniadir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        PnlMenu1Layout.setVerticalGroup(
            PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(BtnAniadir, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        PnlMenu2.setBackground(new java.awt.Color(70, 73, 90));

        LblNombre.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblNombre.setForeground(new java.awt.Color(251, 225, 52));
        LblNombre.setText("Nombre:");

        TxtNombre.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblTelefono.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTelefono.setForeground(new java.awt.Color(251, 225, 52));
        LblTelefono.setText("Telefono:");

        TxtTelefono.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblCorreo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCorreo.setForeground(new java.awt.Color(251, 225, 52));
        LblCorreo.setText("Correo:");

        TxtCorreo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblDireccion.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblDireccion.setForeground(new java.awt.Color(251, 225, 52));
        LblDireccion.setText("Dirección:");

        TxtDireccion.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        javax.swing.GroupLayout PnlMenu2Layout = new javax.swing.GroupLayout(PnlMenu2);
        PnlMenu2.setLayout(PnlMenu2Layout);
        PnlMenu2Layout.setHorizontalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNombre)
                    .addComponent(LblTelefono))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TxtNombre)
                    .addComponent(TxtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblDireccion)
                    .addComponent(LblCorreo))
                .addGap(25, 25, 25)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TxtCorreo)
                    .addComponent(TxtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(286, Short.MAX_VALUE))
        );
        PnlMenu2Layout.setVerticalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenu2Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PnlMenu2Layout.createSequentialGroup()
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlMenu2Layout.createSequentialGroup()
                                .addComponent(LblCorreo)
                                .addGap(9, 9, 9))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenu2Layout.createSequentialGroup()
                                .addComponent(TxtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblDireccion)
                            .addComponent(TxtDireccion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(PnlMenu2Layout.createSequentialGroup()
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNombre)
                            .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblTelefono)
                            .addComponent(TxtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(22, 22, 22))
        );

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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(39, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(TxtBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(PnlMenu2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ScpProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 634, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(37, 37, 37))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ScpProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(PnlMenu2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(42, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnAniadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAniadirActionPerformed
        if (!validarCampos()) return;
        
        Modelos.Proveedor proveedor = new Modelos.Proveedor();
        proveedor.setNombre(TxtNombre.getText());
        proveedor.setCorreo(TxtCorreo.getText());
        proveedor.setTelefono(TxtTelefono.getText());
        proveedor.setDireccion(TxtDireccion.getText());
        
        try{
            DAOProveedor dao = new DAOProveedorImpl();
            dao.aniadir(proveedor);
            JOptionPane.showMessageDialog(null, "PROVEEDOR REGISTRADO");
            
            TxtNombre.setText("");
            TxtCorreo.setText("");
            TxtTelefono.setText("");
            TxtDireccion.setText("");
            
            LoadProveedores();
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "NO SE PUDO REGISTRAR");
        }
    }//GEN-LAST:event_BtnAniadirActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        int selectedRow = TblProveedor.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UNO O MÁS PROVEEDORES A ELIMINAR");
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(null, "¿ESTÁS SEGURO DE ELIMINAR ESTE PROVEEDOR?", "CONFIRMAR", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        
        try {
            int idProveedor = (int) TblProveedor.getValueAt(selectedRow, 0);

            DAOProveedor dao = new DAOProveedorImpl();
            dao.eliminar(idProveedor);

            DefaultTableModel model1 = (DefaultTableModel) TblProveedor.getModel();
            model1.removeRow(selectedRow);
            
            JOptionPane.showMessageDialog(null, "PROVEEDOR ELIMINADO EXITOSAMENTE");
        }
        catch (Exception e) {
            if (e.getMessage().contains("productos o compras asociadas")) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR AL ELIMINAR", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "El proveedor tiene productos asociados, no se pudo eliminar.");
            }
        }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditarActionPerformed
        int selectedRow = TblProveedor.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN PROVEEDOR PARA EDITAR");
            return;
        }

        int idProveedor = (int) TblProveedor.getValueAt(selectedRow, 0);

        try {

            DAOProveedor dao = new DAOProveedorImpl();
            Modelos.Proveedor proveedor = dao.getProveedorId(idProveedor);

            EditarProveedor editar = new EditarProveedor(proveedor, this);
            editar.setVisible(true);
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS DATOS DEL PROVEEDOR"+e);
        }
    }//GEN-LAST:event_BtnEditarActionPerformed

    private void BtnAniadirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAniadirMouseEntered
        BtnAniadir.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnAniadirMouseEntered

    private void BtnEditarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEditarMouseEntered
        BtnEditar.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnEditarMouseEntered

    private void BtnEliminarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseEntered
        BtnEliminar.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnEliminarMouseEntered

    private void BtnAniadirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAniadirMouseExited
        BtnAniadir.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnAniadirMouseExited

    private void BtnEditarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEditarMouseExited
        BtnEditar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnEditarMouseExited

    private void BtnEliminarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEliminarMouseExited
        BtnEliminar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnEliminarMouseExited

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
                DAOProveedor dao = new DAOProveedorImpl();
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
    private javax.swing.JButton BtnAniadir;
    private javax.swing.JButton BtnEditar;
    private javax.swing.JButton BtnEliminar;
    private javax.swing.JLabel ImgBuscar;
    private javax.swing.JLabel LblCorreo;
    private javax.swing.JLabel LblDireccion;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblTelefono;
    private javax.swing.JPanel PnlBuscar;
    private javax.swing.JPanel PnlMenu1;
    private javax.swing.JPanel PnlMenu2;
    private javax.swing.JScrollPane ScpProveedor;
    private javax.swing.JTable TblProveedor;
    private javax.swing.JTextField TxtBuscar;
    private javax.swing.JTextField TxtCorreo;
    private javax.swing.JTextField TxtDireccion;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JTextField TxtTelefono;
    // End of variables declaration//GEN-END:variables
}