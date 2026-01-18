package com.login.ejemploV2;

import com.login.ejemploV2.entity.Usuario;
import com.login.ejemploV2.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class EjemploV2Application implements CommandLineRunner {

    @Autowired
    private UsuarioService usuarioService;

    public static void main(String[] args) {
        SpringApplication.run(EjemploV2Application.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("=== INICIO DEL TEST DE CONEXIÓN Y CRUD ===\n");

        // 1 Test de conexión
        System.out.println("Test de conexión: La aplicación se ha iniciado correctamente.\n");

        // 2 Crear usuarios de prueba
        List<Usuario> usuarios = new ArrayList<>();
        usuarios.add(Usuario.builder().username("admin").email("admin@email.com").password("1234").build());
        usuarios.add(Usuario.builder().username("marcos").email("marcos@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("ana").email("ana@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("jose").email("jose@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("ismael").email("ismael@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("sandra").email("sandra@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("perico").email("perico@email.com").password("123456").build());
        usuarios.add(Usuario.builder().username("alejandro").email("alejandro@email.com").password("123456").build());

        usuarios.forEach(u -> {
            try {
                usuarioService.crearUsuario(u);
                System.out.println("Usuario '" + u.getUsername() + "' creado correctamente.");
            } catch (IllegalArgumentException e) {
                System.out.println("Aviso al crear '" + u.getUsername() + "': " + e.getMessage());
            }
        });


        // 3 Listar usuarios activos
        try {
            System.out.println("\nUsuarios activos:");
            usuarioService.findByActivoTrue().forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al listar usuarios activos: " + e.getMessage());
        }

        // 4 Buscar por username
        try {
            Usuario marcos = usuarioService.findByUsername("marcos");
            System.out.println("\nUsuario encontrado por username: " + marcos);
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al buscar 'marcos': " + e.getMessage());
        }

        // 5 Actualizar usuario
        try {
            Usuario marcos = usuarioService.findByUsername("marcos");
            usuarioService.updateEmail(marcos.getId(), "marcospalomo@email.com");
            System.out.println("Email de 'marcos' actualizado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al actualizar email de 'marcos': " + e.getMessage());
        }

        // 6 Desactivar usuario (borrado lógico)
        try {
            Usuario marcos = usuarioService.findByUsername("marcos");
            usuarioService.desactivarUsuario(marcos.getId());
            System.out.println("Usuario 'marcos' desactivado correctamente (borrado lógico).");
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al desactivar 'marcos': " + e.getMessage());
        }

        // 7 Eliminar usuario (borrado físico)
        try {
            Usuario admin = usuarioService.findByUsername("admin");
            usuarioService.deleteById(admin.getId());
            System.out.println("Usuario 'admin' eliminado correctamente (borrado físico).");
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al eliminar 'admin': " + e.getMessage());
        }

        // 8 Listar todos los usuarios finales
        try {
            System.out.println("\nLista final de usuarios:");
            usuarioService.findAll().forEach(System.out::println);
        } catch (IllegalArgumentException e) {
            System.out.println("Aviso al listar todos los usuarios: " + e.getMessage());
        }

        System.out.println("\n=== FIN DEL TEST DE CONEXIÓN Y CRUD ===");
    }
}
