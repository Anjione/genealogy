package com.genealogy.ports.out;

import com.genealogy.domain.model.Member;
import com.genealogy.domain.model.Union;
import java.util.List;
import java.util.Optional;

public interface MemberStoragePort {
    // Tìm kiếm thông tin chi tiết của 1 thành viên theo ID
    Optional<Member> findById(Integer id);

    // Lấy toàn bộ danh sách các thành viên có liên quan đến nhánh của rootId (phục vụ thuật toán đệ quy)
    List<Member> findAllMembersConnectedTo(Integer rootMemberId);

    // Lấy toàn bộ danh sách các cuộc hôn nhân có liên quan đến nhánh của rootId
    List<Union> findAllUnionsConnectedTo(Integer rootMemberId);
}