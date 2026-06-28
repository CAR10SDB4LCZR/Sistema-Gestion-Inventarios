package Views;

import Interfaces.DAOProducto;
import Interfaces.DAOProveedor;
import Modelos.Proveedor;
import Modelos.ProveedorComboItem;
import inventariotienda2.DAOProductoImpl;
import inventariotienda2.DAOProveedorImpl;
import java.awt.Color;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.Icon;
import javax.swing.ImageIcon;

public class Producto extends javax.swing.JPanel {

    public Producto() {
        initComponents();
        MostrarImagen();
        LoadProductos();
        cargarProveedores();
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
        String descripcion = TxtDescripcion.getText().trim();
        String precioCompra = TxtPrecioCompra.getText().trim();
        String precioVenta = TxtPrecioVenta.getText().trim();

        if (nombre.isEmpty() || descripcion.isEmpty() || precioCompra.isEmpty() || precioVenta.isEmpty()) {
            JOptionPane.showMessageDialog(null, "SE DEBEN LLENAR TODOS LOS CAMPOS");
            return false;
        }

        if (!precioCompra.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(null, "PRECIO DE COMPRA NO VALIDO. USA SOLO NUMEROS O DECIMALES.");
            return false;
        }

        if (!precioVenta.matches("\\d+(\\.\\d{1,2})?")) {
            JOptionPane.showMessageDialog(null, "PRECIO DE VENTA NO VALIDO. USA SOLO NUMEROS O DECIMALES.");
            return false;
        }

        return true;
    }
    
