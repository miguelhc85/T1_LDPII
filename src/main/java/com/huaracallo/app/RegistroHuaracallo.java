package com.huaracallo.app;

import com.huaracallo.entidades.CompraIns;
import com.huaracallo.entidades.DetalleIns;
import com.huaracallo.entidades.DetalleInsId;
import com.huaracallo.entidades.Insumo;
import com.huaracallo.entidades.Proveedor;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class RegistroHuaracallo {

    public static void main(String[] args) {
        // 1. Crear EntityManagerFactory y EntityManager
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BD1_HuaracalloPU");
        EntityManager em = emf.createEntityManager();

        try {
            // 2. Pedir datos del proveedor
            String idProvStr = JOptionPane.showInputDialog("Ingrese ID del Proveedor:");
            int idProveedor = Integer.parseInt(idProvStr);

            Proveedor proveedor = em.find(Proveedor.class, idProveedor);
            if (proveedor == null) {
                JOptionPane.showMessageDialog(null, "Proveedor no encontrado.");
                return;
            }

            // Crear compra
            CompraIns compra = new CompraIns();
            compra.setProveedor(proveedor);

            List<DetalleIns> detalles = new ArrayList<>();
            double total = 0.0;

            boolean continuar = true;
            while (continuar) {
                String idInsumoStr = JOptionPane.showInputDialog("Ingrese ID del Insumo:");
                int idInsumo = Integer.parseInt(idInsumoStr);

                Insumo insumo = em.find(Insumo.class, idInsumo);
                if (insumo == null) {
                    JOptionPane.showMessageDialog(null, "Insumo no encontrado.");
                } else {
                    String cantidadStr = JOptionPane.showInputDialog("Ingrese cantidad:");
                    int cantidad = Integer.parseInt(cantidadStr);

                    DetalleIns detalle = new DetalleIns();
                    DetalleInsId detalleId = new DetalleInsId();
                    detalleId.setNro_compra(compra.getNro_compra());
                    detalleId.setId_insumo(insumo.getId_insumo());

                    detalle.setId(detalleId);
                    detalle.setCompra(compra);
                    detalle.setInsumo(insumo);
                    detalle.setCantidad(cantidad);

                    detalles.add(detalle);

                    total += insumo.getPrecio() * cantidad;
                }

                int resp = JOptionPane.showConfirmDialog(null, "¿Desea agregar otro insumo?");
                if (resp != JOptionPane.YES_OPTION) {
                    continuar = false;
                }
            }

            compra.setTotal(total);

            // 3. Guardar en la BD
            em.getTransaction().begin();
            em.persist(compra);

            for (DetalleIns d : detalles) {
                em.persist(d);
            }

            em.getTransaction().commit();

            JOptionPane.showMessageDialog(null, "Compra registrada con éxito. Total: " + total);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar: " + e.getMessage());
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
