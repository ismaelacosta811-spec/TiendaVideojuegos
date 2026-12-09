/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.Conexion;
import modelo.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {

    public void agregar(Proveedor p) throws SQLException {

        String sql = "INSERT INTO proveedores "
                + "(empresa, contacto, telefono, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getEmpresa());
            ps.setString(2, p.getContacto());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmail());
            ps.executeUpdate();
        }
    }

    public List<Proveedor> listar(String busqueda) throws SQLException {

        List<Proveedor> lista = new ArrayList<>();

        String sql = "SELECT * FROM proveedores WHERE "
                + "(CAST(id AS CHAR) LIKE ? "
                + "OR empresa LIKE ? "
                + "OR contacto LIKE ? "
                + "OR telefono LIKE ? "
                + "OR email LIKE ?) "
                + "AND activo = 1 "
                + "ORDER BY id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + busqueda + "%";
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Proveedor(
                            rs.getInt("id"),
                            rs.getString("empresa"),
                            rs.getString("contacto"),
                            rs.getString("telefono"),
                            rs.getString("email")));
                }
            }
        }

        return lista;
    }

    public void modificar(Proveedor p) throws SQLException {

        String sql = "UPDATE proveedores SET "
                + "empresa=?, contacto=?, telefono=?, email=? "
                + "WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getEmpresa());
            ps.setString(2, p.getContacto());
            ps.setString(3, p.getTelefono());
            ps.setString(4, p.getEmail());
            ps.setInt(5, p.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {

        String sql = "UPDATE proveedores SET activo = 0 WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLIntegrityConstraintViolationException e) {
            throw new IllegalArgumentException(
                    "No se puede eliminar: el proveedor tiene "
                    + "compras registradas.");
        }
    }
        public List<Proveedor> listarBajas(String busqueda) throws SQLException {

        List<Proveedor> lista = new ArrayList<>();

        String sql = "SELECT * FROM proveedores WHERE "
                + "(CAST(id AS CHAR) LIKE ? "
                + "OR empresa LIKE ? "
                + "OR contacto LIKE ? "
                + "OR telefono LIKE ? "
                + "OR email LIKE ?) "
                + "AND activo = 0 "
                + "ORDER BY id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + busqueda + "%";
            for (int i = 1; i <= 5; i++) {
                ps.setString(i, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Proveedor(
                            rs.getInt("id"),
                            rs.getString("empresa"),
                            rs.getString("contacto"),
                            rs.getString("telefono"),
                            rs.getString("email")));
                }
            }
        }

        return lista;
    }

    public void reactivar(int id) throws SQLException {

        String sql = "UPDATE proveedores SET activo = 1 WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
    
