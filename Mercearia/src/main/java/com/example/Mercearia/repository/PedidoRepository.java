package com.example.Mercearia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Mercearia.model.Pedido;

@Repository
public interface PedidoRepository  extends JpaRepository <Pedido, Long>{

}
