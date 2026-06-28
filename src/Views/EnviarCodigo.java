package Views;

import Interfaces.DAOUsuario;
import Modelos.CorreoUtil;
import Modelos.Usuario;
import Modelos.UsuarioComboItem;
import inventariotienda2.DAOUsuarioImpl;
import javax.swing.JOptionPane;
import java.util.List;
import java.util.Random;
import javax.swing.ImageIcon;

public class EnviarCodigo extends javax.swing.JFrame {

    public EnviarCodigo() {
        initComponents();
        this.setLocationRelativeTo(null);
        cargarUsuarios();
        setTitle("Enviar Código de Verificación");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
    }
    
    Random rand = new Random();
    int codigo = rand.nextInt(900000)+ 100000;
    
    private void cargarUsuarios() {
        try {
            DAOUsuario daoUsuario = new DAOUsuarioImpl();
            List<Usuario> usuarios = daoUsuario.listar();
            CbxUsuario.removeAllItems();

            for (Usuario p : usuarios) {
                UsuarioComboItem item = new UsuarioComboItem(p.getId(), p.getNombre());
                CbxUsuario.addItem(item);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar Usuarios: " + ex.getMessage());
        }
    }
    
    private boolean validarCampos() {
        String valCodigo = TxtCodigo.getText().trim();
        
        if (valCodigo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "ESCRIBE EL CODIGO");
            return false;
        }

        if (!valCodigo.matches("\\d{6}")) {
            JOptionPane.showMessageDialog(null, "EL CODIGO DEBE LLEVAR 6 NUMEROS");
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
        ImgCerrar = new javax.swing.JLabel();
        LblMensaje = new javax.swing.JLabel();
        LblUsuario = new javax.swing.JLabel();
        CbxUsuario = new javax.swing.JComboBox<>();
        BtnEnviar = new javax.swing.JButton();
        LblCodigo = new javax.swing.JLabel();
        TxtCodigo = new javax.swing.JTextField();
        BtnVerificar = new javax.swing.JButton();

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
        LblTitulo.setText("Recuperar Contraseña");

        ImgCerrar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        ImgCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cancelar.png"))); // NOI18N
        ImgCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ImgCerrar.setPreferredSize(new java.awt.Dimension(30, 30));
        ImgCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                ImgCerrarMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout PnlTituloLayout = new javax.swing.GroupLayout(PnlTitulo);
        PnlTitulo.setLayout(PnlTituloLayout);
        PnlTituloLayout.setHorizontalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(LblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlTituloLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PnlTituloLayout.setVerticalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ImgCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        LblMensaje.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMensaje.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblMensaje.setText("Se enviará un código de 6 números a tu correo");

        LblUsuario.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblUsuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblUsuario.setText("¿Cuál es tu usuario?");

        CbxUsuario.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        BtnEnviar.setBackground(new java.awt.Color(209, 206, 225));
        BtnEnviar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnEnviar.setText("Enviar");
        BtnEnviar.setBorder(null);
        BtnEnviar.setMaximumSize(new java.awt.Dimension(84, 33));
        BtnEnviar.setMinimumSize(new java.awt.Dimension(84, 33));
        BtnEnviar.setPreferredSize(new java.awt.Dimension(84, 33));
        BtnEnviar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnEnviarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnEnviarMouseExited(evt);
            }
        });
        BtnEnviar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEnviarActionPerformed(evt);
            }
        });

        LblCodigo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCodigo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblCodigo.setText("Escribe tu código:");

        TxtCodigo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        BtnVerificar.setBackground(new java.awt.Color(209, 206, 225));
        BtnVerificar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnVerificar.setText("Verificar");
        BtnVerificar.setBorder(null);
        BtnVerificar.setMaximumSize(new java.awt.Dimension(84, 33));
        BtnVerificar.setMinimumSize(new java.awt.Dimension(84, 33));
        BtnVerificar.setPreferredSize(new java.awt.Dimension(84, 33));
        BtnVerificar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnVerificarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnVerificarMouseExited(evt);
            }
        });
        BtnVerificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVerificarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(CbxUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(207, 207, 207))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(TxtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(193, 193, 193))))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblMensaje, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LblCodigo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LblUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(BtnVerificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(219, 219, 219))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(BtnEnviar, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(223, 223, 223))))))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addComponent(PnlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(LblMensaje)
                .addGap(18, 18, 18)
                .addComponent(LblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(CbxUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnEnviar, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LblCodigo)
                .addGap(12, 12, 12)
                .addComponent(TxtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnVerificar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(65, Short.MAX_VALUE))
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

    private void ImgCerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgCerrarMouseClicked
        this.dispose();
    }//GEN-LAST:event_ImgCerrarMouseClicked

    private void BtnEnviarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEnviarActionPerformed
        try {
            UsuarioComboItem seleccionado = (UsuarioComboItem) CbxUsuario.getSelectedItem();
            DAOUsuario dao = new DAOUsuarioImpl();
            Usuario usuario = dao.getUsuarioId(seleccionado.getId());

            String correoDestino = usuario.getCorreo();
            String asunto = "Código de recuperación";
            String mensaje = "Tu código de verificación es: " + codigo;

            CorreoUtil.enviarCorreo(correoDestino, asunto, mensaje);

            JOptionPane.showMessageDialog(null, "SE ENVIO EL CODIGO DE VERIFICACION A TU CORREO");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL ENVIAR EL CORREO: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_BtnEnviarActionPerformed

    private void BtnVerificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerificarActionPerformed
        if (!validarCampos()) return;

        int verificarCodigo = Integer.parseInt(TxtCodigo.getText().trim());

        if (verificarCodigo != codigo) {
            JOptionPane.showMessageDialog(null, "CODIGO INCORRECTO");
        } else {
            UsuarioComboItem seleccionado = (UsuarioComboItem) CbxUsuario.getSelectedItem();
            DAOUsuario dao = new DAOUsuarioImpl();
            try {
                Usuario usuario = dao.getUsuarioId(seleccionado.getId());

                MostrarContrasenia mostrar = new MostrarContrasenia(usuario.getContrasenia());
                mostrar.setVisible(true);
                this.dispose();
            }
            catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al obtener la contraseña: " + e.getMessage());
            }
        }
    }//GEN-LAST:event_BtnVerificarActionPerformed

    private void BtnEnviarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEnviarMouseEntered
        BtnEnviar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnEnviarMouseEntered

    private void BtnVerificarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnVerificarMouseEntered
        BtnVerificar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnVerificarMouseEntered

    private void BtnEnviarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEnviarMouseExited
        BtnEnviar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnEnviarMouseExited

    private void BtnVerificarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnVerificarMouseExited
        BtnVerificar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnVerificarMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnEnviar;
    private javax.swing.JButton BtnVerificar;
    private javax.swing.JComboBox<UsuarioComboItem> CbxUsuario;
    private javax.swing.JLabel ImgCerrar;
    private javax.swing.JLabel LblCodigo;
    private javax.swing.JLabel LblMensaje;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JLabel LblUsuario;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlTitulo;
    private javax.swing.JTextField TxtCodigo;
    // End of variables declaration//GEN-END:variables
}