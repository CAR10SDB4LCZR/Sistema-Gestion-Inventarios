package Views;

import Interfaces.DAOUsuario;
import inventariotienda2.DAOUsuarioImpl;
import java.awt.Color;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class Usuario extends javax.swing.JPanel {

    public Usuario() {
        initComponents();
        MostrarImagen();
        LoadUsuarios();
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
        String telefono = TxtTelefono.getText().trim();
        String correo = TxtCorreo.getText().trim();
        String contrasenia = TxtContrasenia.getText().trim();

        if (nombre.isEmpty() || correo.isEmpty() || telefono.isEmpty() || contrasenia.isEmpty()) {
            JOptionPane.showMessageDialog(null, "SE DEBEN LLENAR TODOS LOS CAMPOS");
            return false;
        }

        if (!telefono.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(null, "EL TELEFONO DEBE TENER 10 DIGITOS NUMERICOS");
            return false;
        }

        if (!correo.matches("^[a-zA-Z0-9._%+-]+@(gmail\\.com|upsin\\.edu\\.mx)$")) {
            JOptionPane.showMessageDialog(null, "CORREO NO VALIDO. SOLO SE PERMITEN @gmail.com O @upsin.edu.mx");
            return false;
        }

        return true;
    }
    
    public void LoadUsuarios(){
        try{
            DAOUsuario dao = new DAOUsuarioImpl();
            DefaultTableModel model1 = (DefaultTableModel) TblUsuario.getModel();
            model1.setRowCount(0);
            dao.listar().forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getNombre(), p.getCargo(), p.getTelefono(), p.getCorreo(), p.getContrasenia()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR al cargar usuarios: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        TxtBuscar = new javax.swing.JTextField();
        PnlBuscar = new javax.swing.JPanel();
        ImgBuscar = new javax.swing.JLabel();
        ScpUsuario = new javax.swing.JScrollPane();
        TblUsuario = new javax.swing.JTable();
        PnlMenu1 = new javax.swing.JPanel();
        BtnAniadir = new javax.swing.JButton();
        BtnEditar = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        PnlMenu2 = new javax.swing.JPanel();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblCargo = new javax.swing.JLabel();
        CbxCargo = new javax.swing.JComboBox<>();
        LblTelefono = new javax.swing.JLabel();
        TxtTelefono = new javax.swing.JTextField();
        LblCorreo = new javax.swing.JLabel();
        TxtCorreo = new javax.swing.JTextField();
        LblContrasenia = new javax.swing.JLabel();
        TxtContrasenia = new javax.swing.JTextField();

        jLabel1.setText("jLabel1");

        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(848, 470));

        TxtBuscar.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtBuscar.setForeground(new java.awt.Color(204, 204, 204));
        TxtBuscar.setText("Buscar usuario por nombre");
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

        TblUsuario.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblUsuario.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Nombre", "Cargo", "Telefono", "Email", "Contraseña"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScpUsuario.setViewportView(TblUsuario);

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
                .addGap(28, 28, 28)
                .addGroup(PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnAniadir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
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

        LblCargo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCargo.setForeground(new java.awt.Color(251, 225, 52));
        LblCargo.setText("Cargo:");

        CbxCargo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Empleado", "Administrador" }));

        LblTelefono.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTelefono.setForeground(new java.awt.Color(251, 225, 52));
        LblTelefono.setText("Telefono:");

        TxtTelefono.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblCorreo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCorreo.setForeground(new java.awt.Color(251, 225, 52));
        LblCorreo.setText("Correo:");

        TxtCorreo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblContrasenia.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblContrasenia.setForeground(new java.awt.Color(251, 225, 52));
        LblContrasenia.setText("Contraseña:");

        TxtContrasenia.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        javax.swing.GroupLayout PnlMenu2Layout = new javax.swing.GroupLayout(PnlMenu2);
        PnlMenu2.setLayout(PnlMenu2Layout);
        PnlMenu2Layout.setHorizontalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu2Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNombre)
                    .addComponent(LblCargo))
                .addGap(21, 21, 21)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TxtNombre)
                    .addComponent(CbxCargo, 0, 146, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblCorreo)
                    .addComponent(LblTelefono))
                .addGap(18, 18, 18)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(TxtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 146, Short.MAX_VALUE)
                    .addComponent(TxtCorreo))
                .addGap(18, 18, 18)
                .addComponent(LblContrasenia)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PnlMenu2Layout.setVerticalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenu2Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblNombre)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblTelefono)
                    .addComponent(TxtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblContrasenia)
                    .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCargo)
                    .addComponent(LblCorreo)
                    .addComponent(TxtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CbxCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(ScpUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(TxtBuscar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(PnlMenu2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtBuscar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ScpUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(PnlMenu2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(52, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnAniadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAniadirActionPerformed
        if (!validarCampos()) return;
        
        Modelos.Usuario user = new Modelos.Usuario();
        user.setNombre(TxtNombre.getText());
        user.setCargo(CbxCargo.getSelectedItem().toString());
        user.setTelefono(TxtTelefono.getText());
        user.setCorreo(TxtCorreo.getText());
        user.setContrasenia(TxtContrasenia.getText());

        try {
            DAOUsuario dao = new DAOUsuarioImpl();
            dao.aniadir(user);
            JOptionPane.showMessageDialog(null, "USUARIO REGISTRADO");

            TxtNombre.setText("");
            CbxCargo.setSelectedIndex(-1);
            TxtTelefono.setText("");
            TxtCorreo.setText("");
            TxtContrasenia.setText("");
            
            LoadUsuarios();
        }
        catch (SQLException e) {
            if (e.getMessage().contains("correo ya está registrado")) {
                JOptionPane.showMessageDialog(null, "El correo ya existe.");
            } else {
                JOptionPane.showMessageDialog(null, "Error SQL: " + e.getMessage());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error general: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnAniadirActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        int selectedRow = TblUsuario.getSelectedRow();
        
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN USUARIO A ELIMINAR");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "¿ESTAS SEGURO DE QUE QUIERES ELIMINAR AL USUARIO SELECCIONADO?", "CONFIRMAR ELIMINACION", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        DAOUsuario dao = new DAOUsuarioImpl();
        DefaultTableModel model = (DefaultTableModel) TblUsuario.getModel();

        try {
            int totalAdmins = dao.contarAdmins();
            String cargo = TblUsuario.getValueAt(selectedRow, 2).toString();

            if (cargo.equalsIgnoreCase("Administrador") && totalAdmins <= 1) {
                JOptionPane.showMessageDialog(null, "NO SE PUEDE ELIMINAR ESTE USUARIO DEBIDO A QUE ES EL ULTIMO ADMINISTRADOR");
                return;
            }

            int id = (int) TblUsuario.getValueAt(selectedRow, 0);
            
            dao.eliminar(id);

            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(null, "USUARIO ELIMINADO CORRECTAMENTE");
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditarActionPerformed
        int selectedRow = TblUsuario.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN USUARIO PARA EDITAR");
            return;
        }

        int idUsuario = (int) TblUsuario.getValueAt(selectedRow, 0);

        try {
            DAOUsuario dao = new DAOUsuarioImpl();
            Modelos.Usuario usuario= dao.getUsuarioId(idUsuario);

            EditarUsuario editar = new EditarUsuario(usuario, this);
            editar.setVisible(true);
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS DATOS DEL USUARIO"+e);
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

    private void ImgBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseClicked
        String buscar = TxtBuscar.getText().trim();
        
        if(TxtBuscar.getText().equals("Buscar usuario por nombre")){
            JOptionPane.showMessageDialog(null, "ESCRIBE EL NOMBRE DEL USUARIO A BUSCAR");
        } else{
            try {
                DAOUsuario dao = new DAOUsuarioImpl();
                List<Modelos.Usuario> lista = dao.buscar(buscar);

                DefaultTableModel modelo = (DefaultTableModel) TblUsuario.getModel();
                modelo.setRowCount(0);

                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "NO SE ENCONTRO NINGUN USUARIO");
                    TxtBuscar.setText("");
                } else {
                    lista.forEach((p) -> modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getCargo(), p.getTelefono(), p.getCorreo(), p.getContrasenia()}));
                    JOptionPane.showMessageDialog(null, "USUARIOS ENCONTRADOS");
                }
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error general: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_ImgBuscarMouseClicked

    private void TxtBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtBuscarMouseClicked
        if(TxtBuscar.getText().equals("Buscar usuario por nombre")){
            TxtBuscar.setText("");
            TxtBuscar.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_TxtBuscarMouseClicked

    private void TxtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_TxtBuscarFocusLost
        if (TxtBuscar.getText().trim().isEmpty()) {
            TxtBuscar.setText("Buscar usuario por nombre");
            TxtBuscar.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtBuscarFocusLost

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
    private javax.swing.JComboBox<String> CbxCargo;
    private javax.swing.JLabel ImgBuscar;
    private javax.swing.JLabel LblCargo;
    private javax.swing.JLabel LblContrasenia;
    private javax.swing.JLabel LblCorreo;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblTelefono;
    private javax.swing.JPanel PnlBuscar;
    private javax.swing.JPanel PnlMenu1;
    private javax.swing.JPanel PnlMenu2;
    private javax.swing.JScrollPane ScpUsuario;
    private javax.swing.JTable TblUsuario;
    private javax.swing.JTextField TxtBuscar;
    private javax.swing.JTextField TxtContrasenia;
    private javax.swing.JTextField TxtCorreo;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JTextField TxtTelefono;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}