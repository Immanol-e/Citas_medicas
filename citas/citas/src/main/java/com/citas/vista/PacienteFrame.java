package com.citas.vista;

import com.citas.dao.CitaDAO;
import com.citas.dao.PacienteDAO;
import com.citas.modelo.Cita;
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

public class PacienteFrame extends JFrame {
    private final PacienteDAO pacienteDAO = new PacienteDAO();
    private final CitaDAO citaDAO = new CitaDAO();
    private final AsignadorCitasService asignador = new AsignadorCitasService();

    private JTextField txtNombre;
    private JTextField txtEdad;
    private JComboBox<String> comboSexo;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtDireccion;
    private JTextField txtSintoma;
    private JTextField txtDuracion;
    private JComboBox<String> comboDolor;
    private JTextArea txtObservaciones;
    private JTextField txtPacienteIdConsulta;

    private JLabel lblEspecialidad;
    private JLabel lblDoctor;
    private JLabel lblFecha;
    private JLabel lblHora;
    private JLabel lblConsultorio;
    private JLabel lblEstado;
    private JLabel lblPacienteId;

    private DefaultTableModel modeloMisCitas;
    private int pacienteActualId = 0;

    public PacienteFrame() {
        setTitle("citas - Portal del Paciente");
        setSize(1220, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(Estilos.FONDO);

        add(crearSidebar(), BorderLayout.WEST);
        add(Estilos.crearEncabezado("Portal del Paciente", "Registro de datos, síntomas y consulta de cita médica"), BorderLayout.NORTH);
        add(crearContenido(), BorderLayout.CENTER);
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

        JPanel opciones = new JPanel(new GridLayout(5, 1, 0, 10));
        opciones.setOpaque(false);
        opciones.add(Estilos.botonMenu("Inicio"));
        opciones.add(Estilos.botonMenu("Registro"));
        opciones.add(Estilos.botonMenu("Mis síntomas"));
        opciones.add(Estilos.botonMenu("Mi cita"));
        opciones.add(Estilos.botonMenu("Historial"));
        menu.add(opciones, BorderLayout.CENTER);

        JLabel usuario = new JLabel("<html><b>Usuario:</b> Paciente<br><span style='color:#b9d7e8;'>Rol: Paciente</span></html>");
        usuario.setFont(Estilos.NORMAL);
        usuario.setForeground(Color.WHITE);
        usuario.setBorder(BorderFactory.createEmptyBorder(20, 8, 0, 8));
        menu.add(usuario, BorderLayout.SOUTH);
        return menu;
    }

    private JPanel crearContenido() {
        JPanel contenedor = new JPanel(new BorderLayout(0, 18));
        contenedor.setOpaque(false);
        contenedor.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel superior = new JPanel(new GridLayout(1, 3, 16, 0));
        superior.setOpaque(false);
        superior.add(crearRegistroPaciente());
        superior.add(crearSintomas());
        superior.add(crearResultado());

        contenedor.add(superior, BorderLayout.NORTH);
        contenedor.add(crearMisCitas(), BorderLayout.CENTER);
        return contenedor;
    }

    private JPanel crearRegistroPaciente() {
        JPanel panel = Estilos.tarjeta();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();
        panel.add(Estilos.tituloSeccion("1. Registro del paciente"), gbc);

        txtNombre = Estilos.campo();
        txtEdad = Estilos.campo();
        comboSexo = Estilos.combo();
        comboSexo.addItem("Seleccione");
        comboSexo.addItem("Femenino");
        comboSexo.addItem("Masculino");
        comboSexo.addItem("Otro");
        txtTelefono = Estilos.campo();
        txtCorreo = Estilos.campo();
        txtDireccion = Estilos.campo();

        agregarCampo(panel, gbc, 1, 0, "Nombre completo", txtNombre);
        agregarCampo(panel, gbc, 1, 1, "Edad", txtEdad);
        agregarCampo(panel, gbc, 2, 0, "Sexo", comboSexo);
        agregarCampo(panel, gbc, 2, 1, "Teléfono", txtTelefono);
        agregarCampo(panel, gbc, 3, 0, "Correo", txtCorreo);
        agregarCampo(panel, gbc, 4, 0, "Dirección", txtDireccion);

        JLabel nota = new JLabel("<html>Al guardar, el sistema generará una cita médica automática.</html>");
        nota.setForeground(Estilos.TEXTO_SUAVE);
        nota.setFont(Estilos.NORMAL);
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panel.add(nota, gbc);

        return panel;
    }

    private JPanel crearSintomas() {
        JPanel panel = Estilos.tarjeta();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = baseGbc();
        panel.add(Estilos.tituloSeccion("2. Descripción de síntomas"), gbc);

        txtSintoma = Estilos.campo();
        txtDuracion = Estilos.campo();
        comboDolor = Estilos.combo();
        comboDolor.addItem("Seleccione nivel");
        comboDolor.addItem("Leve");
        comboDolor.addItem("Moderado");
        comboDolor.addItem("Fuerte");
        comboDolor.addItem("Muy fuerte");
        txtObservaciones = Estilos.area();

        agregarCampo(panel, gbc, 1, 0, "Síntoma principal", txtSintoma);
        agregarCampo(panel, gbc, 2, 0, "Duración", txtDuracion);
        agregarCampo(panel, gbc, 2, 1, "Nivel de dolor", comboDolor);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.BOTH;
        panel.add(crearCampoArea("Observaciones", txtObservaciones), gbc);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.setOpaque(false);
        JButton btnLimpiar = Estilos.botonSecundario("Limpiar");
        JButton btnGuardar = Estilos.botonVerde("Registrar y generar cita");
        botones.add(btnLimpiar);
        botones.add(btnGuardar);
        gbc.gridy = 4;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(botones, gbc);

        btnGuardar.addActionListener(e -> registrarYGenerarCita());
        btnLimpiar.addActionListener(e -> limpiar());

        return panel;
    }

    private JPanel crearResultado() {
        JPanel panel = Estilos.tarjeta();
        panel.setLayout(new BorderLayout(0, 12));
        panel.add(Estilos.tituloSeccion("3. Resultado de tu cita médica"), BorderLayout.NORTH);

        JPanel datos = new JPanel(new GridLayout(7, 2, 8, 12));
        datos.setOpaque(false);
        datos.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(190, 226, 230)),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)
        ));

        lblPacienteId = valor("Pendiente");
        lblEspecialidad = valor("Pendiente");
        lblDoctor = valor("Pendiente");
        lblFecha = valor("Pendiente");
        lblHora = valor("Pendiente");
        lblConsultorio = valor("Pendiente");
        lblEstado = valor("Pendiente");

        datos.add(Estilos.label("ID paciente:")); datos.add(lblPacienteId);
        datos.add(Estilos.label("Especialidad:")); datos.add(lblEspecialidad);
        datos.add(Estilos.label("Doctor:")); datos.add(lblDoctor);
        datos.add(Estilos.label("Fecha:")); datos.add(lblFecha);
        datos.add(Estilos.label("Hora:")); datos.add(lblHora);
        datos.add(Estilos.label("Consultorio:")); datos.add(lblConsultorio);
        datos.add(Estilos.label("Estado:")); datos.add(lblEstado);

        panel.add(datos, BorderLayout.CENTER);

        JPanel consulta = new JPanel(new BorderLayout(8, 0));
        consulta.setOpaque(false);
        txtPacienteIdConsulta = Estilos.campo();
        JButton btnConsultar = Estilos.botonPrincipal("Consultar por ID");
        consulta.add(txtPacienteIdConsulta, BorderLayout.CENTER);
        consulta.add(btnConsultar, BorderLayout.EAST);
        btnConsultar.addActionListener(e -> consultarPorId());
        panel.add(consulta, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel crearMisCitas() {
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setOpaque(false);
        panel.add(Estilos.tituloSeccion("4. Mis citas"), BorderLayout.NORTH);

        modeloMisCitas = new DefaultTableModel(new Object[]{"ID", "Especialidad", "Doctor", "Fecha", "Hora", "Consultorio", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloMisCitas);
        panel.add(Estilos.scrollTabla(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JLabel valor(String texto) {
        JLabel label = new JLabel(texto);
        label.setFont(Estilos.NEGRITA);
        label.setForeground(Estilos.AZUL_OSCURO);
        return label;
    }

    private void registrarYGenerarCita() {
        try {
            if (txtNombre.getText().trim().isEmpty() || txtSintoma.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Escribe el nombre del paciente y el síntoma principal.");
                return;
            }

            String sintomasCompletos = txtSintoma.getText().trim();
            if (!txtDuracion.getText().trim().isEmpty()) {
                sintomasCompletos += " | Duración: " + txtDuracion.getText().trim();
            }
            if (comboDolor.getSelectedIndex() > 0) {
                sintomasCompletos += " | Dolor: " + comboDolor.getSelectedItem().toString();
            }

            String especialidad = asignador.sugerirEspecialidad(sintomasCompletos);
            Paciente paciente = new Paciente();
            paciente.setNombre(txtNombre.getText().trim());
            paciente.setEdad(Validaciones.entero(txtEdad.getText()));
            paciente.setSexo(comboSexo.getSelectedItem() == null ? "" : comboSexo.getSelectedItem().toString());
            paciente.setTelefono(txtTelefono.getText().trim());
            paciente.setCorreo(txtCorreo.getText().trim());
            paciente.setDireccion(txtDireccion.getText().trim());
            paciente.setSintomaPrincipal(sintomasCompletos);
            paciente.setObservaciones(txtObservaciones.getText().trim());
            paciente.setEspecialidadSugerida(especialidad);

            int pacienteId = pacienteDAO.insertar(paciente);
            pacienteActualId = pacienteId;

            Cita cita = asignador.programarCitaAutomatica(
                    pacienteId,
                    sintomasCompletos,
                    txtObservaciones.getText().trim(),
                    LocalDate.now().plusDays(1),
                    LocalTime.of(9, 0)
            );

            mostrarResultado(cita, pacienteId);
            cargarMisCitas(pacienteId);
            txtPacienteIdConsulta.setText(String.valueOf(pacienteId));
            JOptionPane.showMessageDialog(this, "Paciente registrado y cita generada correctamente.\nGuarda tu ID: " + pacienteId);
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void consultarPorId() {
        try {
            int id = Validaciones.entero(txtPacienteIdConsulta.getText());
            if (id <= 0) {
                JOptionPane.showMessageDialog(this, "Escribe un ID de paciente válido.");
                return;
            }
            pacienteActualId = id;
            cargarMisCitas(id);
            if (modeloMisCitas.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron citas para ese ID.");
            }
        } catch (Exception ex) {
            mostrarError(ex);
        }
    }

    private void cargarMisCitas(int pacienteId) throws Exception {
        modeloMisCitas.setRowCount(0);
        Cita ultima = null;
        for (Cita c : citaDAO.listarPorPaciente(pacienteId)) {
            modeloMisCitas.addRow(new Object[]{c.getId(), c.getEspecialidad(), c.getDoctor(), c.getFecha(), c.getHora(), c.getConsultorio(), c.getEstado()});
            if (ultima == null) {
                ultima = c;
            }
        }
        if (ultima != null) {
            mostrarResultado(ultima, pacienteId);
        }
    }

    private void mostrarResultado(Cita cita, int pacienteId) {
        lblPacienteId.setText(String.valueOf(pacienteId));
        lblEspecialidad.setText(cita.getEspecialidad());
        lblDoctor.setText(cita.getDoctor());
        lblFecha.setText(String.valueOf(cita.getFecha()));
        lblHora.setText(String.valueOf(cita.getHora()));
        lblConsultorio.setText(cita.getConsultorio());
        lblEstado.setText(cita.getEstado());
    }

    private void limpiar() {
        txtNombre.setText("");
        txtEdad.setText("");
        comboSexo.setSelectedIndex(0);
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
        txtSintoma.setText("");
        txtDuracion.setText("");
        comboDolor.setSelectedIndex(0);
        txtObservaciones.setText("");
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

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
