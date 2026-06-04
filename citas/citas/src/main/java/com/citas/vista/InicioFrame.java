package com.citas.vista;

import com.citas.util.Estilos;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Font;

public class InicioFrame extends JFrame {
    public InicioFrame() {
        setTitle("citas - Sistema de Gestión de Citas Médicas");
        setSize(900, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Estilos.FONDO);

        add(Estilos.crearEncabezado("Citas", "Sistema de gestión de citas médicas para clínica y pacientes"), BorderLayout.NORTH);
        add(crearCentro(), BorderLayout.CENTER);
    }

    private JPanel crearCentro() {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setOpaque(false);
        contenedor.setBorder(BorderFactory.createEmptyBorder(34, 48, 48, 48));

        JLabel titulo = new JLabel("Seleccione el módulo de trabajo", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(Estilos.TEXTO);
        contenedor.add(titulo, BorderLayout.NORTH);

        JPanel tarjetas = new JPanel(new GridLayout(1, 2, 28, 0));
        tarjetas.setOpaque(false);
        tarjetas.setBorder(BorderFactory.createEmptyBorder(36, 0, 0, 0));

        tarjetas.add(crearTarjeta(
                "Clínica / Hospital",
                "Registrar doctores, especialidades, pacientes y programar citas automáticas.",
                "Entrar al panel de clínica",
                true
        ));

        tarjetas.add(crearTarjeta(
                "Portal del Paciente",
                "Registrar datos personales, síntomas y consultar la cita médica asignada.",
                "Entrar como paciente",
                false
        ));

        contenedor.add(tarjetas, BorderLayout.CENTER);
        return contenedor;
    }

    private JPanel crearTarjeta(String titulo, String descripcion, String textoBoton, boolean clinica) {
        JPanel panel = Estilos.tarjeta();
        panel.setLayout(new BorderLayout(0, 18));
        panel.setPreferredSize(new Dimension(340, 260));

        JLabel icono = new JLabel(clinica ? "✚" : "●", JLabel.CENTER);
        icono.setFont(new Font("Segoe UI", Font.BOLD, 56));
        icono.setForeground(clinica ? Estilos.AZUL : Estilos.TURQUESA);
        panel.add(icono, BorderLayout.NORTH);

        JPanel textos = new JPanel(new GridLayout(2, 1, 0, 10));
        textos.setOpaque(false);

        JLabel lblTitulo = new JLabel(titulo, JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Estilos.TEXTO);

        JLabel lblDescripcion = new JLabel("<html><div style='text-align:center;'>" + descripcion + "</div></html>", JLabel.CENTER);
        lblDescripcion.setFont(Estilos.NORMAL);
        lblDescripcion.setForeground(Estilos.TEXTO_SUAVE);

        textos.add(lblTitulo);
        textos.add(lblDescripcion);
        panel.add(textos, BorderLayout.CENTER);

        JButton boton = clinica ? Estilos.botonPrincipal(textoBoton) : Estilos.botonVerde(textoBoton);
        boton.addActionListener(e -> {
            if (clinica) {
                new ClinicaFrame().setVisible(true);
            } else {
                new PacienteFrame().setVisible(true);
            }
        });
        panel.add(boton, BorderLayout.SOUTH);

        return panel;
    }
}
