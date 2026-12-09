/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    package controlador;

import dao.ClienteDAO;
import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ControladorCliente {

    private final ClienteDAO dao = new ClienteDAO();

    public void agregar(String nombre, String email, String telefono)
            throws SQLException {

        dao.agregar(validar(0, nombre, email, telefono));
    }

    public void modificar(int id, String nombre, String email,
                          String telefono) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente.");
        }

        dao.modificar(validar(id, nombre, email, telefono));
    }

    public void eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente.");
        }

        dao.eliminar(id);
    }

    public List<Cliente> listar(String busqueda) throws SQLException {
        return dao.listar(busqueda.trim());
    }

    private Cliente validar(int id, String nombre, String email,
                            String telefono) {

        nombre = nombre.trim();
        email = email.trim();
        telefono = telefono.trim();

        if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe completar todos los campos.");
        }

        if (nombre.length() > 100 || email.length() > 100
                || telefono.length() > 30) {
            throw new IllegalArgumentException(
                    "Uno de los textos supera el largo permitido.");
        }

        if (!email.contains("@") || email.startsWith("@")
                || email.endsWith("@")) {
            throw new IllegalArgumentException(
                    "El email no es valido.");
        }

        return new Cliente(id, nombre, email, telefono);
    }
        public List<Cliente> listarBajas(String busqueda) throws SQLException {
        return dao.listarBajas(busqueda.trim());
    }

    public void reactivar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un cliente.");
        }

        dao.reactivar(id);
    }
}

