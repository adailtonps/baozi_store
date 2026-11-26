package com.uninter.baozi_store.model;

import com.uninter.baozi_store.dtos.CriarClienteRequestDto;
import com.uninter.baozi_store.dtos.CriarClienteResponseDto;
import com.uninter.baozi_store.dtos.CriarProdutoResponseDto;
import com.uninter.baozi_store.dtos.DeleteMensagemDto;
import com.uninter.baozi_store.entity.Cliente;
import com.uninter.baozi_store.exceptions.ClienteNaoEncontradoException;
import com.uninter.baozi_store.repository.ClienteRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public CriarClienteResponseDto criarCliente(CriarClienteRequestDto criarClienteRequestDto) {
        Cliente cliente = new Cliente();

        cliente.setNome(criarClienteRequestDto.getNome());
        cliente.setClienteDesde(LocalDate.now());

        Cliente clienteSalvo = clienteRepository.save(cliente);

        return new CriarClienteResponseDto(
                clienteSalvo.getId(),
                clienteSalvo.getNome(),
                clienteSalvo.getClienteDesde()
        );
    }

    public CriarClienteResponseDto listarClientePorId(Long idCliente){
        Cliente clienteExist = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        return new CriarClienteResponseDto(
                clienteExist.getId(),
                clienteExist.getNome(),
                clienteExist.getClienteDesde()
        );
    }

    public List<CriarClienteResponseDto> listarTodosClientes(){
        List<Cliente> clientes = clienteRepository.findAll();
        return clientes.stream()
                .map(todosClientes -> new CriarClienteResponseDto(
                        todosClientes.getId(),
                        todosClientes.getNome(),
                        todosClientes.getClienteDesde()
                )).toList();
    }

    @Transactional
    public DeleteMensagemDto deletarClientePorId(Long idCliente){
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado!"));

        clienteRepository.delete(cliente);
        return new DeleteMensagemDto("Cliente deletado com sucesso!");
    }

    @Transactional
    public CriarClienteResponseDto atualizarClientePorId(Long idCliente, CriarClienteRequestDto criarClienteRequestDto){
        Cliente cliente = clienteRepository.findById(idCliente)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado!"));

        cliente.setNome(criarClienteRequestDto.getNome());

        Cliente clienteAtualizado = clienteRepository.save(cliente);

        return new  CriarClienteResponseDto(
                clienteAtualizado.getId(),
                clienteAtualizado.getNome(),
                clienteAtualizado.getClienteDesde()
        );
    }

}
