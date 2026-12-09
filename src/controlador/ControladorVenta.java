/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.VentaDAO;
import java.sql.SQLException;
import java.util.List;

public class ControladorVenta {
    
private final VentaDAO dao = new VentaDAO();

public void registrarVenta(int videojuegoId, String cantidadTexto)
        throws SQLException {

    if (videojuegoId <= 0) {
        throw new IllegalArgumentException(
                "Seleccione un videojuego.");
    }

    int cantidad;

    try {
        cantidad = Integer.parseInt(cantidadTexto.trim());
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException(
                "La cantidad debe ser un numero entero.");
    }

    if (cantidad <= 0) {
        throw new IllegalArgumentException(
                "La cantidad debe ser mayor a cero.");
    }

    dao.registrarVenta(videojuegoId, cantidad);
}


public List<Object[]> listarVentas(String busqueda)
        throws SQLException {

    return dao.listarVentas(busqueda.trim());
}

}
