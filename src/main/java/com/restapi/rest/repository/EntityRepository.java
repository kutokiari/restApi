package com.restapi.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.restapi.rest.entities.EntityC;

@Repository
public interface EntityRepository extends JpaRepository<EntityC,Integer> {

    @Query(value = "SELECT COALESCE(MAX(m.id),0) FROM EntityC m")
    Integer findMaxId();
}
