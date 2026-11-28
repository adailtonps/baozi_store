package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.*;
import com.uninter.baozi_store.entity.Cliente;
import com.uninter.baozi_store.entity.Pedido;
import com.uninter.baozi_store.entity.Produto;
import com.uninter.baozi_store.exceptions.*;
import com.uninter.baozi_store.repository.ClienteRepository;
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

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public CriarPedidoResponseDto criarPedido(CriarPedidoRequestDto dto) {
        if (dto.getQuantidade() <= 0) {
            throw new QuantidadeInvalidaException("Quantidade invalida");
        }
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(( ) -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        Produto produtoExist = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new NaoExisteProdutoException("Esse produto não existe"));

        if (produtoExist.getEstoque() < dto.getQuantidade() ) {
            throw new EstoqueInvalidoException("Estoque insuficiente");
        }

        Pedido pedido = new Pedido();

        pedido.setCliente(cliente);
        pedido.setProduto(produtoExist);
        pedido.setQuantidade(dto.getQuantidade());

        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        return new CriarPedidoResponseDto(
                pedidoSalvo.getId(),
                pedidoSalvo.getCliente().getId(),
                pedidoSalvo.getProduto().getId(),
                pedidoSalvo.getQuantidade()
        );
    }

    public CriarPedidoResponseDto consultarPorId(Long idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido).
                orElseThrow(() -> new NaoExistePedidoException("Pedido não encontrado!"));

        return new CriarPedidoResponseDto(
                pedido.getId(),
                pedido.getCliente().getId(),
                pedido.getProduto().getId(),
                pedido.getQuantidade()
        );
    }

    public List<CriarPedidoResponseDto> listarTodosPedidos() {
        List<Pedido> todosOsPedidos = pedidoRepository.findAll();

        return todosOsPedidos.stream()
                .map(pedidosCadastrados -> new CriarPedidoResponseDto(
                        pedidosCadastrados.getId(),
                        pedidosCadastrados.getCliente().getId(),
                        pedidosCadastrados.getProduto().getId(),
                        pedidosCadastrados.getQuantidade()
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
    public CriarPedidoResponseDto atualizarPedido(Long idPedido, AtualizarPedidoRequestDto dto) {
        Pedido pedidoExist = pedidoRepository.findById(idPedido)
                .orElseThrow(() -> new NaoExistePedidoException("Esse pedido não existe!"));

        Produto produtoExist = produtoRepository.findById(dto.getProdutoid())
                        .orElseThrow(()-> new NaoExisteProdutoException("Produto não encontrado!"));

        if (dto.getQuantidade() <= 0) {
            throw new QuantidadeInvalidaException("Quantidade inválida");
        }

        if(produtoExist.getEstoque() < dto.getQuantidade() ) {
            throw new EstoqueInvalidoException("Estoque invalido");
        }

        pedidoExist.setQuantidade(dto.getQuantidade());
        pedidoExist.setProduto(produtoExist);
        Pedido pedidoAtualizado = pedidoRepository.save(pedidoExist);

        return new CriarPedidoResponseDto(
                pedidoAtualizado.getId(),
                pedidoAtualizado.getCliente().getId(),
                pedidoAtualizado.getProduto().getId(),
                pedidoAtualizado.getQuantidade()
        );
    }

}
