package com.atendeteapi.AtendeAPI.repository;

import com.atendeteapi.AtendeAPI.entity.AtendenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AtendenteRepository extends JpaRepository<AtendenteEntity, Long> {

}
