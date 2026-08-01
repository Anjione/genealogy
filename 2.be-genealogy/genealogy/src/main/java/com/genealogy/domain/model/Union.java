package com.genealogy.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Union {
    private Integer id;
    private Integer husbandId;
    private Integer wifeId;
    private List<ChildOrder> children;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ChildOrder {
        private Integer childId;
        private Integer orderInFamily; // 1 = Con cả, 2 = Con thứ hai...
    }
}