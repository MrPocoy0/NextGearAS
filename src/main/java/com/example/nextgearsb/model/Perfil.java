package com.example.nextgearsb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "perfil")
public class Perfil {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    private String telefono;

    private String direccion;

    private String ciudad;

    public Perfil() {
    }

    public Perfil(Long id, Usuario usuario, String telefono, String direccion, String ciudad) {
        this.id = id;
        this.usuario = usuario;
        this.telefono = telefono;
        this.direccion = direccion;
        this.ciudad = ciudad;
    }

    //@Column(name = "codigo_postal")
    //private String codigoPostal;

    //private String pais;

    //@Column(name = "correo_universitario")
    //private String correoUniversitario;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    //public String getPais() {
      //  return pais;
    //}

    //public void setPais(String pais) {
      //  this.pais = pais;
    //}

    //public String getCodigoPostal() {
      //  return codigoPostal;
    //}

    //public void setCodigoPostal(String codigoPostal) {
      //  this.codigoPostal = codigoPostal;
    //}

    //public String getCorreoUniversitario() {
      //  return correoUniversitario;
    //}

    //public void setCorreoUniversitario(String correoUniversitario) {
      //  this.correoUniversitario = correoUniversitario;
    //}
}