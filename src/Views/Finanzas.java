package Views;

import Interfaces.DAOMovimiento;
import inventariotienda2.DAOMovimientoImpl;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Finanzas extends javax.swing.JPanel {

    public Finanzas() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PnlBackground = new javax.swing.JPanel();
        LblFechaInicio = new javax.swing.JLabel();
        DcrFechaInicio = new com.toedter.calendar.JDateChooser();
        LblFechaFin = new javax.swing.JLabel();
        DcrFechaFin = new com.toedter.calendar.JDateChooser();
        ScpFinanzas = new javax.swing.JScrollPane();
        TblFinanzas = new javax.swing.JTable();
        PnlMenu = new javax.swing.JPanel();
        LblMovimientos = new javax.swing.JLabel();
        BtnTodos = new javax.swing.JButton();
        BtnIngresos = new javax.swing.JButton();
        BtnEgresos = new javax.swing.JButton();
        BtnRegistrarEgreso = new javax.swing.JButton();
        LblTotal = new javax.swing.JLabel();
        TxtTotal = new javax.swing.JTextField();
        BtnRegistrarIngreso = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(848, 470));

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));
        PnlBackground.setMinimumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setPreferredSize(new java.awt.Dimension(848, 470));

        LblFechaInicio.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblFechaInicio.setText("Desde:");

        DcrFechaInicio.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblFechaFin.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblFechaFin.setText("Hasta:");

        DcrFechaFin.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        TblFinanzas.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblFinanzas.setForeground(new java.awt.Color(11, 13, 12));
        TblFinanzas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "Tipo", "Descripcion", "Monto", "Fecha"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScpFinanzas.setViewportView(TblFinanzas);

        PnlMenu.setBackground(new java.awt.Color(70, 73, 90));

        LblMovimientos.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMovimientos.setForeground(new java.awt.Color(251, 225, 52));
        LblMovimientos.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LblMovimientos.setText("Movimientos");

        BtnTodos.setBackground(new java.awt.Color(209, 206, 225));
        BtnTodos.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnTodos.setText("Todos");
        BtnTodos.setBorder(null);
        BtnTodos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnTodos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnTodosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnTodosMouseExited(evt);
            }
        });
        BtnTodos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnTodosActionPerformed(evt);
            }
        });

        BtnIngresos.setBackground(new java.awt.Color(209, 206, 225));
        BtnIngresos.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnIngresos.setText("Ingresos");
        BtnIngresos.setBorder(null);
        BtnIngresos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnIngresos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnIngresosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnIngresosMouseExited(evt);
            }
        });
        BtnIngresos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnIngresosActionPerformed(evt);
            }
        });

        BtnEgresos.setBackground(new java.awt.Color(209, 206, 225));
        BtnEgresos.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnEgresos.setText("Egresos");
        BtnEgresos.setBorder(null);
        BtnEgresos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEgresos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnEgresosMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnEgresosMouseExited(evt);
            }
        });
        BtnEgresos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEgresosActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlMenuLayout = new javax.swing.GroupLayout(PnlMenu);
        PnlMenu.setLayout(PnlMenuLayout);
        PnlMenuLayout.setHorizontalGroup(
            PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenuLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(LblMovimientos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenuLayout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnEgresos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnIngresos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21))
        );
        PnlMenuLayout.setVerticalGroup(
            PnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenuLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LblMovimientos)
                .addGap(18, 18, 18)
                .addComponent(BtnTodos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnIngresos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnEgresos, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23))
        );

        BtnRegistrarEgreso.setBackground(new java.awt.Color(209, 206, 225));
        BtnRegistrarEgreso.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnRegistrarEgreso.setText("Registrar Egreso");
        BtnRegistrarEgreso.setBorder(null);
        BtnRegistrarEgreso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnRegistrarEgreso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnRegistrarEgresoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnRegistrarEgresoMouseExited(evt);
            }
        });
        BtnRegistrarEgreso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRegistrarEgresoActionPerformed(evt);
            }
        });

        LblTotal.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTotal.setText("Total:");

        TxtTotal.setEditable(false);
        TxtTotal.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtTotal.setText("$ 0.00");

        BtnRegistrarIngreso.setBackground(new java.awt.Color(209, 206, 225));
        BtnRegistrarIngreso.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnRegistrarIngreso.setText("Registrar Ingreso");
        BtnRegistrarIngreso.setBorder(null);
        BtnRegistrarIngreso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnRegistrarIngreso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnRegistrarIngresoMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnRegistrarIngresoMouseExited(evt);
            }
        });
        BtnRegistrarIngreso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRegistrarIngresoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap(37, Short.MAX_VALUE)
                .addComponent(ScpFinanzas, javax.swing.GroupLayout.PREFERRED_SIZE, 630, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32))
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGap(185, 185, 185)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(DcrFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(86, 86, 86)
                                .addComponent(DcrFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addGap(59, 59, 59)
                                .addComponent(LblFechaInicio)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(LblFechaFin)
                                .addGap(62, 62, 62))))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGap(106, 106, 106)
                        .addComponent(BtnRegistrarIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(BtnRegistrarEgreso, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(121, 121, 121)
                        .addComponent(LblTotal)
                        .addGap(18, 18, 18)
                        .addComponent(TxtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(LblFechaInicio)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(DcrFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(LblFechaFin)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(DcrFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlMenu, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ScpFinanzas, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(LblTotal)
                    .addComponent(TxtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnRegistrarEgreso, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnRegistrarIngreso, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnTodosActionPerformed
        Date FechaInicio = DcrFechaInicio.getDate();
        Date FechaFin = DcrFechaFin.getDate();
        
        if (FechaInicio == null || FechaFin == null) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN RANGO DE FECHAS", "Fechas requeridas", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try{
            DAOMovimiento dao = new DAOMovimientoImpl();
            
            LblTotal.setText("Total:");
            float total = dao.calcularTotalGeneral(FechaInicio, FechaFin);
            TxtTotal.setText(String.format("$ %.2f", total));
            
            if(total > 0){
                TxtTotal.setForeground(new java.awt.Color(0,204,0));
            } else if(total < 0){
                TxtTotal.setForeground(new java.awt.Color(255,0,0));
            } else{
                TxtTotal.setForeground(new java.awt.Color(0,0,0));
            }
            
            DefaultTableModel model1 = (DefaultTableModel) TblFinanzas.getModel();
            model1.setRowCount(0);
            dao.listaGeneral(FechaInicio, FechaFin).forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getTipo(), p.getDescripcion(), p.getMonto(), p.getFecha()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS MOVIMIENTOS: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnTodosActionPerformed

    private void BtnIngresosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIngresosActionPerformed
        Date FechaInicio = DcrFechaInicio.getDate();
        Date FechaFin = DcrFechaFin.getDate();
        
        if (FechaInicio == null || FechaFin == null) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN RANGO DE FECHAS", "Fechas requeridas", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try{
            DAOMovimiento dao = new DAOMovimientoImpl();
            
            LblTotal.setText("Ingresos:");
            float total = dao.calcularTotalIngresos(FechaInicio, FechaFin);
            TxtTotal.setText(String.format("$ %.2f", total));
            
            if(total == 0){
                TxtTotal.setForeground(new java.awt.Color(0,0,0));
            } else{
                TxtTotal.setForeground(new java.awt.Color(0,204,0));
            }

            DefaultTableModel model1 = (DefaultTableModel) TblFinanzas.getModel();
            model1.setRowCount(0);
            dao.listaIngresos(FechaInicio, FechaFin).forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getTipo(), p.getDescripcion(), p.getMonto(), p.getFecha()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS MOVIMIENTOS: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnIngresosActionPerformed

    private void BtnEgresosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEgresosActionPerformed
        Date FechaInicio = DcrFechaInicio.getDate();
        Date FechaFin = DcrFechaFin.getDate();
        
        if (FechaInicio == null || FechaFin == null) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN RANGO DE FECHAS", "Fechas requeridas", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        try{
            DAOMovimiento dao = new DAOMovimientoImpl();
            
            LblTotal.setText("Egresos:");
            float total = dao.calcularTotalEgresos(FechaInicio, FechaFin);
            TxtTotal.setText(String.format("$ %.2f", total));
            
            if(total == 0){
                TxtTotal.setForeground(new java.awt.Color(0,0,0));
            } else{
                TxtTotal.setForeground(new java.awt.Color(255,0,0));
            }
            
            DefaultTableModel model1 = (DefaultTableModel) TblFinanzas.getModel();
            model1.setRowCount(0);
            dao.listaEgresos(FechaInicio, FechaFin).forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getTipo(), p.getDescripcion(), p.getMonto(), p.getFecha()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS MOVIMIENTOS: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnEgresosActionPerformed

    private void BtnRegistrarEgresoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarEgresoActionPerformed
        RegistrarEgreso egreso = new RegistrarEgreso();
        egreso.setVisible(true);
    }//GEN-LAST:event_BtnRegistrarEgresoActionPerformed

    private void BtnRegistrarIngresoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarIngresoActionPerformed
        RegistrarIngreso ingreso = new RegistrarIngreso();
        ingreso.setVisible(true);
    }//GEN-LAST:event_BtnRegistrarIngresoActionPerformed

    private void BtnTodosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnTodosMouseEntered
        BtnTodos.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnTodosMouseEntered

    private void BtnIngresosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnIngresosMouseEntered
        BtnIngresos.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnIngresosMouseEntered

    private void BtnEgresosMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEgresosMouseEntered
        BtnEgresos.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnEgresosMouseEntered

    private void BtnRegistrarIngresoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarIngresoMouseEntered
        BtnRegistrarIngreso.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnRegistrarIngresoMouseEntered

    private void BtnRegistrarEgresoMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarEgresoMouseEntered
        BtnRegistrarEgreso.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnRegistrarEgresoMouseEntered

    private void BtnTodosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnTodosMouseExited
        BtnTodos.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnTodosMouseExited

    private void BtnIngresosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnIngresosMouseExited
        BtnIngresos.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnIngresosMouseExited

    private void BtnEgresosMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnEgresosMouseExited
        BtnEgresos.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnEgresosMouseExited

    private void BtnRegistrarIngresoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarIngresoMouseExited
        BtnRegistrarIngreso.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnRegistrarIngresoMouseExited

    private void BtnRegistrarEgresoMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnRegistrarEgresoMouseExited
        BtnRegistrarEgreso.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnRegistrarEgresoMouseExited


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnEgresos;
    private javax.swing.JButton BtnIngresos;
    private javax.swing.JButton BtnRegistrarEgreso;
    private javax.swing.JButton BtnRegistrarIngreso;
    private javax.swing.JButton BtnTodos;
    private com.toedter.calendar.JDateChooser DcrFechaFin;
    private com.toedter.calendar.JDateChooser DcrFechaInicio;
    private javax.swing.JLabel LblFechaFin;
    private javax.swing.JLabel LblFechaInicio;
    private javax.swing.JLabel LblMovimientos;
    private javax.swing.JLabel LblTotal;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlMenu;
    private javax.swing.JScrollPane ScpFinanzas;
    private javax.swing.JTable TblFinanzas;
    private javax.swing.JTextField TxtTotal;
    // End of variables declaration//GEN-END:variables
}