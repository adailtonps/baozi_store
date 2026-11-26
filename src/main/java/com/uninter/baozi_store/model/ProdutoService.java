package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.CriarProdutoRequestDTO;
import com.uninter.baozi_store.dtos.CriarProdutoResponseDto;
import com.uninter.baozi_store.dtos.DeleteMensagemDto;
import com.uninter.baozi_store.dtos.ProdutoResponseDto;
import com.uninter.baozi_store.entity.Produto;
import com.uninter.baozi_store.exceptions.JaExisteProdutoException;
import com.uninter.baozi_store.exceptions.NaoExistePedidoException;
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
        if (produtoRepository.existsByNome(criarProdutoDTO.getNome())) {
            throw new JaExisteProdutoException("Produto ja existe");
        }

        Produto produto = new Produto();

        produto.setNome(criarProdutoDTO.getNome().toUpperCase().trim());
        produto.setPreco(criarProdutoDTO.getPreco());
        produto.setEstoque(criarProdutoDTO.getEstoque());
        produto.setDescricao(criarProdutoDTO.getDescricao().toUpperCase());

        Produto produtoCadastrado = produtoRepository.save(produto);

        return new CriarProdutoResponseDto(
                produtoCadastrado.getId(),
                produtoCadastrado.getNome(),
                produtoCadastrado.getPreco(),
                produtoCadastrado.getEstoque(),
                produtoCadastrado.getDescricao()
        );
    }

    public List<ProdutoResponseDto> listarProdutos(){
        List<Produto> produtoExist = produtoRepository.findAll();

        return produtoExist.stream()
                .map(prodCadastrado -> new ProdutoResponseDto(
                        prodCadastrado.getId(),
                        prodCadastrado.getNome(),
                        prodCadastrado.getPreco(),
                        prodCadastrado.getEstoque(),
                        prodCadastrado.getDescricao()
                ))
                .toList();
    }

    public CriarProdutoResponseDto listarProdutoPorId(Long idProduto){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExistePedidoException("Produto não econtrado"));

        return new CriarProdutoResponseDto(
                produto.getId(),
                produto.getNome(),
                produto.getPreco(),
                produto.getEstoque(),
                produto.getDescricao()
        );
    }

    @Transactional
    public DeleteMensagemDto deletarProdutoPorId(Long idProduto){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExistePedidoException("Produto não encontrado"));

        produtoRepository.delete(produto);
        return new DeleteMensagemDto("Produto deletado com sucesso");
    }

    @Transactional
    public CriarProdutoResponseDto atualizarProdutoPorId(Long idProduto, CriarProdutoRequestDTO criarProdutoDTO){
        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExistePedidoException("Produto não econtrado"));

        produto.setNome(criarProdutoDTO.getNome().toUpperCase().trim());
        produto.setPreco(criarProdutoDTO.getPreco());
        produto.setEstoque(criarProdutoDTO.getEstoque());
        produto.setDescricao(criarProdutoDTO.getDescricao().toUpperCase());

        Produto produtoAtualizado =  produtoRepository.save(produto);

        return new CriarProdutoResponseDto(
                produtoAtualizado.getId(),
                produtoAtualizado.getNome(),
                produtoAtualizado.getPreco(),
                produtoAtualizado.getEstoque(),
                produtoAtualizado.getDescricao()
        );
    }
}
