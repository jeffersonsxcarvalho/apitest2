package br.com.backendjava.produto;

import br.com.backendjava.dto.ProdutoResponseDTO;
import br.com.backendjava.model.Produto;
import br.com.backendjava.repository.ProdutoRepository;
import br.com.backendjava.service.ProdutoService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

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



    // 🔥 helper pra setar ID (resolve seu problema de private)
    private void setId(Produto produto, Long id) throws Exception {
        Field field = Produto.class.getDeclaredField("id");
        field.setAccessible(true);
        field.set(produto, id);
    }
}