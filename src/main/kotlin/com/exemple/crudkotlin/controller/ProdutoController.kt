package com.exemple.crudkotlin.controller

import com.exemple.crudkotlin.model.Produto
import com.exemple.crudkotlin.service.ProdutoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["*"])
@RestController
@RequestMapping("/api/produtos")
class ProdutoController(
    private val service: ProdutoService
) {

    @PostMapping
    fun create(@RequestBody produto: Produto): ResponseEntity<Produto> {
        val produtoCriado = service.criarProduto(produto)
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoCriado)
    }

    @GetMapping
    fun getAll(): ResponseEntity<List<Produto>> {
        return ResponseEntity.ok(service.buscarTodos())
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): ResponseEntity<Produto> {
        val produto = service.buscarPorId(id)
        return produto?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody produto: Produto
    ): ResponseEntity<Produto> {
        val produtoAtualizado = service.atualizarProduto(id, produto)
        return produtoAtualizado?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Unit> {
        val deletado = service.deletarProduto(id)
        return if (deletado) {
            ResponseEntity.noContent().build()
        } else {
            ResponseEntity.notFound().build()
        }
    }
}