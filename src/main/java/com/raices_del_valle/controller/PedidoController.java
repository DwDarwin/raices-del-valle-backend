package com.raices_del_valle.controller;

import com.raices_del_valle.dto.request.EstadoPedidoRequestDTO;
import com.raices_del_valle.dto.request.PedidoRequestDTO;
import com.raices_del_valle.dto.response.PedidoResponseDTO;
import com.raices_del_valle.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Tag(name = "Orders", description = "Creación, consulta, actualización de estado y eliminación de pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    @Operation(summary = "Crear un nuevo pedido")
    @PostMapping
    public ResponseEntity<PedidoResponseDTO> crearPedido(@Valid @RequestBody PedidoRequestDTO request) {
        PedidoResponseDTO creado = pedidoService.crearPedido(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Listar todos los pedidos")
    @GetMapping
    public ResponseEntity<List<PedidoResponseDTO>> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }

    @Operation(summary = "Obtener pedido por ID")
    @GetMapping("/{id}")
    public ResponseEntity<PedidoResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @Operation(summary = "Buscar pedido por código")
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<PedidoResponseDTO> buscarPorCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(pedidoService.buscarPorCodigo(codigo));
    }

    @Operation(summary = "Actualizar el estado de un pedido")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoResponseDTO> actualizarEstado(
            @PathVariable Integer id,
            @Valid @RequestBody EstadoPedidoRequestDTO request) {

        PedidoResponseDTO actualizado =
                pedidoService.actualizarEstado(id, request.getEstado());

        return ResponseEntity.ok(actualizado);
    }

    @Operation(summary = "Eliminar un pedido por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable Integer id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}