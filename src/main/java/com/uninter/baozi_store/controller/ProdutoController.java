package com.uninter.baozi_store.controller;

import com.uninter.baozi_store.dtos.CriarProdutoRequestDTO;
import com.uninter.baozi_store.dtos.CriarProdutoResponseDto;
import com.uninter.baozi_store.dtos.ProdutoResponseDto;
import com.uninter.baozi_store.model.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {
    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<CriarProdutoResponseDto> criarProduto(@Valid @RequestBody CriarProdutoRequestDTO criarProdutoRequestDTO){
        CriarProdutoResponseDto produto =  produtoService.criarProduto(criarProdutoRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoResponseDto>> buscarProduto(){
        List<ProdutoResponseDto> produtos = produtoService.listarProdutos();
        return ResponseEntity.ok(produtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CriarProdutoResponseDto> buscarProdutoPorId(@PathVariable Long id){
        CriarProdutoResponseDto produto = produtoService.listarProdutoPorId(id);
        return ResponseEntity.ok(produto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagarProduto(@PathVariable Long id){
        produtoService.deletarProdutoPorId(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CriarProdutoResponseDto> atualizarPorId(@PathVariable Long id, @Valid @RequestBody CriarProdutoRequestDTO criarProdutoRequestDTO){
        CriarProdutoResponseDto produto = produtoService.atualizarProdutoPorId(id, criarProdutoRequestDTO);
        return  ResponseEntity.ok(produto);
    }


}
