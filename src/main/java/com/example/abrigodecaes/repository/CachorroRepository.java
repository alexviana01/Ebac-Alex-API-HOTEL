package com.example.abrigodecaes.repository;

import com.example.abrigodecaes.model.Cachorro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CachorroRepository extends JpaRepository<Cachorro, Long> {

    List<Cachorro> findByDataAdocaoIsNullOrderByDataEntradaAsc();

    List<Cachorro> findByDataAdocaoIsNotNullOrderByDataEntradaAsc();
}