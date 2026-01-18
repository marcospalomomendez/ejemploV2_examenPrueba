package com.login.ejemploV2.service;

import com.login.ejemploV2.entity.Usuario;
import com.login.ejemploV2.repository.UsuarioRepository;
import org.hibernate.boot.internal.Target;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

      //===============================//
     //          C R E A T E          //
    //===============================//
    @Transactional
    public Usuario crearUsuario(Usuario usuario){
        if (usuarioRepository.existsByUsername(usuario.getUsername())){
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }
        if (usuarioRepository.existsByEmail(usuario.getEmail())){
            throw new IllegalArgumentException("El email ya existe");
        }
        usuario.hashPassword();
        return usuarioRepository.save(usuario);
    }

      //===============================//
     //            R E A D            //
    //===============================//
    @Transactional(readOnly = true)
    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Usuario findById (Long id){
        Optional<Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isPresent()){
            return usuario.get();
        }else{
            throw new IllegalArgumentException("Usuario no encontrado");
        }
    }
    @Transactional(readOnly = true)
    public Usuario findByUsername(String username){
        Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
        if (usuario.isPresent()){
            return usuario.get();
        }else{
            throw new IllegalArgumentException("Usuario no encontrado por el username");
        }
    }
    @Transactional(readOnly = true)
    public Usuario findByEmail(String email){
        Optional<Usuario> usuario = usuarioRepository.findByEmail(email);
        if (usuario.isPresent()){
            return usuario.get();
        }else{
            throw new IllegalArgumentException("Usuario no encontrado por el email");
        }
    }
    @Transactional(readOnly = true)
    public List<Usuario> findByActivoTrue(){
        List<Usuario> usuarios = usuarioRepository.findByActivoTrue();
        if (usuarios.isEmpty()){
            throw new IllegalArgumentException("Usuario no encontrado");
        }else {
            return usuarios;
        }

    }
      //===============================//
     //          U P D A T E          //
    //===============================//
    @Transactional
    public Usuario updateEmail(Long id, String email){
        if (!usuarioRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        Usuario usuario = findById(id);
        usuario.setEmail(email);
        return usuarioRepository.save(usuario);
    }
      //================================//
     //     D E L E T E  FÍSICO        //
    // ===============================//
    @Transactional
    public void deleteById(Long id){
        if (!usuarioRepository.existsById(id)){
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        usuarioRepository.deleteById(id);
    }

      //================================//
     //     D E L E T E  LÓGICO        //
    //================================//
    @Transactional
    public Usuario desactivarUsuario(Long id){
        if (!usuarioRepository.existsById(id)){
            throw new IllegalArgumentException("Usuario no encontrado");
        }
        Usuario usuario = findById(id);
        usuario.setActivo(false);
        return usuarioRepository.save(usuario);

    }
}
