package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.CriarPedidoRequestDto;
import com.uninter.baozi_store.dtos.CriarPedidoResponseDto;
import com.uninter.baozi_store.dtos.DeleteMensagemDto;
import com.uninter.baozi_store.dtos.ProdutoComprarDto;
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
    public CriarPedidoResponseDto criarPedido(Long idProduto, int quantidade, Optional<String> descricao) {
        Produto produtoExist = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new NaoExisteProdutoException("Esse produto não existe"));

        if (quantidade <= 0) {
            throw new QuantidadeInvalidaException("Quantidade invalida");
        }

        if (produtoExist.getEstoque() < quantidade) {
            throw new EstoqueInvalidoException("Estoque insuficiente");
        }

        Pedido pedido = new Pedido();

        pedido.setNome(produtoExist.getNome());
        pedido.setQuantidade(quantidade);
        BigDecimal precoTotal = produtoExist.getPreco().multiply(BigDecimal.valueOf(quantidade));
        pedido.setPreco(precoTotal);
        pedido.setDescricao(descricao.orElse("Sem descricão"));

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
    public DeleteMensagemDto deletarPedido (Long idPedido) {
        if (!pedidoRepository.existsById(idPedido)) {
            throw new NaoExistePedidoException("Esse pedido não existe!");
        }
        pedidoRepository.deleteById(idPedido);

        return new DeleteMensagemDto("Pedido deletado com sucesso!");
    }

    @Transactional
    public CriarPedidoResponseDto atualizarPedido(Long idPedido, CriarPedidoRequestDto criarPedidoRequestDto) {
        Pedido pedidoExist = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new NaoExistePedidoException("Esse pedido não existe!"));

        pedidoExist.setNome(criarPedidoRequestDto.getNome());
        int quantidadeTotal =  criarPedidoRequestDto.getQuantidade();
        pedidoExist.setQuantidade(quantidadeTotal);
        pedidoExist.setPreco(criarPedidoRequestDto.getPreco().multiply(BigDecimal.valueOf(quantidadeTotal)));
        pedidoExist.setDescricao(criarPedidoRequestDto.getDescricao());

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
