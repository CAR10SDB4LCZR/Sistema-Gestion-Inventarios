package Views;

import Modelos.Reloj;
import java.awt.BorderLayout;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.Timer;

public class MenuAdministrador extends javax.swing.JFrame {

    public MenuAdministrador() {
        initComponents();
        initContent();
        setTitle("Menú de Administrador");
        setIconImage(new ImageIcon(getClass().getResource("/Imagenes/Logo.png")).getImage());

        hilo = new Reloj();
        hilo.start();
        
        ActualizarHora();
        setFecha();
    }
    
    private String Usuario;
    public void getUsuario(String Usuario){
        this.Usuario = Usuario;
        LblUsuario.setText(Usuario);
        try{
            Icon usuario = new ImageIcon(getClass().getResource("/Imagenes/Usuario.png"));
            ImgUsuario.setIcon(usuario);
        }
        catch(Exception error){
            JOptionPane.showMessageDialog(null, "Error "+error);
        }
    }
    
    private void initContent(){
        LblTitulo.setText("VENTA");

        Venta principal = new Venta();
        principal.setSize(848, 470);
        principal.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(principal, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }
    
    private void setFecha(){
        LocalDate now = LocalDate.now();
        Locale spanishLocale = new Locale("es", "ES");
        
        LblFecha.setText(now.format(DateTimeFormatter.ofPattern("EEEE dd 'de' MMMM 'de' yyyy", spanishLocale)));
        LblHora.setText(hilo.getHoraActual());
    }
    
    private Reloj hilo;
    private void ActualizarHora() {
        Timer timer = new Timer(1000, e -> {
            LblHora.setText(hilo.getHoraActual());
        });
        timer.start();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PnlBackground = new javax.swing.JPanel();
        PnlMenu = new javax.swing.JPanel();
        ImgUsuario = new javax.swing.JLabel();
        LblUsuario = new javax.swing.JLabel();
        SprUsuario = new javax.swing.JSeparator();
        BtnVenta = new javax.swing.JButton();
        BtnProducto = new javax.swing.JButton();
        BtnProveedor = new javax.swing.JButton();
        BtnCompra = new javax.swing.JButton();
        BtnUsuarios = new javax.swing.JButton();
        BtnFinanzas = new javax.swing.JButton();
        BtnCerrarSesion = new javax.swing.JButton();
        BtnSalir = new javax.swing.JButton();
        PnlTitulo = new javax.swing.JPanel();
        LblTitulo = new javax.swing.JLabel();
        LblFecha = new javax.swing.JLabel();
        LblHora = new javax.swing.JLabel();
        PnlFondo = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));
        PnlBackground.setMinimumSize(new java.awt.Dimension(1020, 640));

        PnlMenu.setBackground(new java.awt.Color(209, 206, 225));

        ImgUsuario.setMaximumSize(new java.awt.Dimension(80, 80));
        ImgUsuario.setMinimumSize(new java.awt.Dimension(80, 80));
        ImgUsuario.setPreferredSize(new java.awt.Dimension(80, 80));

        LblUsuario.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblUsuario.setForeground(new java.awt.Color(11, 13, 12));
        LblUsuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblUsuario.setText("Usuario");

        SprUsuario.setForeground(new java.awt.Color(11, 13, 12));

