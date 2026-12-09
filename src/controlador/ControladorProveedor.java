/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ProveedorDAO;
import modelo.Proveedor;
import java.sql.SQLException;
import java.util.List;

public class ControladorProveedor {

    private final ProveedorDAO dao = new ProveedorDAO();

    public void agregar(String empresa, String contacto,
                        String telefono, String email)
                        throws SQLException {

        dao.agregar(validar(0, empresa, contacto, telefono, email));
    }

    public void modificar(int id, String empresa, String contacto,
                          String telefono, String email)
                          throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un proveedor.");
        }

        dao.modificar(validar(id, empresa, contacto, telefono, email));
    }

    public void eliminar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un proveedor.");
        }

        dao.eliminar(id);
    }

    public List<Proveedor> listar(String busqueda) throws SQLException {
        return dao.listar(busqueda.trim());
    }

    private Proveedor validar(int id, String empresa, String contacto,
                              String telefono, String email) {

        empresa = empresa.trim();
        contacto = contacto.trim();
        telefono = telefono.trim();
        email = email.trim();

        if (empresa.isEmpty() || contacto.isEmpty()
                || telefono.isEmpty() || email.isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe completar todos los campos.");
        }

        if (empresa.length() > 100 || contacto.length() > 100
                || telefono.length() > 30 || email.length() > 100) {
            throw new IllegalArgumentException(
                    "Uno de los textos supera el largo permitido.");
        }

        if (!email.contains("@") || email.startsWith("@")
                || email.endsWith("@")) {
            throw new IllegalArgumentException(
                    "El email no es valido.");
        }

        return new Proveedor(id, empresa, contacto, telefono, email);
    }
        public List<Proveedor> listarBajas(String busqueda) throws SQLException {
        return dao.listarBajas(busqueda.trim());
    }

    public void reactivar(int id) throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                    "Debe seleccionar un proveedor.");
        }

        dao.reactivar(id);
    }
}

