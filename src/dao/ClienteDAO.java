/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
    package dao;

import conexion.Conexion;
import modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    public void agregar(Cliente c) throws SQLException {

        String sql = "INSERT INTO clientes "
                + "(nombre, email, telefono) VALUES (?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getTelefono());
            ps.executeUpdate();
        }
    }

    public List<Cliente> listar(String busqueda) throws SQLException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes WHERE "
                + "(CAST(id AS CHAR) LIKE ? "
                + "OR nombre LIKE ? "
                + "OR email LIKE ? "
                + "OR telefono LIKE ?) "
                + "AND activo = 1 "
                + "ORDER BY id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + busqueda + "%";
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("telefono")));
                }
            }
        }

        return lista;
    }

    public void modificar(Cliente c) throws SQLException {

        String sql = "UPDATE clientes SET "
                + "nombre=?, email=?, telefono=? WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getEmail());
            ps.setString(3, c.getTelefono());
            ps.setInt(4, c.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {

        String sql = "UPDATE clientes SET activo = 0 WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
        public List<Cliente> listarBajas(String busqueda) throws SQLException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes WHERE "
                + "(CAST(id AS CHAR) LIKE ? "
                + "OR nombre LIKE ? "
                + "OR email LIKE ? "
                + "OR telefono LIKE ?) "
                + "AND activo = 0 "
                + "ORDER BY id";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + busqueda + "%";
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, filtro);
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Cliente(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("email"),
                            rs.getString("telefono")));
                }
            }
        }

        return lista;
    }

    public void reactivar(int id) throws SQLException {

        String sql = "UPDATE clientes SET activo = 1 WHERE id=?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
    
}

