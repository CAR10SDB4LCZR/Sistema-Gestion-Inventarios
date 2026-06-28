package Views;

import Interfaces.DAOMovimiento;
import inventariotienda2.DAOMovimientoImpl;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class RegistrarIngreso extends javax.swing.JFrame {

    public RegistrarIngreso() {
        initComponents();
        this.setLocationRelativeTo(null);
        MostrarImagen();
        setTitle("Registrar Ingreso");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());
    }

    private void MostrarImagen(){
        try{
            Icon cancelar = new ImageIcon(getClass().getResource("/Imagenes/FlechaRegresar.png"));
            ImgRegreso.setIcon(cancelar);
        }
        catch(Exception error){
            JOptionPane.showMessageDialog(null, "Error "+error);
        }
    }
    
    private boolean validarCampos() {
        String Descripcion = TxtDescripcion.getText().trim();
        String Monto = TxtMonto.getText().trim();

        if (Descripcion.isEmpty() || Monto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "SE DEBEN LLENAR TODOS LOS CAMPOS");
            return false;
        }

        if (!Monto.matches("\\d+(\\.\\d+)?")) {
            JOptionPane.showMessageDialog(null, "EL MONTO NO PUEDE LLEVAR LETRAS NI CARACTERES ESPECIALES");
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
        LblMonto = new javax.swing.JLabel();
        TxtMonto = new javax.swing.JTextField();
        LblDescripcion = new javax.swing.JLabel();
        TxtDescripcion = new javax.swing.JTextField();
        BtnRegistrar = new javax.swing.JButton();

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
        LblTitulo.setText("Registrar Ingreso");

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

        LblMonto.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMonto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblMonto.setText("¿Cuánto recibiste?");

        TxtMonto.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblDescripcion.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblDescripcion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblDescripcion.setText("¿Qué recibiste?");

        TxtDescripcion.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        BtnRegistrar.setBackground(new java.awt.Color(209, 206, 225));
        BtnRegistrar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnRegistrar.setText("Registrar");
        BtnRegistrar.setBorder(null);
        BtnRegistrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnRegistrar.setMaximumSize(new java.awt.Dimension(77, 23));
        BtnRegistrar.setMinimumSize(new java.awt.Dimension(77, 23));
        BtnRegistrar.setPreferredSize(new java.awt.Dimension(77, 23));
        BtnRegistrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnRegistrarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnRegistrarMouseExited(evt);
            }
        });
        BtnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRegistrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 544, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(BtnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(220, 220, 220))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(LblMonto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(TxtMonto)
                            .addComponent(LblDescripcion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(142, 142, 142))))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addComponent(PnlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(LblDescripcion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(LblMonto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(TxtMonto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68)
                .addComponent(BtnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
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
        JOptionPane.showMessageDialog(null, "NO SE REGISTRO EL MOVIMIENTO");
        this.dispose();
    }//GEN-LAST:event_ImgRegresoMouseClicked

    private void BtnRegistrarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarMouseEntered
        BtnRegistrar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnRegistrarMouseEntered

    private void BtnRegistrarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarMouseExited
        BtnRegistrar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnRegistrarMouseExited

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

    private void BtnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarActionPerformed
        String Descripcion = TxtDescripcion.getText().trim();
        Float Monto = Float.valueOf(TxtMonto.getText().trim());
        
        if (!validarCampos()) return;

        try {
            Modelos.Movimiento movimiento = new Modelos.Movimiento();
            movimiento.setTipo("Ingreso");
            movimiento.setDescripcion(Descripcion);
            movimiento.setMonto(Monto);

            DAOMovimiento dao = new DAOMovimientoImpl();
            dao.registrar(movimiento);

            JOptionPane.showMessageDialog(null, "MOVIMIENTO REGISTRADO CORRECTAMENTE");
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL REGISTRAR EL MOVIMIENTO");
        }
    }//GEN-LAST:event_BtnRegistrarActionPerformed

    private void PnlRegresoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PnlRegresoMouseClicked
        this.dispose();
    }//GEN-LAST:event_PnlRegresoMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnRegistrar;
    private javax.swing.JLabel ImgRegreso;
    private javax.swing.JLabel LblDescripcion;
    private javax.swing.JLabel LblMonto;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlRegreso;
    private javax.swing.JPanel PnlTitulo;
    private javax.swing.JTextField TxtDescripcion;
    private javax.swing.JTextField TxtMonto;
    // End of variables declaration//GEN-END:variables
}