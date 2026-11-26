package com.example.Mercearia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Mercearia.model.Cliente;

@Repository
public interface ClienteRepository  extends JpaRepository <Cliente, Long>{

}
