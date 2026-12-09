/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author estudiante
 */
public class Proveedor {

    private int id;
    private String empresa;
    private String contacto;
    private String telefono;
    private String email;

    public Proveedor(int id, String empresa, String contacto,
                     String telefono, String email) {
        this.id = id;
        this.empresa = empresa;
        this.contacto = contacto;
        this.telefono = telefono;
        this.email = email;
    }

    public int getId() { return id; }
    public String getEmpresa() { return empresa; }
    public String getContacto() { return contacto; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
}

