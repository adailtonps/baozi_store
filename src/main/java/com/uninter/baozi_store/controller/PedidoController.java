package com.uninter.baozi_store.controller;

import com.uninter.baozi_store.dtos.AtualizarPedidoRequestDto;
import com.uninter.baozi_store.dtos.CriarPedidoRequestDto;
import com.uninter.baozi_store.dtos.CriarPedidoResponseDto;
import com.uninter.baozi_store.model.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pedido")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;

    @PostMapping("/{id}")
    public ResponseEntity<CriarPedidoResponseDto> criarPedido(@PathVariable Long idProduto, @Valid @RequestBody CriarPedidoRequestDto criarPedidoRequestDto){
        CriarPedidoResponseDto pedido = pedidoService.criarPedido(idProduto, criarPedidoRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedido);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriarPedidoResponseDto> listarPedidoPorId(@PathVariable Long id){
        CriarPedidoResponseDto pedido = pedidoService.consultarPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @GetMapping
    public ResponseEntity<List<CriarPedidoResponseDto>> listarPedidos(){
        List<CriarPedidoResponseDto> pedidos = pedidoService.listarTodosPedidos();
        return ResponseEntity.ok(pedidos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarPedido(@PathVariable Long id){
        pedidoService.deletarPedido(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriarPedidoResponseDto> atualizarPedido(@PathVariable Long id,@Valid @RequestBody AtualizarPedidoRequestDto atualizarPedidoRequestDto){
        CriarPedidoResponseDto pedido = pedidoService.atualizarPedido(id, atualizarPedidoRequestDto);
        return ResponseEntity.ok(pedido);

    }
}
