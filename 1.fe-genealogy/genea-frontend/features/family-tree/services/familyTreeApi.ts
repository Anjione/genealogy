import { BackendMemberDTO } from '../types';

const API_BASE_URL = process.env.NEXT_PUBLIC_API_URL || 'http://localhost:8080';

/**
 * Gọi API Backend Spring Boot để lấy cây gia phả đệ quy từ rootId.
 */
export async function fetchFamilyTreeByRootId(rootId: number): Promise<BackendMemberDTO[]> {
    try {
        const response = await fetch(`${API_BASE_URL}/api/family-tree/${rootId}`, {
            method: 'GET',
            headers: {
                'Content-Type': 'application/json',
            },
            // Tùy chọn: cache 'no-store' giúp dữ liệu luôn cập nhật mới nhất trong môi trường Dev
            cache: 'no-store',
        });
        if (!response.ok) {
            throw new Error(`Lỗi API Backend: ${response.status} - ${response.statusText}`);
        }

        const data: BackendMemberDTO[] = await response.json();
        return data;
    } catch (error) {
        console.error('Failed to fetch family tree:', error);
        throw error;
    }
}