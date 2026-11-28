package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.CriarProdutoRequestDTO;
import com.uninter.baozi_store.dtos.CriarProdutoResponseDto;
import com.uninter.baozi_store.dtos.ProdutoResponseDto;
import com.uninter.baozi_store.entity.Produto;
import com.uninter.baozi_store.exceptions.JaExisteProdutoException;
import com.uninter.baozi_store.exceptions.NaoExistePedidoException;
import com.uninter.baozi_store.exceptions.NaoExisteProdutoException;
import com.uninter.baozi_store.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    @Transactional
    public CriarProdutoResponseDto criarProduto(CriarProdutoRequestDTO criarProdutoDTO) {
        String nome = criarProdutoDTO.getNome().toUpperCase().trim();
        if (produtoRepository.existsByNome(nome)) {
            throw new JaExisteProdutoException("Produto ja existe");
        }

        Produto produto = new Produto();

        produto.setNome(nome);
        produto.setPreco(criarProdutoDTO.getPreco());
        produto.setEstoque(criarProdutoDTO.getEstoque());

        Produto produtoCadastrado = produtoRepository.save(produto);

        return new CriarProdutoResponseDto(
                produtoCadastrado.getId(),
                produtoCadastrado.getNome(),
                produtoCadastrado.getPreco(),
                produtoCadastrado.getEstoque()
        );
    }

    public List<ProdutoResponseDto> listarProdutos(){
        List<Produto> produtos = produtoRepository.findAll();

        return produtos.stream()
                .map(prodCadastrado -> new ProdutoResponseDto(
                        prodCadastrado.getId(),
                        prodCadastrado.getNome(),
                        prodCadastrado.getPreco(),
                        prodCadastrado.getEstoque()
                ))
                .toList();
    }

    public CriarProdutoResponseDto listarProdutoPorId(Long idProduto){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExisteProdutoException("Produto não econtrado"));

        return new CriarProdutoResponseDto(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getEstoque()
        );
    }

    @Transactional
    public void deletarProdutoPorId(Long idProduto){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExistePedidoException("Produto não encontrado"));

        produtoRepository.delete(produto);
    }

    @Transactional
    public CriarProdutoResponseDto atualizarProdutoPorId(Long idProduto, CriarProdutoRequestDTO criarProdutoDTO){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExistePedidoException("Produto não econtrado"));

        produto.setNome(criarProdutoDTO.getNome().toUpperCase().trim());
        produto.setPreco(criarProdutoDTO.getPreco());
        produto.setEstoque(criarProdutoDTO.getEstoque());

        Produto produtoAtualizado =  produtoRepository.save(produto);

        return new CriarProdutoResponseDto(
                produtoAtualizado.getId(),
                produtoAtualizado.getNome(),
                produtoAtualizado.getPreco(),
                produtoAtualizado.getEstoque()
        );
    }
}
