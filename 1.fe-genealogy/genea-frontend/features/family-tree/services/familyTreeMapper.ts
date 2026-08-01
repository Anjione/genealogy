import { BackendMemberDTO, BalkanNode } from '../types';

export interface ExtendedBalkanNode extends BalkanNode {
    tags?: string[];
}

export function mapBackendToBalkanNodes(backendMembers: BackendMemberDTO[]): ExtendedBalkanNode[] {
    if (!backendMembers || !Array.isArray(backendMembers) || backendMembers.length === 0) {
        return [];
    }

    // 1. Khởi tạo Map hỗ trợ tra cứu nhanh thông tin thành viên
    const memberMap = new Map<number, BackendMemberDTO>();
    backendMembers.forEach((m) => memberMap.set(m.id, m));

    // Map lưu danh sách pids (vợ/chồng) 2 chiều
    const pidsMap = new Map<number, Set<number>>();

    // Duyệt để xây dựng mối quan hệ Hôn nhân 2 chiều (Cha <-> Mẹ)
    // backendMembers.forEach((member) => {
    //     if (!pidsMap.has(member.id)) {
    //         pidsMap.set(member.id, new Set<number>());
    //     }

    //     if (member.spouses && member.spouses.length > 0) {
    //         member.spouses.forEach((spouse) => {
    //             // Gán Vợ/Chồng cho member hiện tại
    //             pidsMap.get(member.id)!.add(spouse.id);

    //             // Gán ngược lại cho Spouse để đảm bảo liên kết 2 chiều
    //             if (!pidsMap.has(spouse.id)) {
    //                 pidsMap.set(spouse.id, new Set<number>());
    //             }
    //             pidsMap.get(spouse.id)!.add(member.id);
    //         });
    //     }
    // });

    // 2. Chuyển đổi sang cấu trúc BalkanNode
    return backendMembers.map((member) => {
        // Lấy danh sách pids 2 chiều đã xử lý
        const partnerIds = member.pids || [];

        const isFemale = member.gender && member.gender.toUpperCase() === 'FEMALE';

        const balkanNode: ExtendedBalkanNode = {
            id: member.id,
            name: member.fullName || 'Thành viên',
            title: typeof member.generation === 'string' ? member.generation : 'Thành viên dòng họ',
            gender: isFemale ? 'female' : 'male',
            tags: [isFemale ? 'female' : 'male'],
        };

        // Gán Cha (fid) và Mẹ (mid) nếu có
        if (member.fatherId) {
            balkanNode.fid = member.fatherId;
        }
        if (member.motherId) {
            balkanNode.mid = member.motherId;
        }

        // Gán mảng Vợ/Chồng (pids)
        if (partnerIds.length > 0) {
            balkanNode.pids = partnerIds;
        }

        return balkanNode;
    });
}