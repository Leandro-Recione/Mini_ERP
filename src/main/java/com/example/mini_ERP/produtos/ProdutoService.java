package com.example.mini_ERP.produtos;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// Service: onde ficam as regras de negócio
@Service
public class ProdutoService {

    private final ProdutoRepository repository;

    // O Spring entrega o repository aqui (injeção de dependência)
    public ProdutoService(ProdutoRepository repository) {
        this.repository = repository;
    }

    public List<Produto> listar() {
        return repository.findAll();
    }

    public Produto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    public Produto criar(Produto produto) {
        produto.setId(null); // impede sobrescrever um produto existente
        return repository.save(produto);
    }

    public Produto atualizar(Long id, Produto dados) {
        Produto produto = buscarPorId(id);
        produto.setNome(dados.getNome());
        produto.setDescricao(dados.getDescricao());
        produto.setPreco(dados.getPreco());
        produto.setQuantidade(dados.getQuantidade());
        return repository.save(produto);
    }

    public void excluir(Long id) {
        repository.delete(buscarPorId(id));
            System.out.println("Produto excluido com sucesso!");
    }
}
