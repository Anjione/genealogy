/**
 * Cấu trúc dữ liệu Node do Backend Spring Boot (Recursive CTE) trả về.
 * Đại diện cho thông tin một thành viên trong cây gia phả.
 */
export interface BackendMemberDTO {
    id: number;
    fullName: string;
    gender: 'MALE' | 'FEMALE';
    birthDate?: string;
    generation?: string | number; // Chấp nhận string linh hoạt (ví dụ: "Trưởng Tộc", "Đời 2")
    fatherId?: number | null;
    motherId?: number | null;
    spouses?: BackendMemberDTO[];
    pids?: number[];
}

/**
 * Cấu trúc dữ liệu chuẩn mà Balkan FamilyTreeJS yêu cầu.
 * Docs: https://balkan.app/FamilyTreeJS/docs/structure
 */
export interface BalkanNode {
    id: number | string;
    name: string;
    title?: string;               // Chuỗi hiển thị bên dưới tên
    gender: 'male' | 'female';
    fid?: number | string;
    mid?: number | string;
    pids?: (number | string)[];
}