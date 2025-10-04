package com.huaracallo.entidades;

import jakarta.persistence.*;

@Entity
@Table(name = "detalleins")
public class DetalleIns {

    @EmbeddedId
    private DetalleInsId id;

    @ManyToOne
    @MapsId("nro_compra")
    @JoinColumn(name = "nro_compra")
    private CompraIns compra;

    @ManyToOne
    @MapsId("id_insumo")
    @JoinColumn(name = "id_insumo")
    private Insumo insumo;

    @Column(nullable = false)
    private int cantidad;

    // --- Getters y Setters ---
    public DetalleInsId getId() {
        return id;
    }

    public void setId(DetalleInsId id) {
        this.id = id;
    }

    public CompraIns getCompra() {
        return compra;
    }

    public void setCompra(CompraIns compra) {
        this.compra = compra;
    }

    public Insumo getInsumo() {
        return insumo;
    }

    public void setInsumo(Insumo insumo) {
        this.insumo = insumo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
