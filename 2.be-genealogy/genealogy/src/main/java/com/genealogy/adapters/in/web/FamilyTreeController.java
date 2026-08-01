package com.genealogy.adapters.in.web;

import com.genealogy.ports.in.GetFamilyTreeUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController // Định nghĩa đây là một REST API Controller
@RequestMapping("/api/family-tree") // Định nghĩa đường dẫn gốc của API
@CrossOrigin(origins = "*") // Cho phép mọi nguồn (bao gồm Next.js chạy ở port 3000) gọi tới API này (Tránh lỗi CORS)
public class FamilyTreeController {

    private final GetFamilyTreeUseCase getFamilyTreeUseCase;

    // Spring Boot sẽ tự động nạp Bean GetFamilyTreeUseCase đã được cấu hình ở Bước 2 vào đây
    public FamilyTreeController(GetFamilyTreeUseCase getFamilyTreeUseCase) {
        this.getFamilyTreeUseCase = getFamilyTreeUseCase;
    }

    /**
     * Endpoint lấy sơ đồ cây gia phả tính từ một thành viên gốc
     * GET: http://localhost:8080/api/family-tree/{rootId}
     */
    @GetMapping("/{rootId}")
    public ResponseEntity<List<Map<String, Object>>> getFamilyTree(@PathVariable("rootId") Integer rootId) {
        List<Map<String, Object>> treeData = getFamilyTreeUseCase.execute(rootId);
        return ResponseEntity.ok(treeData);
    }
}