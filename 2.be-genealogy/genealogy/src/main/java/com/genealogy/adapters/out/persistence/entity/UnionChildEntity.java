package com.genealogy.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "union_children")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnionChildEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "union_id", nullable = false)
    private UnionEntity union;

    @Column(name = "child_id", nullable = false, unique = true)
    private Integer childId;

    @Column(name = "order_in_family", nullable = false)
    private Integer orderInFamily;
}