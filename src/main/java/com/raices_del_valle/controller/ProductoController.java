package com.raices_del_valle.controller;


import com.raices_del_valle.dto.request.ProductoRequestDTO;
import com.raices_del_valle.dto.response.ProductoResponseDTO;
import com.raices_del_valle.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Products", description = "Catálogo, filtros, ordenamiento y gestión de productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    //para ADMIN
    @Operation(summary = "Crear un nuevo producto (Admin)")
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> guardarProducto(
            @RequestBody ProductoRequestDTO productoDTO) {

        ProductoResponseDTO productoGuardado =
                productoService.guardarProducto(productoDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productoGuardado);
    }

    @Operation(summary = "Listar todos los productos")
    @GetMapping
    public ResponseEntity<List<ProductoResponseDTO>> listarProductos() {

        return ResponseEntity.ok(productoService.listarProductos());
    }

    @Operation(summary = "Obtener producto por ID")
    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> buscarProductoPorId(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                productoService.buscarProductoPorId(id)
        );
    }

    //buscar por nombre - para catalogo
    @Operation(summary = "Buscar productos por nombre")
    @GetMapping("/buscar")
    public ResponseEntity<List<ProductoResponseDTO>> buscarPorNombre(
            @RequestParam String nombre) {

        return ResponseEntity.ok(
                productoService.buscarPorNombre(nombre)
        );
    }

    @Operation(summary = "Actualizar un producto existente (Admin)")
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDTO> actualizarProducto(
            @PathVariable Integer id,
            @RequestBody ProductoRequestDTO productoDTO) {

        return ResponseEntity.ok(
                productoService.actualizarProducto(id, productoDTO)
        );
    }

    @Operation(summary = "Eliminar un producto por ID (Admin)")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarProducto(
            @PathVariable Integer id) {

        productoService.eliminarProducto(id);

        //return ResponseEntity.noContent().build();
        return ResponseEntity.ok("El producto fue eliminado correctamente.");
    }

    @Operation(summary = "Filtrar productos por categoría")
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<ProductoResponseDTO>> filtrarPorCategoria(
            @PathVariable String categoria) {

        return ResponseEntity.ok(
                productoService.filtrarPorCategoria(categoria)
        );
    }

    @Operation(summary = "Listar productos ordenados de mayor a menor precio")
    @GetMapping("/mayor-precio")
    public ResponseEntity<List<ProductoResponseDTO>> ordenarPorMayorPrecio() {

        return ResponseEntity.ok(
                productoService.ordenarPorMayorPrecio()
        );
    }

    @Operation(summary = "Listar productos ordenados de menor a mayor precio")
    @GetMapping("/menor-precio")
    public ResponseEntity<List<ProductoResponseDTO>> ordenarPorMenorPrecio() {

        return ResponseEntity.ok(
                productoService.ordenarPorMenorPrecio()
        );
    }
}
