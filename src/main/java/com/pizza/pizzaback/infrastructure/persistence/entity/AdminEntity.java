package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "admins", uniqueConstraints = {
        @UniqueConstraint(name = "uk_admin_usuario", columnNames = {"usuario"})
})
public class AdminEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String usuario;

    @Column(nullable = false, length = 200)
    private String password;

    @Column(length = 150)
    private String nombres;

    @Column(length = 50)
    private String rol;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}