        BtnVenta.setBackground(new java.awt.Color(209, 206, 225));
        BtnVenta.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnVenta.setForeground(new java.awt.Color(11, 13, 12));
        BtnVenta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoVenta.png"))); // NOI18N
        BtnVenta.setText("Venta");
        BtnVenta.setBorder(null);
        BtnVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnVentaMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnVentaMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnVentaMouseExited(evt);
            }
        });
        BtnVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnVentaActionPerformed(evt);
            }
        });

        BtnProducto.setBackground(new java.awt.Color(209, 206, 225));
        BtnProducto.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnProducto.setForeground(new java.awt.Color(11, 13, 12));
        BtnProducto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoProductos.png"))); // NOI18N
        BtnProducto.setText("Productos");
        BtnProducto.setBorder(null);
        BtnProducto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnProducto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnProductoMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnProductoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnProductoMouseExited(evt);
            }
        });

        BtnProveedor.setBackground(new java.awt.Color(209, 206, 225));
        BtnProveedor.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnProveedor.setForeground(new java.awt.Color(11, 13, 12));
        BtnProveedor.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoProveedor.png"))); // NOI18N
        BtnProveedor.setText("Proveedores");
        BtnProveedor.setBorder(null);
        BtnProveedor.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnProveedor.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnProveedorMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnProveedorMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnProveedorMouseExited(evt);
            }
        });

        BtnCompra.setBackground(new java.awt.Color(209, 206, 225));
        BtnCompra.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnCompra.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoCompras.png"))); // NOI18N
        BtnCompra.setText("Compra");
        BtnCompra.setBorder(null);
        BtnCompra.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCompra.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnCompraMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnCompraMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnCompraMouseExited(evt);
            }
        });

        BtnUsuarios.setBackground(new java.awt.Color(209, 206, 225));
        BtnUsuarios.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnUsuarios.setForeground(new java.awt.Color(11, 13, 12));
        BtnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoUsuario.png"))); // NOI18N
        BtnUsuarios.setText("Usuarios");
        BtnUsuarios.setBorder(null);
        BtnUsuarios.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnUsuariosMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnUsuariosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnUsuariosMouseExited(evt);
            }
        });

        BtnFinanzas.setBackground(new java.awt.Color(209, 206, 225));
        BtnFinanzas.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnFinanzas.setForeground(new java.awt.Color(11, 13, 12));
        BtnFinanzas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoFinanzas.png"))); // NOI18N
        BtnFinanzas.setText("Finanzas");
        BtnFinanzas.setBorder(null);
        BtnFinanzas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnFinanzas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnFinanzasMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnFinanzasMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnFinanzasMouseExited(evt);
            }
        });
        BtnFinanzas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnFinanzasActionPerformed(evt);
            }
        });

        BtnCerrarSesion.setBackground(new java.awt.Color(209, 206, 225));
        BtnCerrarSesion.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnCerrarSesion.setForeground(new java.awt.Color(11, 13, 12));
        BtnCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoCerrarSesion.png"))); // NOI18N
        BtnCerrarSesion.setText("Cerrar Sesión");
        BtnCerrarSesion.setBorder(null);
        BtnCerrarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnCerrarSesionMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnCerrarSesionMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnCerrarSesionMouseExited(evt);
            }
        });
        BtnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCerrarSesionActionPerformed(evt);
            }
        });

        BtnSalir.setBackground(new java.awt.Color(209, 206, 225));
        BtnSalir.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnSalir.setForeground(new java.awt.Color(11, 13, 12));
        BtnSalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/IconoSalir.png"))); // NOI18N
        BtnSalir.setText("Salir");
        BtnSalir.setBorder(null);
        BtnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                BtnSalirMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnSalirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnSalirMouseExited(evt);
            }
        });

        javax.swing.GroupLayout PnlMenuLayout = new javax.swing.GroupLayout(PnlMenu);
        PnlMenu.setLayout(PnlMenuLayout);
        PnlMenuLayout.setHorizontalGroup(
            PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(BtnVenta, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BtnProducto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BtnProveedor, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BtnCerrarSesion, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
            .addComponent(BtnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BtnUsuarios, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(BtnCompra, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(LblUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PnlMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlMenuLayout.createSequentialGroup()
                        .addComponent(SprUsuario)
                        .addContainerGap())
                    .addGroup(PnlMenuLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(ImgUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(39, 39, 39))))
            .addComponent(BtnFinanzas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PnlMenuLayout.setVerticalGroup(
            PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenuLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(ImgUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(LblUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(SprUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnUsuarios, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnFinanzas, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(83, 83, 83)
                .addComponent(BtnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );

        PnlTitulo.setBackground(new java.awt.Color(70, 73, 90));
        PnlTitulo.setMinimumSize(new java.awt.Dimension(848, 152));

        LblTitulo.setFont(new java.awt.Font("Tw Cen MT", 1, 48)); // NOI18N
        LblTitulo.setForeground(new java.awt.Color(251, 225, 52));
        LblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblTitulo.setText("Titulo Ventana");

        LblFecha.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        LblFecha.setForeground(new java.awt.Color(251, 225, 52));
        LblFecha.setText("Fecha");

        LblHora.setFont(new java.awt.Font("Tw Cen MT", 1, 18)); // NOI18N
        LblHora.setForeground(new java.awt.Color(251, 225, 52));
        LblHora.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        LblHora.setText("Hora");

        javax.swing.GroupLayout PnlTituloLayout = new javax.swing.GroupLayout(PnlTitulo);
        PnlTitulo.setLayout(PnlTituloLayout);
        PnlTituloLayout.setHorizontalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(LblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 848, Short.MAX_VALUE)
            .addGroup(PnlTituloLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblHora, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        PnlTituloLayout.setVerticalGroup(
            PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlTituloLayout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(LblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PnlTituloLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblFecha)
                    .addComponent(LblHora))
                .addContainerGap())
        );

        javax.swing.GroupLayout PnlFondoLayout = new javax.swing.GroupLayout(PnlFondo);
        PnlFondo.setLayout(PnlFondoLayout);
        PnlFondoLayout.setHorizontalGroup(
            PnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 848, Short.MAX_VALUE)
        );
        PnlFondoLayout.setVerticalGroup(
            PnlFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addComponent(PnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PnlTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PnlTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PnlFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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

    private void BtnVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVentaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnVentaActionPerformed

    private void BtnVentaMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnVentaMouseEntered
        BtnVenta.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnVentaMouseEntered

    private void BtnVentaMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnVentaMouseExited
        BtnVenta.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnVentaMouseExited

    private void BtnProductoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProductoMouseEntered
        BtnProducto.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnProductoMouseEntered

    private void BtnProductoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProductoMouseExited
        BtnProducto.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnProductoMouseExited

    private void BtnProveedorMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProveedorMouseEntered
        BtnProveedor.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnProveedorMouseEntered

    private void BtnProveedorMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProveedorMouseExited
        BtnProveedor.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnProveedorMouseExited

    private void BtnUsuariosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnUsuariosMouseEntered
        BtnUsuarios.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnUsuariosMouseEntered

    private void BtnUsuariosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnUsuariosMouseExited
        BtnUsuarios.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnUsuariosMouseExited

    private void BtnFinanzasMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnFinanzasMouseEntered
        BtnFinanzas.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnFinanzasMouseEntered

    private void BtnFinanzasMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnFinanzasMouseExited
        BtnFinanzas.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnFinanzasMouseExited

    private void BtnCerrarSesionMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCerrarSesionMouseEntered
        BtnCerrarSesion.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnCerrarSesionMouseEntered

    private void BtnCerrarSesionMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCerrarSesionMouseExited
        BtnCerrarSesion.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnCerrarSesionMouseExited

    private void BtnSalirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnSalirMouseEntered
        BtnSalir.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnSalirMouseEntered

    private void BtnSalirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnSalirMouseExited
        BtnSalir.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnSalirMouseExited

    private void BtnCerrarSesionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCerrarSesionMouseClicked
        int opcion = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas cerrar sesion?",
            "Confirmacion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            InicioSesion inicioSesion = new InicioSesion();
            this.dispose();
            inicioSesion.setVisible(true);
        }
    }//GEN-LAST:event_BtnCerrarSesionMouseClicked

    private void BtnSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnSalirMouseClicked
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
    }//GEN-LAST:event_BtnSalirMouseClicked

    private void BtnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCerrarSesionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnCerrarSesionActionPerformed

    private void BtnCompraMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCompraMouseEntered
        BtnCompra.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnCompraMouseEntered

    private void BtnCompraMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCompraMouseExited
        BtnCompra.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnCompraMouseExited

    private void BtnFinanzasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnFinanzasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnFinanzasActionPerformed

    private void BtnProductoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProductoMouseClicked
        LblTitulo.setText("PRODUCTOS");
        
        Producto ventanaProducto = new Producto();
        ventanaProducto.setSize(848, 470);
        ventanaProducto.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(ventanaProducto, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnProductoMouseClicked

    private void BtnVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnVentaMouseClicked
        LblTitulo.setText("VENTA");
        
        Producto ventanaProducto = new Producto();
        Venta ventanaVenta = new Venta();
        ventanaVenta.setSize(848, 470);
        ventanaVenta.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(ventanaVenta, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnVentaMouseClicked

    private void BtnProveedorMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnProveedorMouseClicked
        LblTitulo.setText("PROVEEDORES");
        
        Proveedor ventanaProveedor = new Proveedor();
        ventanaProveedor.setSize(848, 470);
        ventanaProveedor.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(ventanaProveedor, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnProveedorMouseClicked

    private void BtnCompraMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCompraMouseClicked
        LblTitulo.setText("COMPRA");
        
        Compra ventanaCompra = new Compra();
        ventanaCompra.setSize(848, 470);
        ventanaCompra.setLocation(0,0);

        PnlFondo.removeAll();
        PnlFondo.add(ventanaCompra, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnCompraMouseClicked

    private void BtnUsuariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnUsuariosMouseClicked
        LblTitulo.setText("USUARIOS");
        
        Usuario ventanaUsuarios = new Usuario();
        ventanaUsuarios.setSize(848, 470);
        ventanaUsuarios.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(ventanaUsuarios, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnUsuariosMouseClicked

    private void BtnFinanzasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnFinanzasMouseClicked
        LblTitulo.setText("FINANZAS");
        
        Finanzas ventanaFinanzas = new Finanzas();
        ventanaFinanzas.setSize(848, 470);
        ventanaFinanzas.setLocation(0,0);
        
        PnlFondo.removeAll();
        PnlFondo.add(ventanaFinanzas, BorderLayout.CENTER);
        PnlFondo.revalidate();
        PnlFondo.repaint();
    }//GEN-LAST:event_BtnFinanzasMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnCerrarSesion;
    private javax.swing.JButton BtnCompra;
    private javax.swing.JButton BtnFinanzas;
    private javax.swing.JButton BtnProducto;
    private javax.swing.JButton BtnProveedor;
    private javax.swing.JButton BtnSalir;
    private javax.swing.JButton BtnUsuarios;
    private javax.swing.JButton BtnVenta;
    private javax.swing.JLabel ImgUsuario;
    private javax.swing.JLabel LblFecha;
    private javax.swing.JLabel LblHora;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JLabel LblUsuario;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlFondo;
    private javax.swing.JPanel PnlMenu;
    private javax.swing.JPanel PnlTitulo;
    private javax.swing.JSeparator SprUsuario;
    // End of variables declaration//GEN-END:variables
}