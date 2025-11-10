package com.exemple.crudkotlin.service

import com.exemple.crudkotlin.model.Produto
import com.exemple.crudkotlin.repository.ProdutoRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service

@Service
class ProdutoService(
    private val repository: ProdutoRepository
) {

    fun criarProduto(produto: Produto): Produto {
        return repository.save(produto)
    }

    fun buscarTodos(): List<Produto> {
        return repository.findAll()
    }

    fun buscarPorId(id: Long): Produto? {
        return repository.findByIdOrNull(id)
    }

    fun atualizarProduto(id: Long, produtoAtualizado: Produto): Produto? {
        return if (repository.existsById(id)) {
            val produtoComId = produtoAtualizado.copy(id = id)
            repository.save(produtoComId)
        } else {
            null
        }
    }

    fun deletarProduto(id: Long): Boolean {
        return if (repository.existsById(id)) {
            repository.deleteById(id)
            true
        } else {
            false
        }
    }
}