package controlador;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.PdfWriter;
import java.sql.Connection;
import conexion.Conexion;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import java.awt.Desktop;
import vista.JInternalFrameFacturacion;

public class VentaPDF {

    private String nombreCliente;
    private String cedulaCliente;
    private String telefonoCliente;
    private String direccionCliente;

    private String fechaActual = "";
    private String nombreAtchivoPDFVenta = "";

    //Metodo para tener datos del cliente
    public void DatosCliente(int idCliente) {

        Connection cn = Conexion.conectar();
        String sql = "select * from  tb_cliente where IdCliente = '" + idCliente + "'";
        Statement st;
        try {

            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                nombreCliente = rs.getString("nombre") + " " + rs.getString("apellido");
                cedulaCliente = rs.getString("cedula");
                telefonoCliente = rs.getString("telefono");
                direccionCliente = rs.getString("direccion");
            }
            cn.close();
        } catch (SQLException e) {
            System.out.println("Error al obtener datos del cliente" + e);
        }
    }

    //Método para generar factura 
    public void generarFacturaPDF() {
        try {

            //cargar la fecha actual
            Date date = new Date();
            fechaActual = new SimpleDateFormat("yyyy-MM-dd").format(date);
            //Cambiar formato de la fecha
            String fechaNueva = "";
            for (int i = 0; i < fechaActual.length(); i++) {
                if (fechaActual.charAt(i) == '/') {
                    fechaNueva = fechaActual.replace("/", "/");
                }
            }
            nombreAtchivoPDFVenta = "venta_" + nombreCliente + " " + fechaNueva + ".pdf";
            FileOutputStream archivo;
            File file = new File("src/pdf/" + nombreAtchivoPDFVenta);
            archivo = new FileOutputStream(file);

            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();

            Image img = Image.getInstance("src/img/venta.png");
            Paragraph fecha = new Paragraph();
            doc.open();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLUE);
            fecha.add(Chunk.NEWLINE); //Agregar nueva linea

            PdfPTable Encabezado = new PdfPTable(4);
            Encabezado.setWidthPercentage(100);
            Encabezado.getDefaultCell().setBorder(0);// QUITAR EL BORDE DE LA TABLA     

            //tamaño de las celdas 
            float[] columnaEncabezado = new float[]{20f, 30f, 70f, 40f};
            Encabezado.setWidths(columnaEncabezado);
            Encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);
            //Agregar celdas
            Encabezado.addCell(img);
            String NIT = "980034432-12";
            String nombre = "Conrado Valencia";
            String telefono = "6042564838";
            String direccion = "calle 20# 12 - 67";
            String razon = "Diseño corporation";

            Encabezado.addCell("");//celda vacia
            Encabezado.addCell("NIT:" + NIT + "\nNOMBRE:" + nombre + "\nTELEFFONO:" + telefono + "\nDIRECIION:" + direccion + "\nRAZON:" + razon);
            Encabezado.addCell(fecha);
            doc.add(Encabezado);

            //cuerpo 
            Paragraph cliente = new Paragraph();
            cliente.add(Chunk.NEWLINE);//NUEVA LINEA
            cliente.add("Datos del cliente: " + "\n\n");
            doc.add(cliente);

            //datos del cliente 
            PdfPTable tablaCliente = new PdfPTable(4);
            tablaCliente.setWidthPercentage(100);
            tablaCliente.getDefaultCell().setBorder(0);

            //TAMÑÑO DE LAS CELDAS
            float[] columnaCliente = new float[]{25f, 45f, 30f, 40f};
            tablaCliente.setWidths(columnaCliente);
            tablaCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell cliente1 = new PdfPCell(new Phrase("Cedula/NIT:", negrita));
            PdfPCell cliente2 = new PdfPCell(new Phrase("Nombre:", negrita));
            PdfPCell cliente3 = new PdfPCell(new Phrase("Telefono:", negrita));
            PdfPCell cliente4 = new PdfPCell(new Phrase("Direccion:", negrita));

            //Quitar los bores   
            cliente1.setBorder(0);
            cliente2.setBorder(0);
            cliente3.setBorder(0);
            cliente4.setBorder(0);
            //agg celda  a la  tabla
            tablaCliente.addCell(cliente1);
            tablaCliente.addCell(cliente2);
            tablaCliente.addCell(cliente3);
            tablaCliente.addCell(cliente4);
            tablaCliente.addCell(cedulaCliente);
            tablaCliente.addCell(nombreCliente);
            tablaCliente.addCell(telefonoCliente);
            tablaCliente.addCell(direccionCliente);
            //agregar al documeto
            doc.add(tablaCliente);

            // espacio en blanco 
            Paragraph espacio = new Paragraph();
            espacio.add(Chunk.NEWLINE);
            espacio.setAlignment(Element.ALIGN_CENTER);
            doc.add(espacio);

            //Agregar los productos 
            PdfPTable tableProducto = new PdfPTable(4);
            tableProducto.setWidthPercentage(100);
            tableProducto.getDefaultCell().setBorder(0);

            //tamaño de celda 
            float[] columnaProducto = new float[]{25f, 45f, 30f, 40f};
            tableProducto.setWidths(columnaProducto);
            tableProducto.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell producto1 = new PdfPCell(new Phrase("Cantidad ", negrita));
            PdfPCell producto2 = new PdfPCell(new Phrase("Descripcion ", negrita));
            PdfPCell producto3 = new PdfPCell(new Phrase("Precio unitario ", negrita));
            PdfPCell producto4 = new PdfPCell(new Phrase("Precio Total ", negrita));

            //agregar color del encabezado del producto 
            producto1.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto2.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto3.setBackgroundColor(BaseColor.LIGHT_GRAY);
            producto4.setBackgroundColor(BaseColor.LIGHT_GRAY);

            //agregar celda a la tabla
            tableProducto.addCell(producto1);
            tableProducto.addCell(producto2);
            tableProducto.addCell(producto3);
            tableProducto.addCell(producto4);
            for (int i = 0; i < JInternalFrameFacturacion.jTable_productos.getRowCount(); i++) {
                String producto = JInternalFrameFacturacion.jTable_productos.getValueAt(i, 1).toString();
                String cantidad = JInternalFrameFacturacion.jTable_productos.getValueAt(i, 2).toString();
                String precio = JInternalFrameFacturacion.jTable_productos.getValueAt(i, 3).toString();
                String totalPagar = JInternalFrameFacturacion.jTable_productos.getValueAt(i, 7).toString();

                tableProducto.addCell(producto);
                tableProducto.addCell(cantidad);
                tableProducto.addCell(precio);
                tableProducto.addCell(totalPagar);
            }
            //agregar al documeto 
            doc.add(tableProducto);

            //total apaga   
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("TotalPagar" + JInternalFrameFacturacion.txt_totalPagar.getText());
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);

            //firma
            Paragraph firma = new Paragraph();
            firma.add(Chunk.NEWLINE);
            firma.add("Cancelacion y firma\n\n");
            firma.add("___________________________");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);
            
            
            
            //mensaje 
            Paragraph mensaje = new Paragraph();
            mensaje.add(Chunk.NEWLINE);
            mensaje.add("Gracias por su compra");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(mensaje);
            
            
            //cerrar el documento  y el archivo
            doc.close();
            archivo.close();
            
            //abrir el documento  al ser  generado automaticamente
            Desktop.getDesktop().open(file);

        } catch (DocumentException | IOException e) {
            System.out.println("Error en: " + e);
        }

    }

}
