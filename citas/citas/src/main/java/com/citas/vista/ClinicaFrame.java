package com.citas.vista;

import com.citas.dao.CitaDAO;
import com.citas.dao.DoctorDAO;
import com.citas.dao.EspecialidadDAO;
import com.citas.dao.PacienteDAO;
import com.citas.modelo.Cita;
import com.citas.modelo.Doctor;
import com.citas.modelo.Especialidad;
import com.citas.modelo.Paciente;
import com.citas.servicio.AsignadorCitasService;
import com.citas.util.Estilos;
import com.citas.util.Validaciones;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ClinicaFrame extends JFrame {
    private final EspecialidadDAO especialidadDAO = new EspecialidadDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final CitaDAO citaDAO = new CitaDAO();
    private final AsignadorCitasService asignador = new AsignadorCitasService();

    private CardLayout cardLayout;
    private JPanel tarjetas;

    private DefaultTableModel modeloDoctores;
    private DefaultTableModel modeloEspecialidades;
    private DefaultTableModel modeloPacientes;
    private DefaultTableModel modeloCitas;
    private JComboBox<Especialidad> comboEspecialidadDoctor;
    private JComboBox<Paciente> comboPacientesCita;

    public ClinicaFrame() {
        setTitle("citas - Panel de Clínica / Hospital");
        setSize(1220, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Estilos.FONDO);

        add(crearSidebar(), BorderLayout.WEST);
        add(Estilos.crearEncabezado("Panel de Clínica / Hospital", "Gestión de doctores, pacientes y citas automáticas"), BorderLayout.NORTH);
        add(crearTarjetas(), BorderLayout.CENTER);

        cargarTodo();
    }

    private JPanel crearSidebar() {
        JPanel menu = new JPanel(new BorderLayout());
        menu.setBackground(new Color(0, 73, 101));
        menu.setPreferredSize(new Dimension(230, 0));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 14, 20, 14));

        JLabel logo = new JLabel("CITAS", JLabel.CENTER);
        logo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        logo.setForeground(Color.WHITE);
        logo.setBorder(BorderFactory.createEmptyBorder(0, 0, 24, 0));
        menu.add(logo, BorderLayout.NORTH);

        JPanel botones = new JPanel(new GridLayout(7, 1, 0, 10));
        botones.setOpaque(false);
        agregarBotonMenu(botones, "Inicio", "inicio");
        agregarBotonMenu(botones, "Doctores", "doctores");
        agregarBotonMenu(botones, "Especialidades", "especialidades");
        agregarBotonMenu(botones, "Programar citas", "programar");
        agregarBotonMenu(botones, "Citas agendadas", "citas");
        agregarBotonMenu(botones, "Pacientes", "pacientes");
        agregarBotonMenu(botones, "Actualizar datos", "actualizar");
        menu.add(botones, BorderLayout.CENTER);

        JLabel usuario = new JLabel("<html><b>Usuario:</b> Administrador<br><span style='color:#b9d7e8;'>Rol: Clínica</span></html>");
        usuario.setFont(Estilos.NORMAL);
        usuario.setForeground(Color.WHITE);
        usuario.setBorder(BorderFactory.createEmptyBorder(20, 8, 0, 8));
        menu.add(usuario, BorderLayout.SOUTH);

        return menu;
    }

    private void agregarBotonMenu(JPanel panel, String texto, String tarjeta) {
        JButton boton = Estilos.botonMenu(texto);
        boton.addActionListener(e -> {
            if ("actualizar".equals(tarjeta)) {
                cargarTodo();
                JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.");
            } else {
                cardLayout.show(tarjetas, tarjeta);
            }
        });
        panel.add(boton);
    }

    private JPanel crearTarjetas() {
        cardLayout = new CardLayout();
        tarjetas = new JPanel(cardLayout);
        tarjetas.setBackground(Estilos.FONDO);
        tarjetas.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        tarjetas.add(crearPanelInicio(), "inicio");
        tarjetas.add(crearPanelDoctores(), "doctores");
        tarjetas.add(crearPanelEspecialidades(), "especialidades");
        tarjetas.add(crearPanelProgramar(), "programar");
        tarjetas.add(crearPanelCitas(), "citas");
        tarjetas.add(crearPanelPacientes(), "pacientes");
        return tarjetas;
    }

    private JPanel crearPanelInicio() {
        JPanel panel = new JPanel(new BorderLayout(0, 18));
        panel.setOpaque(false);

        JPanel resumen = new JPanel(new GridLayout(1, 4, 16, 0));
        resumen.setOpaque(false);
        resumen.add(crearTarjetaNumero("Doctores registrados", "0", Estilos.AZUL));
        resumen.add(crearTarjetaNumero("Citas hoy", "0", Estilos.TURQUESA));
        resumen.add(crearTarjetaNumero("Especialidades", "0", Estilos.MORADO));
        resumen.add(crearTarjetaNumero("Pacientes", "0", Estilos.VERDE));
        resumen.setName("resumen");
        panel.add(resumen, BorderLayout.NORTH);

        JPanel info = Estilos.tarjeta();
        info.setLayout(new BorderLayout(0, 14));
        info.add(Estilos.tituloSeccion("Funcionamiento del sistema"), BorderLayout.NORTH);
        JLabel texto = new JLabel("<html>Este módulo permite registrar doctores y especialidades, revisar pacientes y programar citas automáticamente según los síntomas del paciente. "
                + "La tabla de citas usa encabezados azules con texto blanco para que siempre se vea claro.</html>");
        texto.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        texto.setForeground(Estilos.TEXTO_SUAVE);
        info.add(texto, BorderLayout.CENTER);
        panel.add(info, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearTarjetaNumero(String titulo, String numero, Color color) {
        JPanel panel = Estilos.tarjeta();
        panel.setLayout(new BorderLayout(0, 8));
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(Estilos.NEGRITA);
        lblTitulo.setForeground(Estilos.TEXTO_SUAVE);
        JLabel lblNumero = new JLabel(numero);
        lblNumero.setName("numero");
        lblNumero.setFont(new Font("Segoe UI", Font.BOLD, 34));
        lblNumero.setForeground(color);
        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(lblNumero, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelDoctores() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setOpaque(false);

        JPanel form = Estilos.tarjeta();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();
        form.add(Estilos.tituloSeccion("Registro de doctores"), gbc);

        JTextField txtNombre = Estilos.campo();
        comboEspecialidadDoctor = Estilos.combo();
        JTextField txtTelefono = Estilos.campo();
        JTextField txtConsultorio = Estilos.campo();

        agregarCampo(form, gbc, 1, 0, "Nombre del doctor", txtNombre);
        agregarCampo(form, gbc, 1, 1, "Especialidad", comboEspecialidadDoctor);
        agregarCampo(form, gbc, 2, 0, "Teléfono", txtTelefono);
        agregarCampo(form, gbc, 2, 1, "Consultorio", txtConsultorio);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setOpaque(false);
        JButton btnGuardar = Estilos.botonPrincipal("Guardar doctor");
        JButton btnLimpiar = Estilos.botonSecundario("Limpiar");
        botones.add(btnLimpiar);
        botones.add(btnGuardar);
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        form.add(botones, gbc);

        btnGuardar.addActionListener(e -> {
            try {
                if (txtNombre.getText().trim().isEmpty() || comboEspecialidadDoctor.getSelectedItem() == null) {
                    JOptionPane.showMessageDialog(this, "Completa el nombre y la especialidad.");
                    return;
                }
                Especialidad esp = (Especialidad) comboEspecialidadDoctor.getSelectedItem();
                Doctor doctor = new Doctor();
                doctor.setNombre(txtNombre.getText().trim());
                doctor.setEspecialidadId(esp.getId());
                doctor.setTelefono(txtTelefono.getText().trim());
                doctor.setConsultorio(txtConsultorio.getText().trim());
                doctor.setDisponible(true);
                doctorDAO.insertar(doctor);
                txtNombre.setText("");
                txtTelefono.setText("");
                txtConsultorio.setText("");
                cargarTodo();
                JOptionPane.showMessageDialog(this, "Doctor registrado correctamente.");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });
        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtTelefono.setText("");
            txtConsultorio.setText("");
        });

        modeloDoctores = new DefaultTableModel(new Object[]{"ID", "Doctor", "Especialidad", "Teléfono", "Consultorio", "Disponible"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloDoctores);
        panel.add(form, BorderLayout.NORTH);
        panel.add(Estilos.scrollTabla(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelEspecialidades() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setOpaque(false);

        JPanel form = Estilos.tarjeta();
        form.setLayout(new BorderLayout(12, 12));
        form.add(Estilos.tituloSeccion("Registro de especialidades"), BorderLayout.NORTH);
        JTextField txtEspecialidad = Estilos.campo();
        JButton btnGuardar = Estilos.botonPrincipal("Guardar especialidad");
        JPanel linea = new JPanel(new BorderLayout(12, 0));
        linea.setOpaque(false);
        linea.add(txtEspecialidad, BorderLayout.CENTER);
        linea.add(btnGuardar, BorderLayout.EAST);
        form.add(linea, BorderLayout.CENTER);

        btnGuardar.addActionListener(e -> {
            try {
                String nombre = txtEspecialidad.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Escribe el nombre de la especialidad.");
                    return;
                }
                especialidadDAO.insertar(nombre);
                txtEspecialidad.setText("");
                cargarTodo();
                JOptionPane.showMessageDialog(this, "Especialidad registrada correctamente.");
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        modeloEspecialidades = new DefaultTableModel(new Object[]{"ID", "Especialidad"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloEspecialidades);
        panel.add(form, BorderLayout.NORTH);
        panel.add(Estilos.scrollTabla(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelProgramar() {
        JPanel panel = new JPanel(new BorderLayout(0, 16));
        panel.setOpaque(false);

        JPanel form = Estilos.tarjeta();
        form.setLayout(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();
        form.add(Estilos.tituloSeccion("Programar cita automática"), gbc);

        comboPacientesCita = Estilos.combo();
        JTextField txtSintoma = Estilos.campo();
        JTextArea txtObservaciones = Estilos.area();
        JTextField txtFecha = Estilos.campo();
        JTextField txtHora = Estilos.campo();
        txtFecha.setText(LocalDate.now().plusDays(1).toString());
        txtHora.setText("09:00");

        agregarCampo(form, gbc, 1, 0, "Paciente", comboPacientesCita);
        agregarCampo(form, gbc, 1, 1, "Síntoma principal", txtSintoma);
        agregarCampo(form, gbc, 2, 0, "Fecha (AAAA-MM-DD)", txtFecha);
        agregarCampo(form, gbc, 2, 1, "Hora (HH:mm)", txtHora);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        form.add(crearCampoArea("Observaciones", txtObservaciones), gbc);

        JLabel info = new JLabel("<html><b>Asignación automática:</b> el sistema detecta la especialidad según el síntoma y selecciona un doctor disponible.</html>");
        info.setOpaque(true);
        info.setBackground(new Color(229, 246, 248));
        info.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        info.setForeground(Estilos.TEXTO);
        gbc.gridy = 4;
        form.add(info, gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setOpaque(false);
        JButton btnProgramar = Estilos.botonVerde("Programar cita automática");
        botones.add(btnProgramar);
        gbc.gridy = 5;
        form.add(botones, gbc);

        btnProgramar.addActionListener(e -> {
            try {
                if (comboPacientesCita.getSelectedItem() == null || txtSintoma.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Selecciona un paciente y escribe el síntoma principal.");
                    return;
                }
                LocalDate fecha = Validaciones.fecha(txtFecha.getText());
                LocalTime hora = Validaciones.hora(txtHora.getText());
                if (fecha == null || hora == null) {
                    JOptionPane.showMessageDialog(this, "La fecha debe ser AAAA-MM-DD y la hora HH:mm.");
                    return;
                }
                Paciente paciente = (Paciente) comboPacientesCita.getSelectedItem();
                Cita cita = asignador.programarCitaAutomatica(
                        paciente.getId(),
                        txtSintoma.getText().trim(),
                        txtObservaciones.getText().trim(),
                        fecha,
                        hora
                );
                cargarTodo();
                JOptionPane.showMessageDialog(this,
                        "Cita programada correctamente.\n\nEspecialidad: " + cita.getEspecialidad()
                                + "\nDoctor: " + cita.getDoctor()
                                + "\nFecha: " + cita.getFecha()
                                + "\nHora: " + cita.getHora()
                                + "\nConsultorio: " + cita.getConsultorio());
            } catch (Exception ex) {
                mostrarError(ex);
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(crearPanelCitasTabla(), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelCitas() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        JLabel titulo = Estilos.tituloSeccion("Citas agendadas");
        panel.add(titulo, BorderLayout.NORTH);
        panel.add(crearPanelCitasTabla(), BorderLayout.CENTER);
        return panel;
    }

    private JScrollPane crearPanelCitasTabla() {
        if (modeloCitas == null) {
            modeloCitas = new DefaultTableModel(new Object[]{"ID", "Paciente", "Doctor", "Especialidad", "Fecha", "Hora", "Consultorio", "Estado"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
        }
        JTable tabla = new JTable(modeloCitas);
        return Estilos.scrollTabla(tabla);
    }

    private JPanel crearPanelPacientes() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(Estilos.tituloSeccion("Pacientes registrados"), BorderLayout.NORTH);
        modeloPacientes = new DefaultTableModel(new Object[]{"ID", "Nombre", "Edad", "Sexo", "Teléfono", "Correo", "Especialidad sugerida", "Síntoma"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloPacientes);
        panel.add(Estilos.scrollTabla(tabla), BorderLayout.CENTER);
        return panel;
    }

    private void agregarCampo(JPanel form, GridBagConstraints gbc, int y, int x, String label, java.awt.Component campo) {
        JPanel cont = new JPanel(new BorderLayout(0, 6));
        cont.setOpaque(false);
        cont.add(Estilos.label(label), BorderLayout.NORTH);
        cont.add(campo, BorderLayout.CENTER);
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridwidth = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        form.add(cont, gbc);
    }

    private JPanel crearCampoArea(String label, JTextArea area) {
        JPanel cont = new JPanel(new BorderLayout(0, 6));
        cont.setOpaque(false);
        cont.add(Estilos.label(label), BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(Estilos.BORDE));
        cont.add(scroll, BorderLayout.CENTER);
        return cont;
    }

    private GridBagConstraints baseGbc() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.weightx = 1;
        gbc.insets = new Insets(6, 6, 8, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        return gbc;
    }

    private void cargarTodo() {
        cargarEspecialidades();
        cargarDoctores();
        cargarPacientes();
        cargarCitas();
        actualizarResumen();
    }

    private void cargarEspecialidades() {
        try {
            List<Especialidad> lista = especialidadDAO.listar();
            if (modeloEspecialidades != null) {
                modeloEspecialidades.setRowCount(0);
                for (Especialidad e : lista) {
                    modeloEspecialidades.addRow(new Object[]{e.getId(), e.getNombre()});
                }
            }
            if (comboEspecialidadDoctor != null) {
                comboEspecialidadDoctor.removeAllItems();
                for (Especialidad e : lista) {
                    comboEspecialidadDoctor.addItem(e);
                }
            }
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void cargarDoctores() {
        try {
            if (modeloDoctores == null) {
                return;
            }
            modeloDoctores.setRowCount(0);
            for (Doctor d : doctorDAO.listar()) {
                modeloDoctores.addRow(new Object[]{d.getId(), d.getNombre(), d.getEspecialidad(), d.getTelefono(), d.getConsultorio(), d.isDisponible() ? "Sí" : "No"});
            }
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void cargarPacientes() {
        try {
            List<Paciente> lista = pacienteDAO.listar();
            if (modeloPacientes != null) {
                modeloPacientes.setRowCount(0);
                for (Paciente p : lista) {
                    modeloPacientes.addRow(new Object[]{p.getId(), p.getNombre(), p.getEdad(), p.getSexo(), p.getTelefono(), p.getCorreo(), p.getEspecialidadSugerida(), p.getSintomaPrincipal()});
                }
            }
            if (comboPacientesCita != null) {
                comboPacientesCita.removeAllItems();
                for (Paciente p : lista) {
                    comboPacientesCita.addItem(p);
                }
            }
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void cargarCitas() {
        try {
            if (modeloCitas == null) {
                return;
            }
            modeloCitas.setRowCount(0);
            for (Cita c : citaDAO.listarTodas()) {
                modeloCitas.addRow(new Object[]{c.getId(), c.getPaciente(), c.getDoctor(), c.getEspecialidad(), c.getFecha(), c.getHora(), c.getConsultorio(), c.getEstado()});
            }
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void actualizarResumen() {
        try {
            JPanel inicio = (JPanel) tarjetas.getComponent(0);
            JPanel resumen = (JPanel) inicio.getComponent(0);
            setNumeroResumen(resumen, 0, String.valueOf(doctorDAO.contar()));
            setNumeroResumen(resumen, 1, String.valueOf(citaDAO.contarHoy()));
            setNumeroResumen(resumen, 2, String.valueOf(especialidadDAO.contar()));
            setNumeroResumen(resumen, 3, String.valueOf(pacienteDAO.contar()));
        } catch (Exception ignored) {
        }
    }

    private void setNumeroResumen(JPanel resumen, int index, String valor) {
        JPanel tarjeta = (JPanel) resumen.getComponent(index);
        JLabel numero = (JLabel) tarjeta.getComponent(1);
        numero.setText(valor);
    }

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
