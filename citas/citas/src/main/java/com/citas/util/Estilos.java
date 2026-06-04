package com.citas.util;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

public class Estilos {

    public static final Color AZUL_OSCURO = new Color(0, 78, 146);
    public static final Color AZUL = new Color(0, 116, 217);
    public static final Color TURQUESA = new Color(0, 151, 167);
    public static final Color VERDE = new Color(34, 153, 84);
    public static final Color MORADO = new Color(125, 60, 152);
    public static final Color FONDO = new Color(244, 248, 251);
    public static final Color TARJETA = Color.WHITE;
    public static final Color TEXTO = new Color(31, 41, 55);
    public static final Color TEXTO_SUAVE = new Color(90, 99, 120);
    public static final Color BORDE = new Color(218, 226, 234);

    public static final Font TITULO = new Font("Segoe UI", Font.BOLD, 26);
    public static final Font SUBTITULO = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font NORMAL = new Font("Segoe UI", Font.PLAIN, 14);
    public static final Font NEGRITA = new Font("Segoe UI", Font.BOLD, 14);

    private Estilos() {
    }

    public static JPanel crearEncabezado(String titulo, String subtitulo) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(AZUL_OSCURO);
        panel.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(TITULO);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblSubtitulo = new JLabel(subtitulo);
        lblSubtitulo.setFont(SUBTITULO);
        lblSubtitulo.setForeground(new Color(220, 239, 255));

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 4));
        textos.setOpaque(false);
        textos.add(lblTitulo);
        textos.add(lblSubtitulo);

        panel.add(textos, BorderLayout.WEST);

        return panel;
    }

    public static JPanel tarjeta() {
        JPanel panel = new JPanel();
        panel.setBackground(TARJETA);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)
        ));
        return panel;
    }

    public static JLabel tituloSeccion(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Segoe UI", Font.BOLD, 17));
        label.setForeground(AZUL_OSCURO);
        return label;
    }

    public static JLabel label(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(NEGRITA);
        label.setForeground(TEXTO);
        return label;
    }

    public static JTextField campo() {
        JTextField campo = new JTextField();
        campo.setFont(NORMAL);
        campo.setForeground(TEXTO);
        campo.setBackground(Color.WHITE);
        campo.setCaretColor(TEXTO);
        campo.setPreferredSize(new Dimension(180, 36));
        campo.setBorder(bordeCampo());
        return campo;
    }

    public static JTextArea area() {
        JTextArea area = new JTextArea(4, 20);
        area.setFont(NORMAL);
        area.setForeground(TEXTO);
        area.setBackground(Color.WHITE);
        area.setCaretColor(TEXTO);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(bordeCampo());
        return area;
    }

    public static JComboBox combo() {
        JComboBox combo = new JComboBox();
        combo.setFont(NORMAL);
        combo.setForeground(TEXTO);
        combo.setBackground(Color.WHITE);
        combo.setPreferredSize(new Dimension(180, 36));
        return combo;
    }

    private static void prepararBoton(JButton boton, Color fondo, Color texto, Border borde) {
        boton.setUI(new BasicButtonUI());
        boton.setFont(NEGRITA);
        boton.setForeground(texto);
        boton.setBackground(fondo);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setFocusPainted(false);
        boton.setBorderPainted(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.setBorder(borde);
    }

    public static JButton botonPrincipal(String texto) {
        JButton boton = new JButton(texto);
        prepararBoton(
                boton,
                AZUL,
                Color.WHITE,
                BorderFactory.createEmptyBorder(10, 18, 10, 18)
        );
        return boton;
    }

    public static JButton botonVerde(String texto) {
        JButton boton = new JButton(texto);
        prepararBoton(
                boton,
                VERDE,
                Color.WHITE,
                BorderFactory.createEmptyBorder(10, 18, 10, 18)
        );
        return boton;
    }

    public static JButton botonSecundario(String texto) {
        JButton boton = new JButton(texto);
        prepararBoton(
                boton,
                Color.WHITE,
                TEXTO,
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDE),
                        BorderFactory.createEmptyBorder(9, 18, 9, 18)
                )
        );
        return boton;
    }

    public static JButton botonMenu(String texto) {
        JButton boton = new JButton(texto);
        boton.setHorizontalAlignment(JButton.LEFT);

        prepararBoton(
                boton,
                new Color(0, 91, 125),
                Color.WHITE,
                BorderFactory.createEmptyBorder(13, 18, 13, 18)
        );

        return boton;
    }

    public static void aplicarEstiloTabla(JTable tabla) {
        tabla.setFont(NORMAL);
        tabla.setRowHeight(32);
        tabla.setForeground(TEXTO);
        tabla.setBackground(Color.WHITE);
        tabla.setGridColor(new Color(230, 235, 240));
        tabla.setSelectionBackground(new Color(210, 234, 255));
        tabla.setSelectionForeground(TEXTO);
        tabla.setShowVerticalLines(true);
        tabla.setShowHorizontalLines(true);
        tabla.setAutoCreateRowSorter(true);

        JTableHeader header = tabla.getTableHeader();
        header.setBackground(AZUL_OSCURO);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD, 14));
        header.setPreferredSize(new Dimension(header.getWidth(), 36));
        header.setOpaque(true);
        header.setReorderingAllowed(false);

        DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer();
        headerRenderer.setOpaque(true);
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        headerRenderer.setBackground(AZUL_OSCURO);
        headerRenderer.setForeground(Color.WHITE);
        headerRenderer.setFont(new Font("Segoe UI", Font.BOLD, 14));

        header.setDefaultRenderer(headerRenderer);

        for (int i = 0; i < tabla.getColumnModel().getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setHeaderRenderer(headerRenderer);
        }

        DefaultTableCellRenderer center = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table,
                    Object value,
                    boolean isSelected,
                    boolean hasFocus,
                    int row,
                    int column
            ) {
                Component c = super.getTableCellRendererComponent(
                        table,
                        value,
                        isSelected,
                        hasFocus,
                        row,
                        column
                );

                if (!isSelected) {
                    if (row % 2 == 0) {
                        c.setBackground(Color.WHITE);
                    } else {
                        c.setBackground(new Color(247, 250, 252));
                    }

                    c.setForeground(TEXTO);
                }

                setHorizontalAlignment(JLabel.CENTER);
                return c;
            }
        };

        for (int i = 0; i < tabla.getColumnModel().getColumnCount(); i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(center);
        }
    }

    public static JScrollPane scrollTabla(JTable tabla) {
        aplicarEstiloTabla(tabla);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(BORDE));
        scroll.getViewport().setBackground(Color.WHITE);

        return scroll;
    }

    public static Border bordeCampo() {
        return BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(196, 205, 216)),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)
        );
    }
}