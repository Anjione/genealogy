package com.genealogy.domain.service;

import com.genealogy.domain.model.Gender;
import com.genealogy.domain.model.Member;
import com.genealogy.domain.model.Union;
import com.genealogy.ports.in.GetFamilyTreeUseCase;
import com.genealogy.ports.out.MemberStoragePort;

import java.util.*;

public class FamilyTreeDomainService implements GetFamilyTreeUseCase {

    // Inject Port đầu ra để lấy dữ liệu. Domain Service chỉ giao tiếp qua Port.
    private final MemberStoragePort memberStoragePort;

    public FamilyTreeDomainService(MemberStoragePort memberStoragePort) {
        this.memberStoragePort = memberStoragePort;
    }

    @Override
    public List<Map<String, Object>> execute(Integer rootMemberId) {
        // Bước 1: Gọi Port để lấy toàn bộ danh sách thành viên và cuộc hôn nhân liên quan
        List<Member> members = memberStoragePort.findAllMembersConnectedTo(rootMemberId);
        List<Union> unions = memberStoragePort.findAllUnionsConnectedTo(rootMemberId);

        // Bước 2: Chuyển đổi sang cấu trúc phẳng tương thích với FamilyTreeJS
        return transformToFamilyTreeJSFormat(members, unions);
    }

    /**
     * Thuật toán biến đổi dữ liệu Quan hệ Network sang cấu trúc phẳng của FamilyTreeJS
     */
    private List<Map<String, Object>> transformToFamilyTreeJSFormat(List<Member> members, List<Union> unions) {
        List<Map<String, Object>> result = new ArrayList<>();

        for (Member member : members) {
            Map<String, Object> node = new LinkedHashMap<>();
            node.put("id", String.valueOf(member.getId()));
            node.put("fullName", member.getFullName());
            node.put("gender", member.getGender().name().toLowerCase()); // 'male' hoặc 'female'
            node.put("generation", member.getGeneration()); // 'male' hoặc 'female'

            // Các trường bổ sung thông tin cá nhân hiển thị trên node card
            node.put("isAlive", member.isAlive());
            if (member.getAvatarUrl() != null) {
                node.put("img", member.getAvatarUrl());
            }

            // 1. Tìm các đối tác (vợ/chồng) của thành viên này (Trường 'pids' của FamilyTreeJS)
            List<String> partnerIds = findPartnerIds(member.getId(), unions);
            if (!partnerIds.isEmpty()) {
                node.put("pids", partnerIds);
            }

            // 2. Tìm Bố (pid) và Mẹ (mid) của thành viên này
            // Thuật toán: Quét qua danh sách các cặp đôi (unions), nếu thành viên này nằm trong danh sách con
            // thì Chồng của cặp đôi đó chính là Bố (pid), Vợ của cặp đôi đó chính là Mẹ (mid).
            findParents(member.getId(), unions).ifPresent(parents -> {
                node.put("fatherId", parents.get("fatherId"));
                node.put("motherId", parents.get("motherId"));
            });

            result.add(node);
        }

        return result;
    }

    /**
     * Thuật toán tìm danh sách ID vợ/chồng (Hỗ trợ hoàn hảo cho việc tái hôn - nhiều vợ/chồng)
     */
    private List<String> findPartnerIds(Integer memberId, List<Union> unions) {
        List<String> partnerIds = new ArrayList<>();
        for (Union union : unions) {
            if (union.getHusbandId().equals(memberId)) {
                partnerIds.add(String.valueOf(union.getWifeId()));
            } else if (union.getWifeId().equals(memberId)) {
                partnerIds.add(String.valueOf(union.getHusbandId()));
            }
        }
        return partnerIds;
    }

    /**
     * Thuật toán tìm Bố mẹ dựa vào mối liên kết con cái trong các Cặp đôi (unions)
     */
    private Optional<Map<String, String>> findParents(Integer childId, List<Union> unions) {
        for (Union union : unions) {
            if (union.getChildren() != null) {
                boolean isChildOfThisUnion = union.getChildren().stream()
                        .anyMatch(child -> child.getChildId().equals(childId));

                if (isChildOfThisUnion) {
                    Map<String, String> parents = new HashMap<>();
                    parents.put("fatherId", String.valueOf(union.getHusbandId())); // Bố
                    parents.put("motherId", String.valueOf(union.getWifeId()));    // Mẹ
                    return Optional.of(parents);
                }
            }
        }
        return Optional.empty();
    }
}