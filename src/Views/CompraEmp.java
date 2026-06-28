package Views;

import Interfaces.DAOCompraEmp;
import Interfaces.DAOMovimiento;
import Interfaces.DAOProductoEmp;
import Modelos.Producto;
import Modelos.ProductoComboItem;
import inventariotienda2.DAOCompraEmpImpl;
import inventariotienda2.DAOMovimientoImpl;
import inventariotienda2.DAOProductoEmpImpl;
import javax.swing.JOptionPane;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CompraEmp extends javax.swing.JPanel {

    public CompraEmp() {
        initComponents();
        LoadCompra();
        cargarProductos();
    }

    private void LoadCompra(){
        try{
            DAOCompraEmp dao = new DAOCompraEmpImpl();
            DefaultTableModel model1 = (DefaultTableModel) TblCobro.getModel();
            model1.setRowCount(0);
            dao.listar().forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getNombre_producto(), p.getCantidad(), p.getPrecio_unitario(), p.getPrecio_total(), p.getNombre_proveedor()}));
            actualizarTotal();
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR");
        }
    }
    
    private void actualizarTotal() {
        float total = 0;
        for (int i = 0; i < TblCobro.getRowCount(); i++) {
            Object valor = TblCobro.getValueAt(i, 4);
            if (valor instanceof Number) {
                total += ((Number) valor).floatValue();
            } else if (valor != null) {
                try {
                    total += Float.parseFloat(valor.toString());
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Error al actualizar el total");
                }
            }
        }
        TxtTotal.setText(String.format("$ %.2f", total));
    }
    
    private void cargarProductos() {
        try {
            DAOProductoEmp dao = new DAOProductoEmpImpl();
            List<Producto> producto = dao.listar();
            CbxProducto.removeAllItems();

            for (Producto p : producto) {
                ProductoComboItem item = new ProductoComboItem(p.getId(), p.getNombre());
                CbxProducto.addItem(item);
            }
        } catch(Exception e){
            JOptionPane.showMessageDialog(null, "Error al cargar los productos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PnlBackground = new javax.swing.JPanel();
        LblProducto = new javax.swing.JLabel();
        CbxProducto = new javax.swing.JComboBox<>();
        LblCantidad = new javax.swing.JLabel();
        SpnCantidad = new javax.swing.JSpinner();
        BtnAgregar = new javax.swing.JButton();
        BtnQuitar = new javax.swing.JButton();
        ScpCobro = new javax.swing.JScrollPane();
        TblCobro = new javax.swing.JTable();
        BtnCancelar = new javax.swing.JButton();
        LblTotal = new javax.swing.JLabel();
        TxtTotal = new javax.swing.JTextField();
        BtnPedir = new javax.swing.JButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setMinimumSize(new java.awt.Dimension(848, 470));

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));
        PnlBackground.setMinimumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setPreferredSize(new java.awt.Dimension(848, 470));

        LblProducto.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblProducto.setForeground(new java.awt.Color(11, 13, 12));
        LblProducto.setText("Producto:");

        CbxProducto.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxProducto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        LblCantidad.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblCantidad.setText("Cantidad:");

        SpnCantidad.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        SpnCantidad.setModel(new javax.swing.SpinnerNumberModel(1, 1, null, 1));
        SpnCantidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        BtnAgregar.setBackground(new java.awt.Color(209, 206, 225));
        BtnAgregar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnAgregar.setForeground(new java.awt.Color(11, 13, 12));
        BtnAgregar.setText("Agregar");
        BtnAgregar.setBorder(null);
        BtnAgregar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnAgregar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnAgregarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnAgregarMouseExited(evt);
            }
        });
        BtnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAgregarActionPerformed(evt);
            }
        });

        BtnQuitar.setBackground(new java.awt.Color(209, 206, 225));
        BtnQuitar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnQuitar.setForeground(new java.awt.Color(11, 13, 12));
        BtnQuitar.setText("Quitar");
        BtnQuitar.setBorder(null);
        BtnQuitar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnQuitar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnQuitarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnQuitarMouseExited(evt);
            }
        });
        BtnQuitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnQuitarActionPerformed(evt);
            }
        });

        TblCobro.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblCobro.setForeground(new java.awt.Color(11, 13, 12));
        TblCobro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Producto", "Cantidad", "Precio Unitario", "Importe", "Proveedor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.Integer.class, java.lang.Float.class, java.lang.Float.class, java.lang.String.class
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
        TblCobro.setToolTipText("");
        ScpCobro.setViewportView(TblCobro);

        BtnCancelar.setBackground(new java.awt.Color(209, 206, 225));
        BtnCancelar.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnCancelar.setText("Cancelar");
        BtnCancelar.setBorder(null);
        BtnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnCancelar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnCancelarMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnCancelarMouseExited(evt);
            }
        });
        BtnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnCancelarActionPerformed(evt);
            }
        });

        LblTotal.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTotal.setText("Total:");

        TxtTotal.setEditable(false);
        TxtTotal.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtTotal.setForeground(new java.awt.Color(11, 13, 12));
        TxtTotal.setText("$ 0.00");

        BtnPedir.setBackground(new java.awt.Color(251, 225, 52));
        BtnPedir.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnPedir.setForeground(new java.awt.Color(11, 13, 12));
        BtnPedir.setText("Pedir");
        BtnPedir.setBorder(null);
        BtnPedir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnPedir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                BtnPedirMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                BtnPedirMouseExited(evt);
            }
        });
        BtnPedir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnPedirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGap(72, 72, 72)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(ScpCobro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 694, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                                .addComponent(LblProducto)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(CbxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(LblCantidad)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(SpnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(55, 55, 55)
                                .addComponent(BtnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33)
                                .addComponent(BtnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(BtnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(LblTotal)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TxtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(96, 96, 96)
                        .addComponent(BtnPedir, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)))
                .addContainerGap(82, Short.MAX_VALUE))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlBackgroundLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblCantidad)
                            .addComponent(SpnCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblProducto)
                            .addComponent(CbxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 27, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(BtnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(BtnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)))
                .addComponent(ScpCobro, javax.swing.GroupLayout.PREFERRED_SIZE, 269, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnPedir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblTotal)
                    .addComponent(TxtTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAgregarActionPerformed
        try {
            ProductoComboItem seleccionado = (ProductoComboItem) CbxProducto.getSelectedItem();
            if (seleccionado == null || seleccionado.getId() == 0) {
                JOptionPane.showMessageDialog(null, "Debes seleccionar un producto valido.");
                return;
            }

            int idProducto = seleccionado.getId();
            int cantidad = (int) SpnCantidad.getValue();

            DAOProductoEmp daoProducto = new DAOProductoEmpImpl();
            Producto producto = daoProducto.getProductoId(idProducto);
            if (producto == null) {
                JOptionPane.showMessageDialog(null, "No se encontro el producto en la base de datos.");
                return;
            }

            float precioUnitario = producto.getPrecio_compra();
            float precioTotal = precioUnitario * cantidad;
            int idProveedor = producto.getId_proveedor();

            Modelos.Compra compra = new Modelos.Compra();
            compra.setId_producto(idProducto);
            compra.setId_proveedor(idProveedor);
            compra.setCantidad(cantidad);
            compra.setPrecio_unitario(precioUnitario);
            compra.setPrecio_total(precioTotal);

            DAOCompraEmp daoCompra = new DAOCompraEmpImpl();
            daoCompra.agregar(compra);

            CbxProducto.setSelectedIndex(0);
            SpnCantidad.setValue(1);
            LoadCompra();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al agregar el producto: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnAgregarActionPerformed

    private void BtnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnQuitarActionPerformed
        int selectedRow = TblCobro.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN PRODUCTO A QUITAR");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "¿ESTAS SEGURO DE QUITAR ESTE PRODUCTO?", "CONFIRMAR", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = (int) TblCobro.getValueAt(selectedRow, 0);
            DAOCompraEmp dao = new DAOCompraEmpImpl();
            dao.quitar(id);

            DefaultTableModel model = (DefaultTableModel) TblCobro.getModel();
            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(null, "PRODUCTO QUITADO EXITOSAMENTE");
            actualizarTotal();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL QUITAR EL PRODUCTO");
        }
    }//GEN-LAST:event_BtnQuitarActionPerformed

    private void BtnPedirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnPedirActionPerformed
        try {
            if (TblCobro.getRowCount() == 0) {
                JOptionPane.showMessageDialog(null, "NO HAY PRODUCTOS ADGREGADOS A SU PEDIDO");
                return;
            }

            String textoTotal = TxtTotal.getText().replace("$", "").trim();
            float total = Float.parseFloat(textoTotal);

            String input = JOptionPane.showInputDialog(null, "¿Con cuanto va a pagar?", "Cobro", JOptionPane.PLAIN_MESSAGE);
            if (input == null || input.trim().isEmpty()) return;

            float pago = Float.parseFloat(input);

            if (pago < total) {
                JOptionPane.showMessageDialog(null, "PAGO INSUFICIENTE. NO SE PUDO REALIZAR EL PEDIDO");
                return;
            }

            float cambio = pago - total;

            Modelos.Movimiento movimiento = new Modelos.Movimiento();
            movimiento.setTipo("Egreso");
            movimiento.setDescripcion("Compra de producto");
            movimiento.setMonto(total);

            DAOMovimiento daoMovimiento = new DAOMovimientoImpl();
            daoMovimiento.registrar(movimiento);
            
            DAOCompraEmp dao = new DAOCompraEmpImpl();
            dao.incrementarStock();
            dao.vaciarTabla();
            JOptionPane.showMessageDialog(null, String.format("COMPRA REALIZADA CORRECTAMENTE.\nCAMBIO: $ %.2f", cambio));
            JOptionPane.showMessageDialog(null, "NUEVO STOCK AGREGADO");

            LoadCompra();
        }
        catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ENTRADA NO VALIDA");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL PROCESAR EL COBRO: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnPedirActionPerformed

    private void BtnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnCancelarActionPerformed
        int confirm = JOptionPane.showConfirmDialog(null, "¿SEGURO QUE QUIERES CANCELAR ESTE PEDIDO?", "CONFIRMAR", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            DAOCompraEmp dao = new DAOCompraEmpImpl();
            dao.vaciarTabla();
            LoadCompra();
            actualizarTotal();
            JOptionPane.showMessageDialog(null, "SE HA CANCELADO EL PEDIDO");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR: " + e.getMessage());
        }
    }//GEN-LAST:event_BtnCancelarActionPerformed

    private void BtnAgregarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAgregarMouseEntered
        BtnAgregar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnAgregarMouseEntered

    private void BtnQuitarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnQuitarMouseEntered
        BtnQuitar.setBackground(new java.awt.Color(162,160,172));
    }//GEN-LAST:event_BtnQuitarMouseEntered

    private void BtnCancelarMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCancelarMouseEntered
        BtnCancelar.setBackground(new java.awt.Color(255,51,51));
    }//GEN-LAST:event_BtnCancelarMouseEntered

    private void BtnAgregarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnAgregarMouseExited
        BtnAgregar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnAgregarMouseExited

    private void BtnQuitarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnQuitarMouseExited
        BtnQuitar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnQuitarMouseExited

    private void BtnCancelarMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnCancelarMouseExited
        BtnCancelar.setBackground(new java.awt.Color(209,206,225));
    }//GEN-LAST:event_BtnCancelarMouseExited

    private void BtnPedirMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnPedirMouseEntered
        BtnPedir.setBackground(new java.awt.Color(203,182,40));
    }//GEN-LAST:event_BtnPedirMouseEntered

    private void BtnPedirMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_BtnPedirMouseExited
        BtnPedir.setBackground(new java.awt.Color(251,225,52));
    }//GEN-LAST:event_BtnPedirMouseExited

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnAgregar;
    private javax.swing.JButton BtnCancelar;
    private javax.swing.JButton BtnPedir;
    private javax.swing.JButton BtnQuitar;
    private javax.swing.JComboBox<ProductoComboItem> CbxProducto;
    private javax.swing.JLabel LblCantidad;
    private javax.swing.JLabel LblProducto;
    private javax.swing.JLabel LblTotal;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JScrollPane ScpCobro;
    private javax.swing.JSpinner SpnCantidad;
    private javax.swing.JTable TblCobro;
    private javax.swing.JTextField TxtTotal;
    // End of variables declaration//GEN-END:variables
}