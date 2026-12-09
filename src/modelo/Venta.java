package modelo;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Venta {

    private int id;
    private int videojuegoId;
    private int cantidad;
    private BigDecimal total;
    private Timestamp fecha;

    public Venta(int id, int videojuegoId, int cantidad,
                 BigDecimal total, Timestamp fecha) {
        this.id = id;
        this.videojuegoId = videojuegoId;
        this.cantidad = cantidad;
        this.total = total;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVideojuegoId() {
        return videojuegoId;
    }

    public void setVideojuegoId(int videojuegoId) {
        this.videojuegoId = videojuegoId;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public Timestamp getFecha() {
        return fecha;
    }

    public void setFecha(Timestamp fecha) {
        this.fecha = fecha;
    }
}
