package com.login.ejemploV2.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Usuario {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,unique = true,length = 50)
    private String username;

    @Column(nullable = false,unique = true,length = 100)
    private String email;

    @Column(nullable = false,length = 255)
    private String password;

    @Column(nullable = false)
    private boolean activo;

    @Column(name = "creacion_dh")
    private LocalDateTime creacion_dh;

    @Column(name = "ultima_actualizacion")
    private LocalDateTime ultima_actualizacion;

    @PrePersist
    public void onCreate() {
        this.activo = true;
        this.creacion_dh = LocalDateTime.now();
        this.ultima_actualizacion = LocalDateTime.now();
        hashPassword();
    }

    @PreUpdate
    public void onUpdate() {
        this.ultima_actualizacion = LocalDateTime.now();
        hashPassword();
    }

    public void hashPassword() {
        if (this.password != null && this.password.startsWith("$2a$")) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            this.password = encoder.encode(this.password);
        }
    }

    public boolean verificarPassword(String newPassword){
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(newPassword, this.password);
    }

}
