package com.raices_del_valle.controller;

import com.raices_del_valle.dto.usuario.ActualizarPerfilRequestDTO;
import com.raices_del_valle.dto.usuario.CambiarContrasenaRequestDTO;
import com.raices_del_valle.dto.usuario.UsuarioResponseDTO;
import com.raices_del_valle.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@Tag(name = "Users", description = "Gestión de perfil, contraseña y administración de usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Operation(summary = "Obtener usuario por ID")
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(usuarioService.obtenerPorId(id));
    }

    @Operation(summary = "Actualizar perfil de usuario")
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> actualizarPerfil(
            @PathVariable Integer id,
            @Valid @RequestBody ActualizarPerfilRequestDTO request) {
        return ResponseEntity.ok(usuarioService.actualizarPerfil(id, request));
    }

    @Operation(summary = "Cambiar contraseña de usuario")
    @PatchMapping("/{id}/contrasena")
    public ResponseEntity<Void> cambiarContrasena(
            @PathVariable Integer id,
            @Valid @RequestBody CambiarContrasenaRequestDTO request) {
        usuarioService.cambiarContrasena(id, request);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Desactivar cuenta de usuario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarCuenta(@PathVariable Integer id) {
        usuarioService.desactivarCuenta(id);
        return ResponseEntity.noContent().build();
    }

    /*
     * Admin endpoints
     */

    @Operation(summary = "Listar todos los usuarios (Admin)")
    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> listarUsuarios() {
        return ResponseEntity.ok(usuarioService.listarUsuarios());
    }

    @Operation(summary = "Activar o desactivar estado de usuario (Admin)")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<UsuarioResponseDTO> cambiarEstado(
            @PathVariable Integer id,
            @RequestParam Boolean estado) {
        return ResponseEntity.ok(usuarioService.cambiarEstado(id, estado));
    }
}
