package org.example.apivendah2.service;

import org.example.apivendah2.model.Funcionario;
import org.example.apivendah2.model.Venda;
import org.example.apivendah2.repository.VendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class VendaService {
    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private RestTemplate restTemplate;

    private final String urlFuncionario = "http://localhost:8081/funcionarios/";

    public List<Venda> findAll() { return vendaRepository.findAll(); }
    public Optional<Venda> findById(Long id) { return vendaRepository.findById(id); }

    public Venda save(Venda venda) {
        buscarFuncionarioEColocarNaVenda(venda);
        Double total = venda.getValorProduto() * venda.getQtd();
        venda.setValorTotalVenda(total);
        return vendaRepository.save(venda);
    }

    public Venda update(Long id, Venda vendaAtualizada) {
        Optional<Venda> vendaExistente = vendaRepository.findById(id);
        if (vendaExistente.isPresent()) {
            Venda venda = vendaExistente.get();
            venda.setDescricao(vendaAtualizada.getDescricao());
            venda.setDataVenda(vendaAtualizada.getDataVenda());
            venda.setNomeProduto(vendaAtualizada.getNomeProduto());
            venda.setValorProduto(vendaAtualizada.getValorProduto());
            venda.setQtd(vendaAtualizada.getQtd());
            venda.setFuncionarioId(vendaAtualizada.getFuncionarioId());
            buscarFuncionarioEColocarNaVenda(venda);
            Double total = vendaAtualizada.getValorProduto() * vendaAtualizada.getQtd();
            venda.setValorTotalVenda(total);
            return vendaRepository.save(venda);
        }
        return null;
    }

    public void delete(Long id) { vendaRepository.deleteById(id); }

    private void buscarFuncionarioEColocarNaVenda(Venda venda) {
        if (venda.getFuncionarioId() == null) {
            throw new RuntimeException("Informe o funcionarioId na venda.");
        }
        try {
            Funcionario funcionario = restTemplate.getForObject(urlFuncionario + venda.getFuncionarioId(), Funcionario.class);
            if (funcionario == null || funcionario.getId() == null) {
                throw new RuntimeException("Funcionário não encontrado.");
            }
            venda.setFuncionario(funcionario);
        } catch (HttpClientErrorException.NotFound e) {
            throw new RuntimeException("Funcionário não encontrado.");
        } catch (ResourceAccessException e) {
            throw new RuntimeException("API de Funcionários indisponível.");
        }
    }
}
