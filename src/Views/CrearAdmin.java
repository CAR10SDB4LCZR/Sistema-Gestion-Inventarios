package Views;

import Interfaces.DAOCrearAdmin;
import inventariotienda2.DAOCrearAdminImpl;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class CrearAdmin extends javax.swing.JFrame {

    public CrearAdmin() {
        initComponents();
        this.setLocationRelativeTo(null);
        setTitle("Crear Administrador");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
    }
    
    private boolean validarCampos() {
        String nombre = TxtUsuario.getText().trim();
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
        PnlCrearAdmin = new javax.swing.JPanel();
        ImgCerrar = new javax.swing.JLabel();
        LblTitulo = new javax.swing.JLabel();
        LblUsuario = new javax.swing.JLabel();
        TxtUsuario = new javax.swing.JTextField();
        SprUsuario = new javax.swing.JSeparator();
        LblTelefono = new javax.swing.JLabel();
        TxtTelefono = new javax.swing.JTextField();
        SprTelefono = new javax.swing.JSeparator();
        LblCorreo = new javax.swing.JLabel();
        TxtCorreo = new javax.swing.JTextField();
        SprCorreo = new javax.swing.JSeparator();
        LblContrasenia = new javax.swing.JLabel();
        TxtContrasenia = new javax.swing.JPasswordField();
        ImgOjo = new javax.swing.JLabel();
        SprContrasenia = new javax.swing.JSeparator();
        BtnCrear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));
        setMinimumSize(new java.awt.Dimension(1020, 640));
        setUndecorated(true);
        setResizable(false);

        PnlBackground.setBackground(new java.awt.Color(70, 73, 90));

        PnlCrearAdmin.setBackground(new java.awt.Color(255, 255, 255));

        ImgCerrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ImgCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cancelar.png"))); // NOI18N
        ImgCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgCerrar.setPreferredSize(new java.awt.Dimension(30, 30));
        ImgCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImgCerrarMouseClicked(evt);
            }
        });

        LblTitulo.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        LblTitulo.setForeground(new java.awt.Color(11, 13, 12));
        LblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblTitulo.setText("CREAR USUARIO ADMINISTRADOR");

        LblUsuario.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblUsuario.setForeground(new java.awt.Color(11, 13, 12));
        LblUsuario.setText("Usuario:");

        TxtUsuario.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtUsuario.setBorder(null);
        TxtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtUsuarioMouseClicked(evt);
            }
        });

        SprUsuario.setForeground(new java.awt.Color(0, 0, 0));

        LblTelefono.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTelefono.setText("Telefono:");

        TxtTelefono.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtTelefono.setForeground(new java.awt.Color(204, 204, 204));
        TxtTelefono.setText("Escribe un numero de telefono");
        TxtTelefono.setBorder(null);
        TxtTelefono.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtTelefonoMouseClicked(evt);
            }
        });

        SprTelefono.setForeground(new java.awt.Color(0, 0, 0));

        LblCorreo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCorreo.setText("Correo:");

        TxtCorreo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtCorreo.setForeground(new java.awt.Color(204, 204, 204));
        TxtCorreo.setText("Escribe un correo electronico");
        TxtCorreo.setBorder(null);
        TxtCorreo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtCorreoMouseClicked(evt);
            }
        });

        SprCorreo.setForeground(new java.awt.Color(0, 0, 0));

        LblContrasenia.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblContrasenia.setForeground(new java.awt.Color(11, 13, 12));
        LblContrasenia.setText("Contraseña:");

        TxtContrasenia.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtContrasenia.setForeground(new java.awt.Color(204, 204, 204));
        TxtContrasenia.setText("************");
        TxtContrasenia.setToolTipText("");
        TxtContrasenia.setBorder(null);
        TxtContrasenia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtContraseniaMouseClicked(evt);
            }
        });

        ImgOjo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Ojo.png"))); // NOI18N
        ImgOjo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgOjo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                ImgOjoMousePressed(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                ImgOjoMouseReleased(evt);
            }
        });

        SprContrasenia.setForeground(new java.awt.Color(0, 0, 0));

        BtnCrear.setBackground(new java.awt.Color(209, 206, 225));
        BtnCrear.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnCrear.setText("Crear");
        BtnCrear.setBorder(null);
        BtnCrear.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCrear.setMaximumSize(new java.awt.Dimension(114, 41));
        BtnCrear.setMinimumSize(new java.awt.Dimension(114, 41));
        BtnCrear.setPreferredSize(new java.awt.Dimension(114, 41));
        BtnCrear.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnCrearMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnCrearMouseExited(evt);
            }
        });
        BtnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCrearActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlCrearAdminLayout = new javax.swing.GroupLayout(PnlCrearAdmin);
        PnlCrearAdmin.setLayout(PnlCrearAdminLayout);
        PnlCrearAdminLayout.setHorizontalGroup(
            PnlCrearAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(LblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 442, Short.MAX_VALUE)
            .addGroup(PnlCrearAdminLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(PnlCrearAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(SprTelefono)
                    .addComponent(LblContrasenia)
                    .addComponent(LblCorreo)
                    .addComponent(LblTelefono)
                    .addComponent(LblUsuario)
                    .addComponent(TxtUsuario)
                    .addComponent(SprUsuario)
                    .addComponent(TxtTelefono)
                    .addComponent(TxtCorreo)
                    .addComponent(SprCorreo)
                    .addComponent(SprContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlCrearAdminLayout.createSequentialGroup()
                        .addComponent(TxtContrasenia)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ImgOjo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlCrearAdminLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(PnlCrearAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlCrearAdminLayout.createSequentialGroup()
                        .addComponent(BtnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(161, 161, 161))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlCrearAdminLayout.createSequentialGroup()
                        .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        PnlCrearAdminLayout.setVerticalGroup(
            PnlCrearAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlCrearAdminLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(LblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(LblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblTelefono)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblCorreo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblContrasenia)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PnlCrearAdminLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ImgOjo, javax.swing.GroupLayout.DEFAULT_SIZE, 25, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(BtnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(288, 288, 288)
                .addComponent(PnlCrearAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(290, Short.MAX_VALUE))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(84, 84, 84)
                .addComponent(PnlCrearAdmin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(72, Short.MAX_VALUE))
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
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void TxtUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtUsuarioMouseClicked
        if(TxtUsuario.getText().equals("Escribe tu nombre de usuario")){
            TxtUsuario.setText("");
            TxtUsuario.setForeground(Color.BLACK);
        }
        if(TxtTelefono.getText().isEmpty()){
            TxtTelefono.setText("Escribe un numero de telefono");
            TxtTelefono.setForeground(Color.LIGHT_GRAY);
        }
        if(TxtCorreo.getText().isEmpty()){
            TxtCorreo.setText("Escribe un correo electronico");
            TxtCorreo.setForeground(Color.LIGHT_GRAY);
        }
        if(String.valueOf(TxtContrasenia.getPassword()).isEmpty()){
            TxtContrasenia.setText("************");
            TxtContrasenia.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtUsuarioMouseClicked

    private void TxtTelefonoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtTelefonoMouseClicked
        if(TxtTelefono.getText().equals("Escribe un numero de telefono")){
            TxtTelefono.setText("");
            TxtTelefono.setForeground(Color.BLACK);
        }
        if(TxtUsuario.getText().isEmpty()){
            TxtUsuario.setText("Escribe tu nombre de usuario");
            TxtUsuario.setForeground(Color.LIGHT_GRAY);
        }
        if(TxtCorreo.getText().isEmpty()){
            TxtCorreo.setText("Escribe un correo electronico");
            TxtCorreo.setForeground(Color.LIGHT_GRAY);
        }
        if(String.valueOf(TxtContrasenia.getPassword()).isEmpty()){
            TxtContrasenia.setText("************");
            TxtContrasenia.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtTelefonoMouseClicked

    private void TxtCorreoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtCorreoMouseClicked
        if(TxtCorreo.getText().equals("Escribe un correo electronico")){
            TxtCorreo.setText("");
            TxtCorreo.setForeground(Color.BLACK);
        }
        if(TxtUsuario.getText().isEmpty()){
            TxtUsuario.setText("Escribe tu nombre de usuario");
            TxtUsuario.setForeground(Color.LIGHT_GRAY);
        }
        if(TxtTelefono.getText().isEmpty()){
            TxtTelefono.setText("Escribe un numero de telefono");
            TxtTelefono.setForeground(Color.LIGHT_GRAY);
        }
        if(String.valueOf(TxtContrasenia.getPassword()).isEmpty()){
            TxtContrasenia.setText("************");
            TxtContrasenia.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtCorreoMouseClicked

    private void TxtContraseniaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtContraseniaMouseClicked
        if(String.valueOf(TxtContrasenia.getPassword()).equals("************")){
            TxtContrasenia.setText("");
            TxtContrasenia.setForeground(Color.black);
        }
        if(TxtUsuario.getText().isEmpty()){
            TxtUsuario.setText("Escribe tu nombre de usuario");
            TxtUsuario.setForeground(Color.LIGHT_GRAY);
        }
        if(TxtTelefono.getText().isEmpty()){
            TxtTelefono.setText("Escribe un numero de telefono");
            TxtTelefono.setForeground(Color.LIGHT_GRAY);
        }
        if(TxtCorreo.getText().isEmpty()){
            TxtCorreo.setText("Escribe un correo electronico");
            TxtCorreo.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtContraseniaMouseClicked

    private void BtnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCrearActionPerformed
        if (!validarCampos()) return;
        
        Modelos.Usuario user = new Modelos.Usuario();
        user.setNombre(TxtUsuario.getText());
        user.setCargo("Administrador");
        user.setTelefono(TxtTelefono.getText());
        user.setCorreo(TxtCorreo.getText());
        user.setContrasenia(TxtContrasenia.getText());
        
        try {
            DAOCrearAdmin dao = new DAOCrearAdminImpl();
            dao.crear(user);
            
            JOptionPane.showMessageDialog(null, "USUARIO CREADO");
            this.dispose();
            
            MenuAdministrador menuAdmin = new MenuAdministrador();
            menuAdmin.getUsuario(TxtUsuario.getText());
            menuAdmin.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error general: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnCrearActionPerformed

    private void BtnCrearMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCrearMouseEntered
        BtnCrear.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnCrearMouseEntered

    private void BtnCrearMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCrearMouseExited
        BtnCrear.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnCrearMouseExited

    private void ImgCerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgCerrarMouseClicked
        int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas salir del sistema?",
            "Confirmacion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_ImgCerrarMouseClicked

    private void ImgOjoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgOjoMousePressed
        TxtContrasenia.setEchoChar((char)0);
    }//GEN-LAST:event_ImgOjoMousePressed

    private void ImgOjoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgOjoMouseReleased
        TxtContrasenia.setEchoChar('•');
    }//GEN-LAST:event_ImgOjoMouseReleased

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCrear;
    private javax.swing.JLabel ImgCerrar;
    private javax.swing.JLabel ImgOjo;
    private javax.swing.JLabel LblContrasenia;
    private javax.swing.JLabel LblCorreo;
    private javax.swing.JLabel LblTelefono;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JLabel LblUsuario;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlCrearAdmin;
    private javax.swing.JSeparator SprContrasenia;
    private javax.swing.JSeparator SprCorreo;
    private javax.swing.JSeparator SprTelefono;
    private javax.swing.JSeparator SprUsuario;
    private javax.swing.JPasswordField TxtContrasenia;
    private javax.swing.JTextField TxtCorreo;
    private javax.swing.JTextField TxtTelefono;
    private javax.swing.JTextField TxtUsuario;
    // End of variables declaration//GEN-END:variables
}