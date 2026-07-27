package vista;

import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import conexion.Conexion;
import controlador.Ctrl_Producto;
import java.awt.Dimension;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import modelo.Producto;
import controlador.Ctrl_Producto;

public class JInternalFrameActualizarStock extends javax.swing.JInternalFrame {

    //variables
    int idProducto = 0;
    int cantidad = 0;

    /**
     * Creates new form JInternalFrameActualiarStock
     */
    public JInternalFrameActualizarStock() {
        initComponents();
        setTitle("Actualizar Stock de los Produstos");
        setSize(new Dimension(400, 300));

        this.CargarComboProductos();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txt_cantidadActual = new javax.swing.JTextField();
        txt_cantidadNueva = new javax.swing.JTextField();
        jComboBox_producto = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jLabel_Wallpaper = new javax.swing.JLabel();

        setClosable(true);
        setIconifiable(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Actualizar Stock de Productos");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 15, 280, 30));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("Producto:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 100, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Stock Actual:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 100, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("Stock Nuevo:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, 100, -1));

        txt_cantidadActual.setBackground(new java.awt.Color(255, 255, 255));
        txt_cantidadActual.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        txt_cantidadActual.setEnabled(false);
        getContentPane().add(txt_cantidadActual, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 90, 170, 23));

        txt_cantidadNueva.setBackground(new java.awt.Color(255, 255, 255));
        txt_cantidadNueva.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        getContentPane().add(txt_cantidadNueva, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 130, 170, 23));

        jComboBox_producto.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jComboBox_producto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione Producto:", "Item 2", "Item 3", "Item 4" }));
        jComboBox_producto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox_productoActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox_producto, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 60, 170, -1));

        jButton1.setBackground(new java.awt.Color(51, 204, 0));
        jButton1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(0, 0, 0));
        jButton1.setText("Actualizar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 170, 170, 30));

        jLabel_Wallpaper.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/fondo3.jpg"))); // NOI18N
        getContentPane().add(jLabel_Wallpaper, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -40, 410, 310));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox_productoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox_productoActionPerformed
        this.MostrarStock();

    }//GEN-LAST:event_jComboBox_productoActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        //validamios seleccion de producto
        if (!jComboBox_producto.getSelectedItem().equals("Seleccione Producto")) {
            //validamos campo vacio
            if (!txt_cantidadNueva.getText().isEmpty()) {
                //validamos que es el usuario no ingrese otros caraceteres no numericos
                boolean validacion = validar(txt_cantidadNueva.getText().trim());
                if (validacion == true) {
                    //validamos que la cantidad sea mayor cero(0)
                    if (Integer.parseInt(txt_cantidadNueva.getText()) > 0) {
                        
                        Producto producto = new Producto();
                        Ctrl_Producto controlProducto = new  Ctrl_Producto();
                        int stockActual = Integer.parseInt(txt_cantidadActual.getText().trim());
                        int stockNueva= Integer.parseInt(txt_cantidadNueva.getText().trim());
                        
                        
                        stockNueva =  stockActual + stockNueva;
                        producto.setCantidad(stockActual);
                        if (controlProducto.actualizar(producto, idProducto)) {
                            JOptionPane.showMessageDialog(null, "Stock Actualizado");
                            jComboBox_producto.setSelectedItem("Seleccione Producto");
                            txt_cantidadActual.setText("");
                            txt_cantidadNueva.setText("");
                            this.CargarComboProductos();
                        } else {
                            JOptionPane.showMessageDialog(null, "Error al actualizar  Stock");
                        }

                    } else {
                        JOptionPane.showMessageDialog(null, "La cantidad no puede ser cero ni neggativa");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "En la cantidad no se admiten caracteres no mumericos");
                }

            } else {
                JOptionPane.showMessageDialog(null, "Ingrese una Nueva Cantidad para sumar stockproducot ");
            }

        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un Producto");
        }


    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JComboBox<String> jComboBox_producto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel_Wallpaper;
    private javax.swing.JTextField txt_cantidadActual;
    private javax.swing.JTextField txt_cantidadNueva;
    // End of variables declaration//GEN-END:variables

    //metodo para cargar los productos
    private void CargarComboProductos() {

        Connection cn = Conexion.conectar();
        String sql = "SELECT nombre FROM tb_producto";
        Statement st;
        try {
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            jComboBox_producto.removeAllItems();
            jComboBox_producto.addItem("Seleccione Producto");
            while (rs.next()) {
                jComboBox_producto.addItem(rs.getString("nombre"));
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al cargar los productos" + e);
        }

    }

    //Metodo para seleccionar stock  del producto seleccionado
    private void MostrarStock() {
        try {
            Connection cn = Conexion.conectar();
            String sql = "select * from tb_producto WHERE nombre = '" + this.jComboBox_producto.getSelectedItem() + "'";

            Statement st;
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                idProducto = rs.getInt("idProducto");
                cantidad = rs.getInt("cantidad");
                txt_cantidadActual.setText(String.valueOf(cantidad));

            } else {
                txt_cantidadActual.setText("");
            }

        } catch (SQLException e) {
            System.out.println("Error al obtener Stock del producto en:" + e);
        }

    }

    /**
     * Metodo de validacion de caracteres no nuericos
     *
     */
    private boolean validar(String valor) {

        int num;

        try {
            num = Integer.parseInt(valor);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }

    }

}
