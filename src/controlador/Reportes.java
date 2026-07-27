package controlador;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import conexion.Conexion;
import java.awt.Font;
import com.itextpdf.text.Image;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.awt.Desktop;

public class Reportes {

    /**
     * *********************************************************************
     * Método para creaar reporte de los clientes registrados en el sistema
     * ********************************************************************
     */
    public void ReportesClientes() {
        Document documento = new Document();
        try {
            String rutaImagen = "src/img/header1.jpg";
            File imagenFile = new File(rutaImagen);
            if (!imagenFile.exists()) {
                JOptionPane.showMessageDialog(null, "La imagen no se encuentra en: " + rutaImagen);
                return;
            }

            Image header = Image.getInstance(rutaImagen);
            header.scaleToFit(650, 1000);
            header.setAlignment(Chunk.ALIGN_CENTER);

            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte Creado por \nConrado Valencia © Programador\n\n ");
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte de Clientes\n\n");

            String rutaPdf = System.getProperty("user.home") + "/Desktop/Reporte_Clientes.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaPdf));

            documento.open();
            documento.add(header);
            documento.add(parrafo);

            PdfPTable tabla = new PdfPTable(5);
            tabla.addCell("Código");
            tabla.addCell("Nombre");
            tabla.addCell("Cédula");
            tabla.addCell("Teléfono");
            tabla.addCell("Dirección");

            try {
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT IdCliente, CONCAT(nombre, ' ', apellido) AS nombre, cedula, telefono, direccion FROM tb_cliente"
                );
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

            } catch (SQLException e) {
                System.out.println("Error 4 en: " + e);
            }

            documento.add(tabla);
            documento.close();

            JOptionPane.showMessageDialog(null, "Reporte creado con éxito en: " + rutaPdf);
            try {
                File file = new File(rutaPdf);
                if (file.exists()) {
                    Desktop.getDesktop().open(file);
                }
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e);
            }

        } catch (DocumentException e) {
            System.out.println("Error 1 en: " + e);
        } catch (FileNotFoundException ex) {
            System.out.println("Error 2 en: " + ex);
        } catch (IOException ex) {
            System.out.println("Error 3 en: " + ex);
        }
    }

    /**
     * *********************************************************************
     * Método para creaar reporte de los Productos registrados en el sistema
     * ********************************************************************
     */
    public void ReportesProductos() {
        Document documento = new Document();
        try {
            // Asegúrate de que la ruta de la imagen sea correcta
            String rutaImagen = "src/img/header1.jpg"; // Verifica el formato correcto
            File imagenFile = new File(rutaImagen);

            if (!imagenFile.exists()) {
                JOptionPane.showMessageDialog(null, "La imagen no se encuentra en: " + rutaImagen);
                return; // Cancela la creación del PDF si no se encuentra la imagen
            }

            Image header = Image.getInstance(rutaImagen);
            header.scaleToFit(650, 1000);
            header.setAlignment(Chunk.ALIGN_CENTER);

            // Formato de texto para el PDF
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte Creado por \nConrado Valencia © Programador\n\n ");
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte  de Productos\n\n");

            String rutaPdf = System.getProperty("user.home") + "/Desktop/Reporte_Productos.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaPdf));

            documento.open();

            // Agregamos los elementos al PDF
            documento.add(header);
            documento.add(parrafo);

            // Definir anchos de las columnas
            float[] columnsWidths = {3, 5, 4, 5, 7, 5, 6};
            PdfPTable tabla = new PdfPTable(columnsWidths);
            tabla.addCell("Codigo");
            tabla.addCell("Nombre");
            tabla.addCell("Cant.");
            tabla.addCell("Precio");
            tabla.addCell("Descripcion");
            tabla.addCell("Por. iva");
            tabla.addCell("Categoria");

            // Consultar la base de datos
            try {
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "SELECT p.IdProducto, p.nombre, p.cantidad, p.precio, p.descripcion, p.porcentajeIVA, c.descripcion as categoria "
                        + "FROM tb_producto as p "
                        + "JOIN tb_categoria as c ON p.idcategoria = c.IdCategoria;");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                    tabla.addCell(rs.getString(6));
                    tabla.addCell(rs.getString(7));
                }

            } catch (SQLException e) {
                System.out.println("Error 4 en: " + e);
            }

            // Agregar la tabla al documento
            documento.add(tabla);

            // Cerrar el documento
            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado con éxito en: " + rutaPdf);
            try {
                File file = new File(rutaPdf);
                if (file.exists()) {
                    Desktop.getDesktop().open(file);
                }
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e);
            }

        } catch (DocumentException e) {
            System.out.println("Error 1 en: " + e);
        } catch (FileNotFoundException ex) {
            System.out.println("Error 2 en: " + ex);
        } catch (IOException ex) {
            System.out.println("Error 3 en: " + ex);
        }
    }

    /**
     * *********************************************************************
     * Método para creaar reporte de los Cateorias registrados en el sistema
     * ********************************************************************
     */
    public void ReportesCategorias() {
        Document documento = new Document();
        try {
            // Asegúrate de que la ruta de la imagen sea correcta
            String rutaImagen = "src/img/header1.jpg"; // Verifica el formato correcto
            File imagenFile = new File(rutaImagen);

            if (!imagenFile.exists()) {
                JOptionPane.showMessageDialog(null, "La imagen no se encuentra en: " + rutaImagen);
                return; // Cancela la creación del PDF si no se encuentra la imagen
            }

            Image header = Image.getInstance(rutaImagen);
            header.scaleToFit(650, 1000);
            header.setAlignment(Chunk.ALIGN_CENTER);

            // Formato de texto para el PDF
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte Creado por \nConrado Valencia © Programador\n\n ");
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte  de Categorias\n\n");

            String rutaPdf = System.getProperty("user.home") + "/Desktop/Reporte_Categorias.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaPdf));

            documento.open();

            // Agregamos los elementos al PDF
            documento.add(header);
            documento.add(parrafo);

            // Definir anchos de las columnas
            float[] columnsWidths = {3, 5, 4, 5, 7, 5, 6};
            PdfPTable tabla = new PdfPTable(columnsWidths);
            tabla.addCell("Codigo");
            tabla.addCell("Descripcion");
            tabla.addCell("Estado");

            // Consultar la base de datos
            try {
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "select * from tb_categoria");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));

                }

            } catch (SQLException e) {
                System.out.println("Error 4 en: " + e);
            }

            // Agregar la tabla al documento
            documento.add(tabla);

            // Cerrar el documento
            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado con éxito en: " + rutaPdf);
            try {
                File file = new File(rutaPdf);
                if (file.exists()) {
                    Desktop.getDesktop().open(file);
                }
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e);
            }

        } catch (DocumentException e) {
            System.out.println("Error 1 en: " + e);
        } catch (FileNotFoundException ex) {
            System.out.println("Error 2 en: " + ex);
        } catch (IOException ex) {
            System.out.println("Error 3 en: " + ex);
        }
    }

    /**
     * *********************************************************************
     * Método para creaar reporte de los ventas registrados en el sistema
     * ********************************************************************
     */
    public void ReportesVentas() {
        Document documento = new Document();
        try {
            // Asegúrate de que la ruta de la imagen sea correcta
            String rutaImagen = "src/img/header1.jpg"; // Verifica el formato correcto
            File imagenFile = new File(rutaImagen);

            if (!imagenFile.exists()) {
                JOptionPane.showMessageDialog(null, "La imagen no se encuentra en: " + rutaImagen);
                return; // Cancela la creación del PDF si no se encuentra la imagen
            }

            Image header = Image.getInstance(rutaImagen);
            header.scaleToFit(650, 1000);
            header.setAlignment(Chunk.ALIGN_CENTER);

            // Formato de texto para el PDF
            Paragraph parrafo = new Paragraph();
            parrafo.setAlignment(Paragraph.ALIGN_CENTER);
            parrafo.add("Reporte Creado por \nConrado Valencia © Programador\n\n ");
            parrafo.setFont(FontFactory.getFont("Tahoma", 18, Font.BOLD, BaseColor.DARK_GRAY));
            parrafo.add("Reporte  de ventas\n\n");

            String rutaPdf = System.getProperty("user.home") + "/Desktop/Reporte_Ventas.pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaPdf));

            documento.open();

            // Agregamos los elementos al PDF
            documento.add(header);
            documento.add(parrafo);

            // Definir anchos de las columnas
            float[] columnsWidths = {3, 9, 4, 5, 3};
            PdfPTable tabla = new PdfPTable(columnsWidths);
            tabla.addCell("Codigo");
            tabla.addCell("Cliente");
            tabla.addCell("Total Pagar");
            tabla.addCell("Fecha Venta");
            tabla.addCell("Esttado");

            // Consultar la base de datos
            try {
                Connection cn = Conexion.conectar();
                PreparedStatement pst = cn.prepareStatement(
                        "select cv. IdCabeceraVenta  as id, concat(c.nombre, '  ', c.apellido ) as cliente, cv.valorPagar as  total, cv.fechaVenta as fecha, cv.estado \n"
                        + "from tb_cabecera_de_venta as  cv , tb_cliente as c\n"
                        + "where cv.idCliente =c.IdCliente;");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString(1));
                    tabla.addCell(rs.getString(2));
                    tabla.addCell(rs.getString(3));
                    tabla.addCell(rs.getString(4));
                    tabla.addCell(rs.getString(5));
                }

            } catch (SQLException e) {
                System.out.println("Error 4 en: " + e);
            }

            // Agregar la tabla al documento
            documento.add(tabla);

            // Cerrar el documento
            documento.close();
            JOptionPane.showMessageDialog(null, "Reporte creado con éxito en: " + rutaPdf);
            try {
                File file = new File(rutaPdf);
                if (file.exists()) {
                    Desktop.getDesktop().open(file);
                }
            } catch (IOException e) {
                System.out.println("No se pudo abrir el archivo: " + e);
            }

        } catch (DocumentException e) {
            System.out.println("Error 1 en: " + e);
        } catch (FileNotFoundException ex) {
            System.out.println("Error 2 en: " + ex);
        } catch (IOException ex) {
            System.out.println("Error 3 en: " + ex);
        }

    }
}
