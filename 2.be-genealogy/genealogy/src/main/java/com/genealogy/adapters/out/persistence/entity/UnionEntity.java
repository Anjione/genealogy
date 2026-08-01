package com.genealogy.adapters.out.persistence.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "unions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UnionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "husband_id", nullable = false)
    private Integer husbandId;

    @Column(name = "wife_id", nullable = false)
    private Integer wifeId;

    @Column(name = "union_type")
    private String unionType = "MARRIED";

    @Column(name = "marriage_date")
    private LocalDate marriageDate;

    // Quan hệ 1 Cặp đôi - Nhiều con
    @OneToMany(mappedBy = "union", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<UnionChildEntity> children = new ArrayList<>();
}