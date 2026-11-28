package com.uninter.baozi_store.controller;

import com.uninter.baozi_store.dtos.CriarClienteRequestDto;
import com.uninter.baozi_store.dtos.CriarClienteResponseDto;
import com.uninter.baozi_store.dtos.DeleteMensagemDto;
import com.uninter.baozi_store.model.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {
    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<CriarClienteResponseDto> criarCliente(@Valid @RequestBody CriarClienteRequestDto criarClienteRequestDto){
        CriarClienteResponseDto cliente = clienteService.criarCliente(criarClienteRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cliente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriarClienteResponseDto> buscarCliente(@PathVariable Long id){
         CriarClienteResponseDto cliente = clienteService.listarClientePorId(id);
         return ResponseEntity.ok(cliente);

    }

    @GetMapping
    public ResponseEntity<List<CriarClienteResponseDto>>listarClientes(){
        List<CriarClienteResponseDto> clientes = clienteService.listarTodosClientes();
        return ResponseEntity.ok(clientes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCliente(@PathVariable Long id){
        clienteService.deletarClientePorId(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriarClienteResponseDto> atualizarCliente(@PathVariable Long id, @Valid @RequestBody CriarClienteRequestDto criarClienteRequestDto){
        CriarClienteResponseDto cliente = clienteService.atualizarClientePorId(id,criarClienteRequestDto);
        return ResponseEntity.ok(cliente);
    }


}
