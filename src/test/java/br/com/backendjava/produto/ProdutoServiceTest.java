package br.com.backendjava.produto;

import br.com.backendjava.dto.ProdutoRequestDTO;
import br.com.backendjava.dto.ProdutoResponseDTO;
import br.com.backendjava.model.Produto;
import br.com.backendjava.repository.ProdutoRepository;
import br.com.backendjava.service.ProdutoService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@QuarkusTest
public class ProdutoServiceTest {

    @Inject
    ProdutoService produtoService;

    @InjectMock
    ProdutoRepository produtoRepository;

    private Produto produto1;
    private Produto produto2;

    List<Produto> produtoLista;

    @BeforeEach
    void setUp() throws Exception {
        produtoLista = new ArrayList<>();

        produto1 = new Produto("TV 55", "TV de 55 polegadas", 50L);
        setId(produto1, 1L);

        produto2 = new Produto("TV 49", "TV de 49 polegadas", 86L);
        setId(produto2, 2L);

        produtoLista.add(produto1);
        produtoLista.add(produto2);
    }

    @Test
    void listarProdutosTest() {
        when(produtoRepository.listAll()).thenReturn(produtoLista);

        List<ProdutoResponseDTO> produtos = produtoService.listarProdutos();

        assertEquals(2, produtos.size());
    }

    @Test
    void buscarProdutoPorIdTest() {
        when(produtoRepository.findById(1L)).thenReturn(produto1);

        ProdutoResponseDTO produtoResponseDTO = produtoService.buscarProdutoPorId(1L);

        assertEquals(produtoResponseDTO.descricao(), produto1.getDescricao());
        assertEquals(produtoResponseDTO.id(), produto1.getId());
        assertEquals(produtoResponseDTO.nome(), produto1.getNome());
        assertEquals(produtoResponseDTO.unidades(), produto1.getUnidades());
    }

    @Test
    void buscarUsuarioPorIdNaoEncontradoTest() {
        when(produtoRepository.findById(1L)).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> produtoService.buscarProdutoPorId(1L));
    }

    @Test
    void adicionarProdutoTest() {
        ProdutoRequestDTO produtoRequestDTO = new ProdutoRequestDTO(
                "TV 49",
                "TV de 49 polegadas",
                86L
        );


        ProdutoResponseDTO produtoResponseDTO = produtoService.adicionarProduto(produtoRequestDTO);

        verify(produtoRepository).persist(Mockito.any(Produto.class));

        assertEquals(produtoResponseDTO.nome(), produtoRequestDTO.nome());
        assertEquals(produtoResponseDTO.descricao(), produtoRequestDTO.descricao());
        assertEquals(produtoResponseDTO.unidades(), produtoRequestDTO.unidades());
    }

    @Test
    void removerProdutoPorIdTest() {
        when(produtoRepository.findById(2L)).thenReturn(produto2);

        ProdutoResponseDTO produtoResponseDTO = produtoService.removerProdutoPorId(2L);

        verify(produtoRepository).delete(produto2);

        assertEquals(produtoResponseDTO.id(), produto2.getId());
    }

    @Test
    void removerProdutoNaoEncontradoTest() {
        when(produtoRepository.findById(2L)).thenReturn(null);
        assertThrows(IllegalArgumentException.class, () -> produtoService.removerProdutoPorId(2L));
    }

    // 🔥 helper pra setar ID (resolve seu problema de private)
    private void setId(Produto produto, Long id) throws Exception {
        Field field = Produto.class.getDeclaredField("id");
        field.setAccessible(true);
        field.set(produto, id);
    }


}