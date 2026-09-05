package com.ecomerce.backend_ecomerce.application.services.boleta;

import java.math.BigDecimal;

public class NumeroALetras {

    private static final String[] UNIDADES = {
            "", "UNO", "DOS", "TRES", "CUATRO", "CINCO", "SEIS", "SIETE", "OCHO", "NUEVE",
            "DIEZ", "ONCE", "DOCE", "TRECE", "CATORCE", "QUINCE", "DIECISEIS", "DIECISIETE",
            "DIECIOCHO", "DIECINUEVE", "VEINTE"
    };

    private static final String[] DECENAS = {
            "", "", "VEINTI", "TREINTA", "CUARENTA", "CINCUENTA", "SESENTA", "SETENTA", "OCHENTA", "NOVENTA"
    };

    private static final String[] CENTENAS = {
            "", "CIENTO", "DOSCIENTOS", "TRESCIENTOS", "CUATROCIENTOS", "QUINIENTOS",
            "SEISCIENTOS", "SETECIENTOS", "OCHOCIENTOS", "NOVECIENTOS"
    };

    public static String convertir(BigDecimal monto) {
        long entero = monto.longValue();
        int centimos = monto.subtract(new BigDecimal(entero)).multiply(new BigDecimal(100)).intValue();

        String letras = convertirEntero(entero).trim();
        if (letras.isEmpty()) {
            letras = "CERO";
        }
        return "SON: " + letras + " CON " + String.format("%02d", centimos) + "/100 SOLES";
    }

    private static String convertirEntero(long numero) {
        if (numero == 0) return "";
        if (numero < 0) return "MENOS " + convertirEntero(-numero);

        StringBuilder sb = new StringBuilder();

        if (numero >= 1000000) {
            long millones = numero / 1000000;
            if (millones == 1) {
                sb.append("UN MILLON ");
            } else {
                sb.append(convertirEntero(millones)).append(" MILLONES ");
            }
            numero %= 1000000;
        }

        if (numero >= 1000) {
            long miles = numero / 1000;
            if (miles == 1) {
                sb.append("MIL ");
            } else {
                sb.append(convertirEntero(miles)).append(" MIL ");
            }
            numero %= 1000;
        }

        if (numero >= 100) {
            if (numero == 100) {
                sb.append("CIEN ");
                numero = 0;
            } else {
                sb.append(CENTENAS[(int) (numero / 100)]).append(" ");
                numero %= 100;
            }
        }

        if (numero > 20) {
            int decena = (int) (numero / 10);
            int unidad = (int) (numero % 10);
            if (decena == 2) {
                sb.append("VEINTI").append(UNIDADES[unidad].toLowerCase().isEmpty() ? "" : UNIDADES[unidad]);
            } else {
                sb.append(DECENAS[decena]);
                if (unidad > 0) {
                    sb.append(" Y ").append(UNIDADES[unidad]);
                }
            }
            sb.append(" ");
        } else if (numero > 0) {
            sb.append(UNIDADES[(int) numero]).append(" ");
        }

        return sb.toString();
    }
}
