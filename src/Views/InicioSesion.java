package Views;

import Interfaces.DAOUsuario;
import inventariotienda2.DAOUsuarioImpl;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class InicioSesion extends javax.swing.JFrame {

    public InicioSesion() {
        initComponents();
        this.setLocationRelativeTo(null);
        setTitle("Inicio de Sesión");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PnlBackground = new javax.swing.JPanel();
        PnlInicioSesion = new javax.swing.JPanel();
        ImgCerrar = new javax.swing.JLabel();
        LblInicioSesion = new javax.swing.JLabel();
        LblUsuario = new javax.swing.JLabel();
        TxtUsuario = new javax.swing.JTextField();
        SprUsuario = new javax.swing.JSeparator();
        LblContrasenia = new javax.swing.JLabel();
        TxtContrasenia = new javax.swing.JPasswordField();
        ImgOjo = new javax.swing.JLabel();
        SprContrasenia = new javax.swing.JSeparator();
        LblRecuperarContrasenia = new javax.swing.JLabel();
        BtnEntrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 204, 204));
        setMinimumSize(new java.awt.Dimension(1020, 640));
        setUndecorated(true);
        setResizable(false);

        PnlBackground.setBackground(new java.awt.Color(70, 73, 90));

        PnlInicioSesion.setBackground(new java.awt.Color(255, 255, 255));

        ImgCerrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ImgCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cancelar.png"))); // NOI18N
        ImgCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgCerrar.setPreferredSize(new java.awt.Dimension(30, 30));
        ImgCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImgCerrarMouseClicked(evt);
            }
        });

        LblInicioSesion.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        LblInicioSesion.setForeground(new java.awt.Color(11, 13, 12));
        LblInicioSesion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblInicioSesion.setText("INICIAR SESIÓN");

        LblUsuario.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblUsuario.setForeground(new java.awt.Color(11, 13, 12));
        LblUsuario.setText("Usuario:");

        TxtUsuario.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtUsuario.setBorder(null);
        TxtUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        TxtUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TxtUsuarioMouseClicked(evt);
            }
        });

        SprUsuario.setForeground(new java.awt.Color(11, 13, 12));

        LblContrasenia.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblContrasenia.setForeground(new java.awt.Color(11, 13, 12));
        LblContrasenia.setText("Contraseña:");

        TxtContrasenia.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtContrasenia.setForeground(new java.awt.Color(204, 204, 204));
        TxtContrasenia.setText("************");
        TxtContrasenia.setBorder(null);
        TxtContrasenia.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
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

        SprContrasenia.setForeground(new java.awt.Color(11, 13, 12));

        LblRecuperarContrasenia.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        LblRecuperarContrasenia.setForeground(new java.awt.Color(204, 204, 204));
        LblRecuperarContrasenia.setText("¿Has olvidado tu contraseña?");
        LblRecuperarContrasenia.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        LblRecuperarContrasenia.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblRecuperarContraseniaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LblRecuperarContraseniaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LblRecuperarContraseniaMouseExited(evt);
            }
        });

        BtnEntrar.setBackground(new java.awt.Color(209, 206, 225));
        BtnEntrar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnEntrar.setForeground(new java.awt.Color(11, 13, 12));
        BtnEntrar.setText("Entrar");
        BtnEntrar.setBorder(null);
        BtnEntrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEntrar.setMaximumSize(new java.awt.Dimension(114, 41));
        BtnEntrar.setMinimumSize(new java.awt.Dimension(114, 41));
        BtnEntrar.setPreferredSize(new java.awt.Dimension(114, 41));
        BtnEntrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnEntrarMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnEntrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnEntrarMouseExited(evt);
            }
        });

        javax.swing.GroupLayout PnlInicioSesionLayout = new javax.swing.GroupLayout(PnlInicioSesion);
        PnlInicioSesion.setLayout(PnlInicioSesionLayout);
        PnlInicioSesionLayout.setHorizontalGroup(
            PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(LblInicioSesion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PnlInicioSesionLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlInicioSesionLayout.createSequentialGroup()
                        .addComponent(LblRecuperarContrasenia)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlInicioSesionLayout.createSequentialGroup()
                        .addGroup(PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(SprContrasenia)
                            .addComponent(SprUsuario)
                            .addComponent(TxtUsuario, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PnlInicioSesionLayout.createSequentialGroup()
                                .addComponent(TxtContrasenia)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ImgOjo, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PnlInicioSesionLayout.createSequentialGroup()
                                .addGroup(PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(LblContrasenia, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(LblUsuario, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(48, 48, 48))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlInicioSesionLayout.createSequentialGroup()
                .addContainerGap(165, Short.MAX_VALUE)
                .addGroup(PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlInicioSesionLayout.createSequentialGroup()
                        .addComponent(BtnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(163, 163, 163))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlInicioSesionLayout.createSequentialGroup()
                        .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        PnlInicioSesionLayout.setVerticalGroup(
            PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlInicioSesionLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(LblInicioSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addComponent(LblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LblContrasenia)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PnlInicioSesionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PnlInicioSesionLayout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(ImgOjo, javax.swing.GroupLayout.DEFAULT_SIZE, 25, Short.MAX_VALUE))
                    .addComponent(TxtContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprContrasenia, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblRecuperarContrasenia)
                .addGap(36, 36, 36)
                .addComponent(BtnEntrar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(288, 288, 288)
                .addComponent(PnlInicioSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(290, Short.MAX_VALUE))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(84, 84, 84)
                .addComponent(PnlInicioSesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(59, Short.MAX_VALUE))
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
        if(TxtUsuario.getText().equals("Ingresa el usuario")){
            TxtUsuario.setText("");
            TxtUsuario.setForeground(Color.BLACK);
        }
        if(String.valueOf(TxtContrasenia.getPassword()).isEmpty()){
            TxtContrasenia.setText("************");
            TxtContrasenia.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtUsuarioMouseClicked

    private void TxtContraseniaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtContraseniaMouseClicked
        if(String.valueOf(TxtContrasenia.getPassword()).equals("************")){
            TxtContrasenia.setText("");
            TxtContrasenia.setForeground(Color.black);
        }
        if(TxtUsuario.getText().isEmpty()){
            TxtUsuario.setText("Ingresa el usuario");
            TxtUsuario.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtContraseniaMouseClicked

    private void BtnEntrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEntrarMouseEntered
        BtnEntrar.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnEntrarMouseEntered

    private void BtnEntrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEntrarMouseExited
        BtnEntrar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnEntrarMouseExited

    private void BtnEntrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEntrarMouseClicked
        String usuarioIngresado = TxtUsuario.getText();
        String contrasenaIngresada = String.valueOf(TxtContrasenia.getPassword());

        try {
            DAOUsuario dao = new DAOUsuarioImpl();
            Modelos.Usuario usuario = dao.validarUsuario(usuarioIngresado, contrasenaIngresada);

            if (usuario != null) {
                Modelos.Sesion.usuarioActual = usuario;
                this.dispose();
                
                if ("Administrador".equalsIgnoreCase(usuario.getCargo())) {
                    MenuAdministrador menuAdmin = new MenuAdministrador();
                    menuAdmin.getUsuario(usuario.getNombre());
                    menuAdmin.setVisible(true);
                } else {
                    MenuEmpleado menuEmp = new MenuEmpleado();
                    menuEmp.getUsuario(usuario.getNombre());
                    menuEmp.setVisible(true);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Datos incorrectos o cuenta inactiva.");
                
                TxtUsuario.setText("");
                TxtUsuario.requestFocus();
                TxtContrasenia.setText("************");
                TxtContrasenia.setForeground(Color.LIGHT_GRAY);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al validar usuario: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnEntrarMouseClicked

    private void LblRecuperarContraseniaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblRecuperarContraseniaMouseEntered
        LblRecuperarContrasenia.setForeground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_LblRecuperarContraseniaMouseEntered

    private void LblRecuperarContraseniaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblRecuperarContraseniaMouseExited
        LblRecuperarContrasenia.setForeground(new java.awt.Color(204,204,204));
    }//GEN-LAST:event_LblRecuperarContraseniaMouseExited

    private void ImgOjoMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgOjoMousePressed
        TxtContrasenia.setEchoChar((char)0);
    }//GEN-LAST:event_ImgOjoMousePressed

    private void ImgOjoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgOjoMouseReleased
        TxtContrasenia.setEchoChar('•');
    }//GEN-LAST:event_ImgOjoMouseReleased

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

    private void LblRecuperarContraseniaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblRecuperarContraseniaMouseClicked
        EnviarCodigo enviarCodigo = new EnviarCodigo();
        enviarCodigo.setVisible(true);
    }//GEN-LAST:event_LblRecuperarContraseniaMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnEntrar;
    private javax.swing.JLabel ImgCerrar;
    private javax.swing.JLabel ImgOjo;
    private javax.swing.JLabel LblContrasenia;
    private javax.swing.JLabel LblInicioSesion;
    private javax.swing.JLabel LblRecuperarContrasenia;
    private javax.swing.JLabel LblUsuario;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlInicioSesion;
    private javax.swing.JSeparator SprContrasenia;
    private javax.swing.JSeparator SprUsuario;
    private javax.swing.JPasswordField TxtContrasenia;
    private javax.swing.JTextField TxtUsuario;
    // End of variables declaration//GEN-END:variables
}