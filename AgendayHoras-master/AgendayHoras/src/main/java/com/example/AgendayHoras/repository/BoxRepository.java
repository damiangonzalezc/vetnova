package com.example.AgendayHoras.repository;

import com.example.AgendayHoras.model.Box;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoxRepository extends JpaRepository<Box, Long> {

}