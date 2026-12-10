package com.example.mini_ERP.produtos;

import org.springframework.data.jpa.repository.JpaRepository;

// O Spring cria a implementação sozinho: save, findAll, findById, delete...
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
