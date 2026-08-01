import React from 'react';
import { fetchFamilyTreeByRootId } from '@/features/family-tree/services/familyTreeApi';
import { mapBackendToBalkanNodes } from '@/features/family-tree/services/familyTreeMapper';
import FamilyTreeContainer from '@/features/family-tree/component/FamilyTreeContainer';

// const MOCK_DATA = [
//   { id: 1, pids: [2], name: "Cụ Tổ: Nguyễn Văn A", title: "Trưởng Tộc", gender: "male" },
//   { id: 2, pids: [1], name: "Cụ Bà: Lê Thị B", title: "Chính Thất", gender: "female" },
//   { id: 3, mid: 2, fid: 1, name: "Nguyễn Văn C", title: "Con Trưởng (Đời 2)", gender: "male" },
//   { id: 4, mid: 2, fid: 1, name: "Nguyễn Thị D", title: "Con Thứ (Đời 2)", gender: "female" },
// ];

export default async function HomePage() {
  let nodes: any[] = [];
  let errorMsg = null;

  try {
    // Gọi API Spring Boot với Root ID mặc định = 1 (Cụ tổ) ngay trên Server Component
    const backendData = await fetchFamilyTreeByRootId(1);
    // Transform dữ liệu sang chuẩn Balkan
    nodes = mapBackendToBalkanNodes(backendData);
  } catch (err) {
    errorMsg = 'Không thể kết nối đến Backend Spring Boot (http://localhost:8080). Hãy đảm bảo server Java đang chạy!';
  }

  return (
    <main className="min-h-screen bg-slate-100 p-6 md:p-12">
      <div className="max-w-7xl mx-auto space-y-6">

        {/* Header Section */}
        <div className="bg-white p-6 rounded-xl shadow-sm border border-gray-200 flex justify-between items-center">
          <div>
            <h1 className="text-2xl font-bold text-gray-800 tracking-tight">
              Hệ Thống Quản Lý Gia Phả
            </h1>
            <p className="text-sm text-gray-500 mt-1">
              Workspace: <span className="font-semibold text-gray-700">An Nguyễn</span> • Hexagonal Backend + Next.js App Router
            </p>
          </div>
          <div className="text-right">
            <span className="text-xs bg-green-100 text-green-700 px-3 py-1 rounded-full font-medium">
              API Live Sync
            </span>
          </div>
        </div>

        {/* Thông báo lỗi nếu chưa bật Backend */}
        {errorMsg && (
          <div className="bg-red-50 border-l-4 border-red-500 p-4 rounded-r-xl">
            <div className="flex items-center">
              <div className="ml-3">
                <p className="text-sm text-red-700 font-medium">{errorMsg}</p>
              </div>
            </div>
          </div>
        )}

        {/* Cây Gia Phả Container */}
        <div className="bg-white p-4 rounded-xl shadow-sm border border-gray-200">
          <div className="flex items-center justify-between mb-4 px-2">
            <h2 className="font-semibold text-gray-700 flex items-center gap-2">
              <span className="h-2 w-2 rounded-full bg-green-500"></span>
              Sơ đồ mạng lưới dòng tộc (Dữ liệu thực từ Database)
            </h2>
            <span className="text-xs text-blue-600 bg-blue-50 px-2.5 py-1 rounded-full font-medium">
              Tổng số thành viên: {nodes.length}
            </span>
          </div>

          <FamilyTreeContainer nodes={nodes} />
        </div>

      </div>
    </main>
  );
}