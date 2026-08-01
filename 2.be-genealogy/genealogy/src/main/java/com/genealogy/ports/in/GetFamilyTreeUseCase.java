package com.genealogy.ports.in;

import java.util.List;
import java.util.Map;

public interface GetFamilyTreeUseCase {
    /**
     * Lấy toàn bộ sơ đồ cây gia phả tính từ một thành viên làm gốc
     * @param rootMemberId ID của thành viên làm gốc (ví dụ: Ông Mộc hoặc Bố Học)
     * @return Danh sách các node chứa thông tin phẳng (id, pids, pid, mid, name, gender)
     */
    List<Map<String, Object>> execute(Integer rootMemberId);
}
