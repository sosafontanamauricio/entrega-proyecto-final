package com.techlab.ecommerce.controller;

import com.techlab.ecommerce.dto.PedidoRequest;
import com.techlab.ecommerce.excepciones.StockInsuficienteException;
import com.techlab.ecommerce.model.Pedido;
import com.techlab.ecommerce.service.PedidoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/pedidos")
    public ResponseEntity<Pedido> crearPedido(@RequestBody PedidoRequest request) {
        Pedido creado = pedidoService.crearPedido(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/pedidos")
    public List<Pedido> listarTodos() {
        return pedidoRepositoryListar();
    }

    private List<Pedido> pedidoRepositoryListar() {
        return pedidoService.listarTodos();
    }

    @GetMapping("/usuarios/{usuarioId}/pedidos")
    public List<Pedido> listarPorUsuario(@PathVariable Long usuarioId) {
        return pedidoService.listarPorUsuario(usuarioId);
    }

    @ExceptionHandler(StockInsuficienteException.class)
    public ResponseEntity<?> manejarStockInsuficiente(StockInsuficienteException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", ex.getMessage()));
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<?> manejarArgumentoInvalido(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("mensaje", ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> manejarErrorGeneral(Exception ex) {
        ex.printStackTrace();
        String detalle = ex.getClass().getSimpleName() + ": " +
                (ex.getMessage() != null ? ex.getMessage() : "Sin detalle");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("mensaje", detalle));
    }
}