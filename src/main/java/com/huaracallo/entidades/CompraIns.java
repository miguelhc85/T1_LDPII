package com.huaracallo.entidades;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "compra_ins")
public class CompraIns {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int nro_compra;

    private LocalDate fecha = LocalDate.now();

    private double total;

    // Relación con Proveedor
    @ManyToOne
    @JoinColumn(name = "id_proveedor")
    private Proveedor proveedor;

    // Relación con DetalleIns (una compra tiene varios detalles)
    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<DetalleIns> detalles;

    // Getters y Setters
    public int getNro_compra() {
        return nro_compra;
    }

    public void setNro_compra(int nro_compra) {
        this.nro_compra = nro_compra;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public List<DetalleIns> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleIns> detalles) {
        this.detalles = detalles;
    }
}
