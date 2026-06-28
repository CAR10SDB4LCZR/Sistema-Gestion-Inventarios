package Views;

import Interfaces.DAOUsuario;
import inventariotienda2.DAOUsuarioImpl;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class EditarUsuario extends javax.swing.JFrame {

    private int idUsuario;
    private Usuario ventanaPrincipal;
    public EditarUsuario(Modelos.Usuario usuario, Usuario ventanaPrincipal) {
        initComponents();
        this.setLocationRelativeTo(null);
        MostrarImagen();
        setTitle("Editar Usuario");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
        
        this.ventanaPrincipal = ventanaPrincipal;
        this.idUsuario = usuario.getId();
        
        TxtNombre.setText(usuario.getNombre());
        TxtCorreo.setText(usuario.getCorreo());
        TxtTelefono.setText(usuario.getTelefono());
        TxtContrasenia.setText(usuario.getContrasenia());
        CbxCargo.setSelectedItem(usuario.getCargo());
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
        LblTelefono = new javax.swing.JLabel();
        TxtTelefono = new javax.swing.JTextField();
        LblCorreo = new javax.swing.JLabel();
        TxtCorreo = new javax.swing.JTextField();
        LblContrasenia = new javax.swing.JLabel();
        TxtContrasenia = new javax.swing.JTextField();
        BtnGuardar = new javax.swing.JButton();
        LblCargo = new javax.swing.JLabel();
        CbxCargo = new javax.swing.JComboBox<>();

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
        LblTitulo.setText("Editar Usuario");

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
            .addComponent(LblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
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

        LblTelefono.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTelefono.setText("Telefono:");

        TxtTelefono.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblCorreo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCorreo.setText("Correo:");

        TxtCorreo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblContrasenia.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblContrasenia.setText("Contraseña:");

        TxtContrasenia.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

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

        LblCargo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCargo.setText("Cargo:");

        CbxCargo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Empleado" }));
        CbxCargo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblMensaje)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(LblNombre)
                                    .addGap(16, 16, 16))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                    .addComponent(LblTelefono)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(LblCargo)
                                .addGap(27, 27, 27)))
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TxtNombre)
                            .addComponent(TxtTelefono)
                            .addComponent(CbxCargo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblContrasenia)
                            .addComponent(LblCorreo))
                        .addGap(25, 25, 25)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(TxtCorreo)
                            .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(27, 27, 27))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addComponent(PnlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                .addComponent(LblMensaje)
                .addGap(18, 18, 18)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(LblCorreo)
                                .addGap(9, 9, 9))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(TxtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblContrasenia)
                            .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNombre)
                            .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblTelefono)
                            .addComponent(TxtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblCargo)
                    .addComponent(CbxCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41)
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
        String correo = TxtCorreo.getText().trim();
        String telefono = TxtTelefono.getText().trim();
        String contrasenia = TxtContrasenia.getText().trim();
        String cargo = CbxCargo.getSelectedItem().toString();

        if (!validarCampos()) return;

        try {
            Modelos.Usuario usuario = new Modelos.Usuario();
            usuario.setId(idUsuario);
            usuario.setNombre(nombre);
            usuario.setCorreo(correo);
            usuario.setTelefono(telefono);
            usuario.setContrasenia(contrasenia);
            usuario.setCargo(cargo);

            DAOUsuario dao = new DAOUsuarioImpl();
            dao.editar(usuario);

            JOptionPane.showMessageDialog(null, "USUARIO EDITADO CORRECTAMENTE");
            ventanaPrincipal.LoadUsuarios();
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL EDITAR EL USUARIO");
        }
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void PnlRegresoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PnlRegresoMouseClicked
        JOptionPane.showMessageDialog(null, "NO SE EDITO LA INFORMACION");
        this.dispose();
    }//GEN-LAST:event_PnlRegresoMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnGuardar;
    private javax.swing.JComboBox<String> CbxCargo;
    private javax.swing.JLabel ImgRegreso;
    private javax.swing.JLabel LblCargo;
    private javax.swing.JLabel LblContrasenia;
    private javax.swing.JLabel LblCorreo;
    private javax.swing.JLabel LblMensaje;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblTelefono;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlRegreso;
    private javax.swing.JPanel PnlTitulo;
    private javax.swing.JTextField TxtContrasenia;
    private javax.swing.JTextField TxtCorreo;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JTextField TxtTelefono;
    // End of variables declaration//GEN-END:variables
}