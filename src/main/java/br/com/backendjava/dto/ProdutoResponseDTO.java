package br.com.backendjava.dto;

import br.com.backendjava.model.Produto;

public record ProdutoResponseDTO(Long id, String nome, String descricao, Long unidades) {
    public ProdutoResponseDTO(Produto produto){
        this(produto.getId(), produto.getNome(), produto.getDescricao(), produto.getUnidades());
    }
}
