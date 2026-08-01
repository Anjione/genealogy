package com.genealogy.ports.in;

import java.util.Map;

public interface CalculateKinshipUseCase {
    /**
     * Tính toán cách xưng hô giữa hai người bất kỳ trong dòng họ
     * @param subjectId ID của người chủ thể (ví dụ: An)
     * @param targetId ID của người cần gọi (ví dụ: Nấm)
     * @return Map chứa kết quả xưng hô (ví dụ: "subjectToTarget": "Chú", "targetToSubject": "Cháu")
     */
    Map<String, String> execute(Integer subjectId, Integer targetId);
}
