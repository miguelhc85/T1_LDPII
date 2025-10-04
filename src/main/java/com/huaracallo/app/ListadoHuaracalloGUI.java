package com.huaracallo.app;

import com.huaracallo.entidades.*;
import jakarta.persistence.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ListadoHuaracalloGUI extends JFrame {

    private JTable tabla;
    private EntityManagerFactory emf;

    public ListadoHuaracalloGUI() {
        super("Listado de Compras - Huaracallo");

        emf = Persistence.createEntityManagerFactory("BD1_HuaracalloPU");

        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);

        cargarDatos();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cargarDatos() {
        EntityManager em = emf.createEntityManager();

        try {
            List<CompraIns> compras = em.createQuery("SELECT c FROM CompraIns c", CompraIns.class).getResultList();

            String[] columnas = {"Nro Compra", "Fecha", "Producto", "Proveedor", "Total"};
            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

            for (CompraIns c : compras) {
                for (DetalleIns d : c.getDetalles()) {
                    double total = d.getCantidad() * d.getInsumo().getPrecio();
                    modelo.addRow(new Object[]{
                            c.getNroCompra(),
                            c.getFecha(),
                            d.getInsumo().getNombre(),
                            c.getProveedor().getIdProveedor(),
                            total
                    });
                }
            }

            tabla.setModel(modelo);

        } finally {
            em.close();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ListadoHuaracalloGUI::new);
    }
}
