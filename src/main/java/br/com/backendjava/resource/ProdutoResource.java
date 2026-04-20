package br.com.backendjava.resource;

import br.com.backendjava.dto.ProdutoRequestDTO;
import br.com.backendjava.service.ProdutoService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/produtos")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    @Inject
    ProdutoService produtoService;

    @GET
    public Response listarProduto() {
        return Response.ok(produtoService.listarProdutos()).build();
    }

    @GET
    @Path("/{id}")
    public Response buscarProdutoPorId(@PathParam("id") Long id) {
        return Response.ok(produtoService.buscarProdutoPorId(id)).build();
    }

    @POST
    @Transactional
    public Response adicionarProduto(ProdutoRequestDTO produtoRequestDTO) {
        return Response.ok(produtoService.adicionarProduto(produtoRequestDTO)).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response removerProdutoPorId(@PathParam("id") Long id) {
        return Response.ok(produtoService.removerProdutoPorId(id)).build();
    }

}
