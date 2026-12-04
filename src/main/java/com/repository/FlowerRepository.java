package com.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Flower;

public interface FlowerRepository extends JpaRepository<Flower, Integer> {

}
