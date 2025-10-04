package com.huaracallo.app;

import com.huaracallo.entidades.*;
import jakarta.persistence.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Date;

public class RegistroHuaracalloGUI extends JFrame {

    private JTextField txtProveedor;
    private JTextField txtInsumo;
    private JTextField txtPrecio;
    private JTextField txtCantidad;
    private JButton btnGuardar;

    private EntityManagerFactory emf;

    public RegistroHuaracalloGUI() {
        super("Registro de Compras - Huaracallo");

        // Inicializar JPA
        emf = Persistence.createEntityManagerFactory("BD1_HuaracalloPU");

        // Componentes GUI
        txtProveedor = new JTextField(15);
        txtInsumo = new JTextField(15);
        txtPrecio = new JTextField(10);
        txtCantidad = new JTextField(5);
        btnGuardar = new JButton("Registrar Compra");

        JPanel panel = new JPanel(new GridLayout(5, 2, 5, 5));
        panel.add(new JLabel("Proveedor:"));
        panel.add(txtProveedor);
        panel.add(new JLabel("Insumo:"));
        panel.add(txtInsumo);
        panel.add(new JLabel("Precio:"));
        panel.add(txtPrecio);
        panel.add(new JLabel("Cantidad:"));
        panel.add(txtCantidad);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        add(panel);

        // Acción del botón
        btnGuardar.addActionListener((ActionEvent e) -> registrarCompra());

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void registrarCompra() {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Proveedor proveedor = new Proveedor();
            proveedor.setNombre(txtProveedor.getText());

            Insumo insumo = new Insumo();
            insumo.setNombre(txtInsumo.getText());
            insumo.setPrecio(Double.parseDouble(txtPrecio.getText()));

            CompraIns compra = new CompraIns();
            compra.setFecha(new Date());
            compra.setProveedor(proveedor);

            DetalleIns detalle = new DetalleIns();
            DetalleInsId id = new DetalleInsId();
            id.setNro_compra(compra.getNroCompra());
            id.setId_insumo(insumo.getIdInsumo());

            detalle.setId(id);
            detalle.setCompra(compra);
            detalle.setInsumo(insumo);
            detalle.setCantidad(Integer.parseInt(txtCantidad.getText()));

            em.persist(proveedor);
            em.persist(insumo);
            em.persist(compra);
            em.persist(detalle);

            em.getTransaction().commit();

            JOptionPane.showMessageDialog(this, "Compra registrada con éxito.");

        } catch (Exception ex) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(this, "Error al registrar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } finally {
            em.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RegistroHuaracalloGUI::new);
    }
}
