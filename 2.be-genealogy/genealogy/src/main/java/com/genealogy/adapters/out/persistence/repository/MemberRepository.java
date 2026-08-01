package com.genealogy.adapters.out.persistence.repository;

import com.genealogy.adapters.out.persistence.entity.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<MemberEntity, Integer> {

    /**
     * SQL Đệ quy (Recursive CTE) quét toàn bộ thành viên kết nối trực tiếp/gián tiếp dưới gốc rootId.
     */
    @Query(value = """
        WITH RECURSIVE FamilyTree AS (
            SELECT u.id AS union_id, u.husband_id, u.wife_id
            FROM unions u
            WHERE u.husband_id = :rootId OR u.wife_id = :rootId
            
            UNION
            
            SELECT u_next.id AS union_id, u_next.husband_id, u_next.wife_id
            FROM FamilyTree ft
            JOIN union_children uc ON ft.union_id = uc.union_id
            JOIN unions u_next ON (uc.child_id = u_next.husband_id OR uc.child_id = u_next.wife_id)
        )
        SELECT DISTINCT m.* 
        FROM members m 
        JOIN FamilyTree ft ON (
            m.id = ft.husband_id 
            OR m.id = ft.wife_id 
            OR m.id IN (SELECT child_id FROM union_children WHERE union_id = ft.union_id)
        )
        """, nativeQuery = true)
    List<MemberEntity> findAllConnectedMembers(@Param("rootId") Integer rootId);
}