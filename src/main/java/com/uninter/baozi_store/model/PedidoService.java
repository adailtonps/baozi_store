package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.*;
import com.uninter.baozi_store.entity.Pedido;
import com.uninter.baozi_store.entity.Produto;
import com.uninter.baozi_store.exceptions.EstoqueInvalidoException;
import com.uninter.baozi_store.exceptions.NaoExistePedidoException;
import com.uninter.baozi_store.exceptions.NaoExisteProdutoException;
import com.uninter.baozi_store.exceptions.QuantidadeInvalidaException;
import com.uninter.baozi_store.repository.PedidoRepository;
import com.uninter.baozi_store.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Transactional
    public CriarPedidoResponseDto criarPedido(Long idProduto, CriarPedidoRequestDto criarPedidoRequestDto) {
        Produto produtoExist = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExisteProdutoException("Esse produto não existe"));

        if (criarPedidoRequestDto.getQuantidade() <= 0) {
            throw new QuantidadeInvalidaException("Quantidade invalida");
        }

        if (produtoExist.getEstoque() < criarPedidoRequestDto.getQuantidade() ) {
            throw new EstoqueInvalidoException("Estoque insuficiente");
        }

        Pedido pedido = new Pedido();

        pedido.setNome(produtoExist.getNome());
        pedido.setQuantidade(criarPedidoRequestDto.getQuantidade());
        BigDecimal precoTotal = produtoExist.getPreco().multiply(BigDecimal.valueOf(criarPedidoRequestDto.getQuantidade()));
        pedido.setPreco(precoTotal);
        pedido.setDescricao(criarPedidoRequestDto.getDescricao().orElse("Sem descricão"));

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return new CriarPedidoResponseDto(
                pedidoSalvo.getId(),
                pedidoSalvo.getNome(),
                pedidoSalvo.getPreco(),
                pedidoSalvo.getQuantidade(),
                pedidoSalvo.getDescricao()
        );
    }

    public CriarPedidoResponseDto consultarPorId(Long idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido).
                orElseThrow(() -> new NaoExistePedidoException("Pedido não encontrado!"));

        return new CriarPedidoResponseDto(
                pedido.getId(),
                pedido.getNome(),
                pedido.getPreco(),
                pedido.getQuantidade(),
                pedido.getDescricao()
        );
    }

    public List<CriarPedidoResponseDto> listarTodosPedidos() {
        List<Pedido> todosOsPedidos = pedidoRepository.findAll();

        return todosOsPedidos.stream()
                .map(pedidosCadastrados -> new CriarPedidoResponseDto(
                        pedidosCadastrados.getId(),
                        pedidosCadastrados.getNome(),
                        pedidosCadastrados.getPreco(),
                        pedidosCadastrados.getQuantidade(),
                        pedidosCadastrados.getDescricao()
                )
                ).toList();
    }

    @Transactional
    public void deletarPedido (Long idPedido) {
        if (!pedidoRepository.existsById(idPedido)) {
            throw new NaoExistePedidoException("Esse pedido não existe!");
        }
        pedidoRepository.deleteById(idPedido);
    }

    @Transactional
    public CriarPedidoResponseDto atualizarPedido(Long idPedido, AtualizarPedidoRequestDto atualizarPedidoRequestDto) {
        Pedido pedidoExist = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new NaoExistePedidoException("Esse pedido não existe!"));

        Produto produtoExist = produtoRepository.findById(atualizarPedidoRequestDto.getId())
                        .orElseThrow(()-> new NaoExisteProdutoException("Produto não encontrado!"));

        if(produtoExist.getEstoque() < atualizarPedidoRequestDto.getQuantidade() ) {
            throw new QuantidadeInvalidaException("Estoque invalido");
        }

        pedidoExist.setNome(produtoExist.getNome());
        pedidoExist.setQuantidade(atualizarPedidoRequestDto.getQuantidade());
        BigDecimal precoTotal = produtoExist.getPreco().multiply(BigDecimal.valueOf(atualizarPedidoRequestDto.getQuantidade()));
        pedidoExist.setPreco(precoTotal);
        pedidoExist.setDescricao(atualizarPedidoRequestDto.getDescricao().orElse("Sem descricao"));

        Pedido pedidoAtualizado = pedidoRepository.save(pedidoExist);

        return new CriarPedidoResponseDto(
                pedidoAtualizado.getId(),
                pedidoAtualizado.getNome(),
                pedidoAtualizado.getPreco(),
                pedidoAtualizado.getQuantidade(),
                pedidoAtualizado.getDescricao()
        );
    }

}
