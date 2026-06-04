package com.citas.util;

import javax.swing.JTextField;
import java.time.LocalDate;
import java.time.LocalTime;

public class Validaciones {
    private Validaciones() {
    }

    public static boolean estaVacio(JTextField campo) {
        return campo.getText() == null || campo.getText().trim().isEmpty();
    }

    public static int entero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public static LocalDate fecha(String texto) {
        try {
            return LocalDate.parse(texto.trim());
        } catch (Exception e) {
            return null;
        }
    }

    public static LocalTime hora(String texto) {
        try {
            return LocalTime.parse(texto.trim());
        } catch (Exception e) {
            return null;
        }
    }
}
