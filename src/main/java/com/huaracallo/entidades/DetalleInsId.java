package com.huaracallo.entidades;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DetalleInsId implements Serializable {

    private int nro_compra;
    private int id_insumo;

    // Getters, Setters y equals/hashCode
    public int getNro_compra() {
        return nro_compra;
    }

    public void setNro_compra(int nro_compra) {
        this.nro_compra = nro_compra;
    }

    public int getId_insumo() {
        return id_insumo;
    }

    public void setId_insumo(int id_insumo) {
        this.id_insumo = id_insumo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleInsId)) return false;
        DetalleInsId that = (DetalleInsId) o;
        return nro_compra == that.nro_compra &&
               id_insumo == that.id_insumo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nro_compra, id_insumo);
    }
}
