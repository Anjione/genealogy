package com.genealogy.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Member {
    private Integer id;
    private String fullName;
    private String generation; // JSON trả về: "generation"
    private Gender gender;
    private String avatarUrl;
    private LocalDate birthday;
    private LocalDate deathday;
    private boolean isAlive;
    private String biography;
}