    public void LoadProductos(){
        try{
            DAOProducto dao = new DAOProductoImpl();
            DefaultTableModel model1 = (DefaultTableModel) TblProducto.getModel();
            model1.setRowCount(0);
            dao.listar().forEach((p) -> model1.addRow(new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getTipo(), p.getUnidad_medida(), p.getPrecio_compra(), p.getPrecio_venta(), p.getStock(), p.getNombre_proveedor()}));
        }
        catch(Exception e){
            JOptionPane.showMessageDialog(null, "ERROR");
        }
    }
    
    private void cargarProveedores() {
        try {
            DAOProveedor daoProveedor = new DAOProveedorImpl();
            List<Proveedor> proveedores = daoProveedor.listar();
            CbxProveedor.removeAllItems();

            for (Proveedor p : proveedores) {
                ProveedorComboItem item = new ProveedorComboItem(p.getId(), p.getNombre());
                CbxProveedor.addItem(item);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar proveedores: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        PnlBackground = new javax.swing.JPanel();
        ScpProducto = new javax.swing.JScrollPane();
        TblProducto = new javax.swing.JTable();
        PnlMenu1 = new javax.swing.JPanel();
        BtnAniadir = new javax.swing.JButton();
        BtnEditar = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        PnlMenu2 = new javax.swing.JPanel();
        LblNombre = new javax.swing.JLabel();
        TxtNombre = new javax.swing.JTextField();
        LblPrecioVenta = new javax.swing.JLabel();
        TxtPrecioVenta = new javax.swing.JTextField();
        LblDescripcion = new javax.swing.JLabel();
        TxtDescripcion = new javax.swing.JTextField();
        LblTipo = new javax.swing.JLabel();
        CbxTipo = new javax.swing.JComboBox<>();
        LblMedida = new javax.swing.JLabel();
        CbxMedida = new javax.swing.JComboBox<>();
        LblPrecioCompra = new javax.swing.JLabel();
        TxtPrecioCompra = new javax.swing.JTextField();
        LblProveedor = new javax.swing.JLabel();
        CbxProveedor = new javax.swing.JComboBox<>();
        TxtBuscar = new javax.swing.JTextField();
        PnlBuscar = new javax.swing.JPanel();
        ImgBuscar = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        setBackground(new java.awt.Color(255, 255, 255));
        setMaximumSize(new java.awt.Dimension(848, 470));
        setMinimumSize(new java.awt.Dimension(848, 470));
        setPreferredSize(new java.awt.Dimension(848, 470));

        PnlBackground.setBackground(new java.awt.Color(255, 255, 255));
        PnlBackground.setMaximumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setMinimumSize(new java.awt.Dimension(848, 470));
        PnlBackground.setPreferredSize(new java.awt.Dimension(848, 470));

        TblProducto.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TblProducto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "id", "Nombre", "Descripcion", "Tipo", "Unidad de medida", "Precio Compra", "Precio Venta", "Stock", "Proveedor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Integer.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.Float.class, java.lang.Integer.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        ScpProducto.setViewportView(TblProducto);

        PnlMenu1.setBackground(new java.awt.Color(70, 73, 90));

        BtnAniadir.setBackground(new java.awt.Color(209, 206, 225));
        BtnAniadir.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        BtnAniadir.setForeground(new java.awt.Color(11, 13, 12));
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
        BtnEditar.setForeground(new java.awt.Color(11, 13, 12));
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
        BtnEliminar.setForeground(new java.awt.Color(11, 13, 12));
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setBorder(null);
        BtnEliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnEliminar.setMaximumSize(new java.awt.Dimension(32, 16));
        BtnEliminar.setMinimumSize(new java.awt.Dimension(32, 16));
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenu1Layout.createSequentialGroup()
                .addContainerGap(23, Short.MAX_VALUE)
                .addGroup(PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(BtnAniadir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEditar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 75, Short.MAX_VALUE))
                .addGap(20, 20, 20))
        );
        PnlMenu1Layout.setVerticalGroup(
            PnlMenu1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(BtnAniadir, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        PnlMenu2.setBackground(new java.awt.Color(70, 73, 90));

        LblNombre.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblNombre.setForeground(new java.awt.Color(251, 225, 52));
        LblNombre.setText("Nombre:");

        TxtNombre.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtNombre.setForeground(new java.awt.Color(11, 13, 12));

        LblPrecioVenta.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblPrecioVenta.setForeground(new java.awt.Color(251, 225, 52));
        LblPrecioVenta.setText("Precio Venta:");

        TxtPrecioVenta.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtPrecioVenta.setForeground(new java.awt.Color(11, 13, 12));

        LblDescripcion.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblDescripcion.setForeground(new java.awt.Color(251, 225, 52));
        LblDescripcion.setText("Descripción:");

        TxtDescripcion.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtDescripcion.setForeground(new java.awt.Color(11, 13, 12));

        LblTipo.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblTipo.setForeground(new java.awt.Color(251, 225, 52));
        LblTipo.setText("Tipo:");

        CbxTipo.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxTipo.setForeground(new java.awt.Color(11, 13, 12));
        CbxTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Bebida", "Comestible", "Fruta/Verdura", "Producto de limpieza" }));
        CbxTipo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        LblMedida.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblMedida.setForeground(new java.awt.Color(251, 225, 52));
        LblMedida.setText("Unidad Medida:");

        CbxMedida.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxMedida.setForeground(new java.awt.Color(11, 13, 12));
        CbxMedida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Unidad", "Kilos" }));
        CbxMedida.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        LblPrecioCompra.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblPrecioCompra.setForeground(new java.awt.Color(251, 225, 52));
        LblPrecioCompra.setText("Precio Compra:");

        TxtPrecioCompra.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N

        LblProveedor.setFont(new java.awt.Font("Tw Cen MT", 1, 14)); // NOI18N
        LblProveedor.setForeground(new java.awt.Color(251, 225, 52));
        LblProveedor.setText("Proveedor:");

        CbxProveedor.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        CbxProveedor.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        javax.swing.GroupLayout PnlMenu2Layout = new javax.swing.GroupLayout(PnlMenu2);
        PnlMenu2.setLayout(PnlMenu2Layout);
        PnlMenu2Layout.setHorizontalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu2Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(LblNombre)
                    .addComponent(LblTipo)
                    .addComponent(LblDescripcion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CbxTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LblMedida)
                    .addGroup(PnlMenu2Layout.createSequentialGroup()
                        .addComponent(LblPrecioVenta)
                        .addGap(8, 8, 8))
                    .addComponent(LblPrecioCompra, javax.swing.GroupLayout.Alignment.LEADING))
                .addGap(18, 18, 18)
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(TxtPrecioCompra, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(TxtPrecioVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(CbxMedida, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(LblProveedor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(CbxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
        );
        PnlMenu2Layout.setVerticalGroup(
            PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlMenu2Layout.createSequentialGroup()
                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PnlMenu2Layout.createSequentialGroup()
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlMenu2Layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(LblNombre)
                                    .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlMenu2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(LblMedida)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(CbxTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(LblTipo)
                            .addComponent(LblPrecioCompra))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(LblDescripcion)
                                .addComponent(TxtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(LblPrecioVenta)))
                    .addGroup(PnlMenu2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PnlMenu2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(LblProveedor)
                                .addComponent(CbxProveedor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(CbxMedida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TxtPrecioCompra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(TxtPrecioVenta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(23, Short.MAX_VALUE))
        );

        TxtBuscar.setFont(new java.awt.Font("Tw Cen MT", 0, 14)); // NOI18N
        TxtBuscar.setForeground(new java.awt.Color(204, 204, 204));
        TxtBuscar.setText("Buscar producto por nombre");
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

        javax.swing.GroupLayout PnlBackgroundLayout = new javax.swing.GroupLayout(PnlBackground);
        PnlBackground.setLayout(PnlBackgroundLayout);
        PnlBackgroundLayout.setHorizontalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 764, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PnlBackgroundLayout.createSequentialGroup()
                        .addComponent(ScpProducto)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(PnlMenu2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(26, 26, 26))
        );
        PnlBackgroundLayout.setVerticalGroup(
            PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PnlBackgroundLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(PnlBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PnlBackgroundLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ScpProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(PnlMenu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(PnlMenu2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PnlBackground, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(PnlBackground, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnAniadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAniadirActionPerformed
        if (!validarCampos()) return;

        Modelos.Producto producto = new Modelos.Producto();
        producto.setNombre(TxtNombre.getText());
        producto.setDescripcion(TxtDescripcion.getText());
        producto.setTipo(CbxTipo.getSelectedItem().toString());
        producto.setUnidad_medida(CbxMedida.getSelectedItem().toString());
        float precioCompra = Float.parseFloat(TxtPrecioCompra.getText());
        float precioVenta = Float.parseFloat(TxtPrecioVenta.getText());
        producto.setPrecio_compra(precioCompra);
        producto.setPrecio_venta(precioVenta);
        producto.setStock(0);
        ProveedorComboItem seleccionado = (ProveedorComboItem) CbxProveedor.getSelectedItem();
        producto.setId_proveedor(seleccionado.getId());

        try {
            DAOProducto dao = new DAOProductoImpl();
            dao.aniadir(producto);
            JOptionPane.showMessageDialog(null, "PRODUCTO REGISTRADO");
            
            TxtNombre.setText("");
            TxtDescripcion.setText("");
            CbxTipo.setSelectedIndex(-1);
            CbxMedida.setSelectedIndex(-1);
            TxtPrecioCompra.setText("");
            TxtPrecioVenta.setText("");
            CbxProveedor.setSelectedIndex(-1);
            
            LoadProductos();
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "NO SE PUDO REGISTRAR");
        }
    }//GEN-LAST:event_BtnAniadirActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
        int selectedRow = TblProducto.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN PRODUCTO A ELIMINAR");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(null, "¿ESTÁS SEGURO DE ELIMINAR ESTE PRODUCTO?", "CONFIRMAR", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = (int) TblProducto.getValueAt(selectedRow, 0);
            
            DAOProducto dao = new DAOProductoImpl();
            dao.eliminar(id);

            DefaultTableModel model = (DefaultTableModel) TblProducto.getModel();
            model.removeRow(selectedRow);

            JOptionPane.showMessageDialog(null, "PRODUCTO ELIMINADO EXITOSAMENTE");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR EL PRODUCTO");
        }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEditarActionPerformed
        int selectedRow = TblProducto.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null, "DEBES SELECCIONAR UN PRODUCTO PARA EDITAR");
            return;
        }

        int idProducto = (int) TblProducto.getValueAt(selectedRow, 0);

        try {
            DAOProducto dao = new DAOProductoImpl();
            Modelos.Producto producto = dao.getProductoId(idProducto);

            EditarProducto editar = new EditarProducto(producto, this);
            editar.setVisible(true);
        }
        catch (Exception e) {
            JOptionPane.showMessageDialog(null, "ERROR AL CARGAR LOS DATOS DEL PRODUCTO"+e);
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
            TxtBuscar.setText("Buscar producto por nombre");
            TxtBuscar.setForeground(Color.LIGHT_GRAY);
        }
    }//GEN-LAST:event_TxtBuscarFocusLost

    private void TxtBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TxtBuscarMouseClicked
        if(TxtBuscar.getText().equals("Buscar producto por nombre")){
            TxtBuscar.setText("");
            TxtBuscar.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_TxtBuscarMouseClicked

    private void ImgBuscarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_ImgBuscarMouseClicked
        String buscar = TxtBuscar.getText().trim();
        
        if(TxtBuscar.getText().equals("Buscar producto por nombre")){
            JOptionPane.showMessageDialog(null, "ESCRIBE EL NOMBRE DEL PRODUCTO A BUSCAR");
        } else{
            try {
                DAOProducto dao = new DAOProductoImpl();
                List<Modelos.Producto> lista = dao.buscar(buscar);

                DefaultTableModel modelo = (DefaultTableModel) TblProducto.getModel();
                modelo.setRowCount(0);

                if (lista.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "NO SE ENCONTRO NINGUN PRODUCTO");
                    TxtBuscar.setText("");
                } else {
                    lista.forEach((p) -> modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getDescripcion(), p.getTipo(), p.getUnidad_medida(), p.getPrecio_compra(), p.getPrecio_venta(), p.getStock(), p.getNombre_proveedor()}));
                    JOptionPane.showMessageDialog(null, "PRODUCTOS ENCONTRADOS");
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
    private javax.swing.JComboBox<String> CbxMedida;
    private javax.swing.JComboBox<ProveedorComboItem> CbxProveedor;
    private javax.swing.JComboBox<String> CbxTipo;
    private javax.swing.JLabel ImgBuscar;
    private javax.swing.JLabel LblDescripcion;
    private javax.swing.JLabel LblMedida;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblPrecioCompra;
    private javax.swing.JLabel LblPrecioVenta;
    private javax.swing.JLabel LblProveedor;
    private javax.swing.JLabel LblTipo;
    private javax.swing.JPanel PnlBackground;
    private javax.swing.JPanel PnlBuscar;
    private javax.swing.JPanel PnlMenu1;
    private javax.swing.JPanel PnlMenu2;
    private javax.swing.JScrollPane ScpProducto;
    private javax.swing.JTable TblProducto;
    private javax.swing.JTextField TxtBuscar;
    private javax.swing.JTextField TxtDescripcion;
    private javax.swing.JTextField TxtNombre;
    private javax.swing.JTextField TxtPrecioCompra;
    private javax.swing.JTextField TxtPrecioVenta;
    private javax.swing.JComboBox<String> jComboBox1;
    // End of variables declaration//GEN-END:variables
}