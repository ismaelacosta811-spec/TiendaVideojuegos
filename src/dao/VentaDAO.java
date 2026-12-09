/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;


public class VentaDAO {
    
public void registrarVenta(int videojuegoId, int cantidad)
        throws SQLException {

    String sqlBuscar = "SELECT precio, stock FROM videojuegos "
            + "WHERE id = ? FOR UPDATE";

    String sqlVenta = "INSERT INTO ventas "
            + "(videojuego_id, cantidad, total) VALUES (?, ?, ?)";

    String sqlStock = "UPDATE videojuegos SET stock = stock - ? "
            + "WHERE id = ?";

    try (Connection con = Conexion.conectar()) {

        con.setAutoCommit(false);

        try {
            double precio;
            int stock;

            // Consultar el videojuego
            try (PreparedStatement ps = con.prepareStatement(sqlBuscar)) {
                ps.setInt(1, videojuegoId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) {
                        throw new IllegalArgumentException(
                                "El videojuego no existe.");
                    }

                    precio = rs.getDouble("precio");
                    stock = rs.getInt("stock");
                }
            }

            // Validar cantidad
            if (cantidad <= 0 || cantidad > stock) {
                throw new IllegalArgumentException(
                        "Cantidad invalida o stock insuficiente.");
            }

            if (!Double.isFinite(precio) || precio < 0) {
                throw new IllegalArgumentException(
                        "El precio del videojuego no es valido.");
            }

            BigDecimal total = BigDecimal.valueOf(precio)
                    .multiply(BigDecimal.valueOf(cantidad))
                    .setScale(2, RoundingMode.HALF_UP);

            if (total.compareTo(new BigDecimal("99999999.99")) > 0) {
                throw new IllegalArgumentException(
                        "El total supera el limite permitido.");
            }

            // Registrar la venta
            try (PreparedStatement ps = con.prepareStatement(sqlVenta)) {
                ps.setInt(1, videojuegoId);
                ps.setInt(2, cantidad);
                ps.setBigDecimal(3, total);
                ps.executeUpdate();
            }

            // Descontar el stock
            try (PreparedStatement ps = con.prepareStatement(sqlStock)) {
                ps.setInt(1, cantidad);
                ps.setInt(2, videojuegoId);
                ps.executeUpdate();
            }

            con.commit();

        } catch (SQLException | RuntimeException e) {
            con.rollback();
            throw e;
        }
    }
}


public List<Object[]> listarVentas(String busqueda)
        throws SQLException {

    List<Object[]> lista = new ArrayList<>();

    String sql = "SELECT v.id, j.nombre, j.plataforma, "
            + "v.cantidad, v.total, v.fecha "
            + "FROM ventas v "
            + "INNER JOIN videojuegos j "
            + "ON v.videojuego_id = j.id "
            + "WHERE j.nombre LIKE ? "
            + "OR j.plataforma LIKE ? "
            + "ORDER BY v.id DESC";

    try (Connection con = Conexion.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        String filtro = "%" + busqueda + "%";
        ps.setString(1, filtro);
        ps.setString(2, filtro);

        try (ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                int cantidad = rs.getInt("cantidad");
                java.math.BigDecimal total =
                        rs.getBigDecimal("total");

                java.math.BigDecimal precioUnitario =
                        total.divide(
                                java.math.BigDecimal.valueOf(cantidad),
                                2,
                                java.math.RoundingMode.HALF_UP
                        );

                Object[] fila = {
                    rs.getInt("id"),
                    rs.getString("nombre") + " - "
                            + rs.getString("plataforma"),
                    cantidad,
                    precioUnitario,
                    total,
                    rs.getTimestamp("fecha")
                };

                lista.add(fila);
            }
        }
    }

    return lista;
}
   
}
