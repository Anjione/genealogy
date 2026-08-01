package com.genealogy.adapters.out.persistence.repository;

import com.genealogy.adapters.out.persistence.entity.UnionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UnionRepository extends JpaRepository<UnionEntity, Integer> {

    @Query(value = "WITH RECURSIVE FamilyTree AS ( " +
            "    SELECT u.id AS union_id " +
            "    FROM unions u " +
            "    WHERE u.husband_id = :rootId OR u.wife_id = :rootId " +
            " " +
            "    UNION DISTINCT " +
            " " +
            "    SELECT u_next.id AS union_id " +
            "    FROM FamilyTree ft " +
            "    JOIN union_children uc ON ft.union_id = uc.union_id " +
            "    JOIN unions u_next ON (uc.child_id = u_next.husband_id OR uc.child_id = u_next.wife_id) " +
            ") " +
            "SELECT DISTINCT u.* FROM unions u " +
            "JOIN FamilyTree ft ON u.id = ft.union_id", 
            nativeQuery = true)
    List<UnionEntity> findAllConnectedUnions(@Param("rootId") Integer rootId);
}