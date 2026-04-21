package br.com.backendjava.service;

import br.com.backendjava.dto.ProdutoRequestDTO;
import br.com.backendjava.dto.ProdutoResponseDTO;
import br.com.backendjava.model.Produto;
import br.com.backendjava.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ProdutoService {

    @Inject
    ProdutoRepository produtoRepository;

    public List<ProdutoResponseDTO> listarProdutos(){
        return produtoRepository.listAll()
                .stream().map(ProdutoResponseDTO::new).toList();
    }

    public ProdutoResponseDTO buscarProdutoPorId(Long id) {
        Produto produto = produtoRepository.findById(id);

        if(produto == null) {
            throw new IllegalArgumentException("Produto não encontrado!");
        }

        return new ProdutoResponseDTO(produto.getId(), produto.getNome()
        ,produto.getDescricao(), produto.getUnidades());
    }

    @Transactional
    public ProdutoResponseDTO adicionarProduto(ProdutoRequestDTO produtoRequestDTO) {
        Produto produto = new Produto(produtoRequestDTO.nome(), produtoRequestDTO.descricao(), produtoRequestDTO.unidades());

        produtoRepository.persist(produto);

        return new ProdutoResponseDTO(produto.getId(),produto.getNome(), produto.getDescricao(), produto.getUnidades());
    }

    @Transactional
    public ProdutoResponseDTO removerProdutoPorId(Long id) {
        Produto produto = produtoRepository.findById(id);

        if(produto == null) {
            throw new IllegalArgumentException("Produto não encontrado.");
        }

        ProdutoResponseDTO produtoResponseDTO = new ProdutoResponseDTO(produto.getId(), produto.getNome()
        , produto.getDescricao(), produto.getUnidades());

        produtoRepository.delete(produto);

        return produtoResponseDTO;
    }
}
