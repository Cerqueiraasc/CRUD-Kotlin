package com.exemple.crudkotlin.repository

import com.exemple.crudkotlin.model.Produto
import org.springframework.data.jpa.repository.JpaRepository

interface ProdutoRepository : JpaRepository<Produto, Long>