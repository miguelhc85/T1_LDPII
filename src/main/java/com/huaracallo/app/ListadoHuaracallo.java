package com.huaracallo.app;

import com.huaracallo.entidades.*;
import jakarta.persistence.*;
import javax.swing.*;
import java.util.List;

public class ListadoHuaracallo {

    public static void main(String[] args) {
        // 1. Conexión con JPA
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BD1_HuaracalloPU");
        EntityManager em = emf.createEntityManager();

        try {
            // 2. Consultar todas las compras
            List<CompraIns> compras = em.createQuery("SELECT c FROM CompraIns c", CompraIns.class).getResultList();

            if (compras.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No existen compras registradas.");
                return;
            }

            // 3. Construir un String con la información
            StringBuilder sb = new StringBuilder();
            for (CompraIns compra : compras) {
                sb.append("Compra N°: ").append(compra.getNro_compra()).append("\n")
                  .append("Fecha: ").append(compra.getFecha()).append("\n")
                  .append("Proveedor ID: ").append(compra.getProveedor().getId_proveedor()).append("\n");

                // Buscar detalles de esta compra
                List<DetalleIns> detalles = em.createQuery(
                        "SELECT d FROM DetalleIns d WHERE d.compra.nro_compra = :nro",
                        DetalleIns.class)
                        .setParameter("nro", compra.getNro_compra())
                        .getResultList();

                double total = 0.0;
                for (DetalleIns d : detalles) {
                    sb.append(" - Insumo: ").append(d.getInsumo().getDescripcion())
                      .append(" | Cantidad: ").append(d.getCantidad())
                      .append(" | Subtotal: ").append(d.getInsumo().getPrecio() * d.getCantidad())
                      .append("\n");
                    total += d.getInsumo().getPrecio() * d.getCantidad();
                }

                sb.append("TOTAL: ").append(total).append("\n");
                sb.append("------------------------------------------------\n");
            }

            // 4. Mostrar resultados en una ventana
            JTextArea textArea = new JTextArea(sb.toString());
            JScrollPane scrollPane = new JScrollPane(textArea);
            textArea.setLineWrap(true);
            textArea.setWrapStyleWord(true);

            JOptionPane.showMessageDialog(null, scrollPane, "Listado de Compras", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al listar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
