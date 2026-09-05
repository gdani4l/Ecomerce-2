package com.ecomerce.backend_ecomerce.application.services.boleta;

import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;

@Service
public class BoletaPdfService {

    private static final DeviceRgb AZUL = new DeviceRgb(13, 60, 120);
    private static final DeviceRgb GRIS_SUAVE = new DeviceRgb(240, 242, 245);
    private static final DeviceRgb GRIS_BORDE = new DeviceRgb(200, 205, 210);

    public byte[] generar(BoletaData data) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);
        Document doc = new Document(pdf, PageSize.A4);
        doc.setMargins(36, 36, 36, 36);

        doc.add(construirEncabezado(data));
        doc.add(new Paragraph("\n").setMarginBottom(2));
        doc.add(construirDatosCliente(data));
        doc.add(new Paragraph("\n").setMarginBottom(2));
        doc.add(construirTablaItems(data));
        doc.add(construirTotales(data));
        doc.add(construirLetras(data));
        doc.add(construirPie(data));

        doc.close();
        return baos.toByteArray();
    }

    private Table construirEncabezado(BoletaData data) {
        Table tabla = new Table(UnitValue.createPercentArray(new float[]{60, 40}))
                .setWidth(UnitValue.createPercentValue(100));

        Cell emisor = new Cell().setBorder(Border.NO_BORDER);
        emisor.add(new Paragraph(data.razonSocialEmisor)
                .setBold().setFontSize(15).setFontColor(AZUL).setMarginBottom(2));
        emisor.add(new Paragraph(data.direccionEmisor)
                .setFontSize(9).setFontColor(ColorConstants.DARK_GRAY).setMarginBottom(1));
        emisor.add(new Paragraph("Central: (01) 555-1234  |  ventas@eshop.com.pe")
                .setFontSize(9).setFontColor(ColorConstants.DARK_GRAY));

        Cell recuadro = new Cell().setBorder(new SolidBorder(AZUL, 1.5f))
                .setPadding(10).setTextAlignment(TextAlignment.CENTER);
        recuadro.add(new Paragraph("R.U.C. " + data.rucEmisor)
                .setBold().setFontSize(12).setMarginBottom(4));
        recuadro.add(new Paragraph("BOLETA DE VENTA\nELECTRÓNICA")
                .setBold().setFontSize(11).setFontColor(AZUL).setMarginBottom(4));
        recuadro.add(new Paragraph(data.serieCorrelativo)
                .setBold().setFontSize(12));

        tabla.addCell(emisor);
        tabla.addCell(recuadro);
        return tabla;
    }

    private Table construirDatosCliente(BoletaData data) {
        Table tabla = new Table(UnitValue.createPercentArray(new float[]{100}))
                .setWidth(UnitValue.createPercentValue(100));

        Cell celda = new Cell().setBackgroundColor(GRIS_SUAVE)
                .setBorder(new SolidBorder(GRIS_BORDE, 0.5f)).setPadding(10);

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        celda.add(filaDato("Señor(es):", data.nombreCliente));
        celda.add(filaDato(data.tipoDocCliente + ":", data.docCliente != null ? data.docCliente : "-"));
        celda.add(filaDato("Fecha de Emisión:", data.fechaEmision.format(fmt)));
        celda.add(filaDato("Moneda:", "SOLES (PEN)"));
        if (data.metodoPago != null) {
            celda.add(filaDato("Forma de Pago:", data.metodoPago));
        }
        if (data.nombreTienda != null) {
            celda.add(filaDato("Tienda:", data.nombreTienda));
        }

        tabla.addCell(celda);
        return tabla;
    }

    private Paragraph filaDato(String etiqueta, String valor) {
        Paragraph p = new Paragraph().setFontSize(10).setMarginBottom(2);
        p.add(new Text(etiqueta + " ").setBold());
        p.add(new Text(valor != null ? valor : "-"));
        return p;
    }

    private Table construirTablaItems(BoletaData data) {
        Table tabla = new Table(UnitValue.createPercentArray(new float[]{12, 50, 19, 19}))
                .setWidth(UnitValue.createPercentValue(100));

        tabla.addHeaderCell(celdaCabecera("CANT."));
        tabla.addHeaderCell(celdaCabecera("DESCRIPCIÓN"));
        tabla.addHeaderCell(celdaCabecera("P. UNIT."));
        tabla.addHeaderCell(celdaCabecera("IMPORTE"));

        boolean alterna = false;
        for (BoletaData.Linea linea : data.lineas) {
            DeviceRgb fondo = alterna ? GRIS_SUAVE : new DeviceRgb(255, 255, 255);
            tabla.addCell(celdaItem(String.valueOf(linea.cantidad), TextAlignment.CENTER, fondo));
            tabla.addCell(celdaItem(linea.descripcion, TextAlignment.LEFT, fondo));
            tabla.addCell(celdaItem("S/ " + format(linea.precioUnitario), TextAlignment.RIGHT, fondo));
            tabla.addCell(celdaItem("S/ " + format(linea.importe), TextAlignment.RIGHT, fondo));
            alterna = !alterna;
        }

        return tabla;
    }

    private Cell celdaCabecera(String texto) {
        return new Cell()
                .add(new Paragraph(texto).setBold().setFontSize(9).setFontColor(ColorConstants.WHITE))
                .setBackgroundColor(AZUL)
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(6)
                .setBorder(Border.NO_BORDER);
    }

    private Cell celdaItem(String texto, TextAlignment alineacion, DeviceRgb fondo) {
        return new Cell()
                .add(new Paragraph(texto).setFontSize(9.5f))
                .setTextAlignment(alineacion)
                .setBackgroundColor(fondo)
                .setPadding(6)
                .setBorder(new SolidBorder(GRIS_BORDE, 0.5f));
    }

    private Table construirTotales(BoletaData data) {
        Table tabla = new Table(UnitValue.createPercentArray(new float[]{60, 20, 20}))
                .setWidth(UnitValue.createPercentValue(100))
                .setMarginTop(8);

        tabla.addCell(new Cell(3, 1).setBorder(Border.NO_BORDER));

        tabla.addCell(filaTotal("Op. Gravada:", "S/ " + format(data.opGravada), false));
        tabla.addCell(filaTotal("I.G.V. (18%):", "S/ " + format(data.igv), false));
        tabla.addCell(filaTotal("IMPORTE TOTAL:", "S/ " + format(data.total), true));

        return tabla;
    }

    private Cell filaTotal(String etiqueta, String valor, boolean destacado) {
        Cell celda = new Cell(1, 2).setBorder(Border.NO_BORDER).setPadding(0);
        Table interna = new Table(UnitValue.createPercentArray(new float[]{55, 45}))
                .setWidth(UnitValue.createPercentValue(100));

        Cell etq = new Cell().add(new Paragraph(etiqueta).setBold()
                .setFontSize(destacado ? 11 : 10))
                .setTextAlignment(TextAlignment.RIGHT)
                .setBorder(Border.NO_BORDER)
                .setPadding(4);

        Cell val = new Cell().add(new Paragraph(valor).setBold()
                .setFontSize(destacado ? 11 : 10)
                .setFontColor(destacado ? ColorConstants.WHITE : ColorConstants.BLACK))
                .setTextAlignment(TextAlignment.RIGHT)
                .setBackgroundColor(destacado ? AZUL : new DeviceRgb(255, 255, 255))
                .setBorder(destacado ? Border.NO_BORDER : new SolidBorder(GRIS_BORDE, 0.5f))
                .setPadding(4);

        interna.addCell(etq);
        interna.addCell(val);
        celda.add(interna);
        return celda;
    }

    private Paragraph construirLetras(BoletaData data) {
        return new Paragraph(data.totalEnLetras)
                .setBold().setFontSize(9.5f).setMarginTop(10)
                .setBackgroundColor(GRIS_SUAVE).setPadding(6)
                .setBorder(new SolidBorder(GRIS_BORDE, 0.5f));
    }

    private Paragraph construirPie(BoletaData data) {
        Paragraph p = new Paragraph().setMarginTop(20).setFontSize(8)
                .setFontColor(ColorConstants.GRAY).setTextAlignment(TextAlignment.CENTER);
        p.add("Representación impresa de la BOLETA DE VENTA ELECTRÓNICA.\n");
        p.add("Consulte su documento en el portal de SUNAT: www.sunat.gob.pe\n");
        p.add("Bienes transferidos en la Amazonía para ser consumidos en la misma: No aplica.\n");
        p.add("Gracias por su compra en E-SHOP Marketplace.");
        return p;
    }

    private String format(BigDecimal v) {
        if (v == null) return "0.00";
        return String.format("%,.2f", v);
    }
}
