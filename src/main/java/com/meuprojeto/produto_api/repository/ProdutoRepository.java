/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.meuprojeto.produto_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meuprojeto.produto_api.model.Produto;
import java.util.List;

/**
 *
 * @author Emidio Tonetti
 */
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    
}
