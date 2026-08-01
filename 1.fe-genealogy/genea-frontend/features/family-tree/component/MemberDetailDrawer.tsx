'use client';

import React from 'react';
import { ExtendedBalkanNode } from '../services/familyTreeMapper';

interface Props {
    member: ExtendedBalkanNode | null;
    onClose: () => void;
}

export default function MemberDetailDrawer({ member, onClose }: Props) {
    if (!member) return null;

    return (
        <div className="fixed inset-y-0 right-0 w-80 sm:w-96 bg-white shadow-2xl border-l border-gray-200 p-6 z-50 flex flex-col justify-between transition-transform duration-300">
            <div>
                {/* Header Drawer */}
                <div className="flex items-center justify-between border-b pb-4">
                    <h3 className="text-lg font-bold text-gray-800">Hồ Sơ Thành Viên</h3>
                    <button
                        onClick={onClose}
                        className="text-gray-400 hover:text-gray-600 font-bold p-1 rounded-lg hover:bg-gray-100"
                    >
                        ✕
                    </button>
                </div>

                {/* Nội dung thông tin */}
                <div className="mt-6 space-y-4">
                    <div className="flex items-center space-x-3">
                        <div className={`w-12 h-12 rounded-full flex items-center justify-center font-bold text-lg text-white ${member.gender === 'female' ? 'bg-pink-500' : 'bg-blue-600'
                            }`}>
                            {member.name.charAt(0)}
                        </div>
                        <div>
                            <h4 className="font-bold text-gray-900 text-base">{member.name}</h4>
                            <span className="text-xs font-medium text-gray-500">{member.title}</span>
                        </div>
                    </div>

                    <div className="bg-slate-50 p-4 rounded-xl space-y-2 border border-gray-100 text-sm">
                        <div className="flex justify-between">
                            <span className="text-gray-500">Mã thành viên (ID):</span>
                            <span className="font-semibold text-gray-700">#{member.id}</span>
                        </div>
                        <div className="flex justify-between">
                            <span className="text-gray-500">Giới tính:</span>
                            <span className="font-semibold text-gray-700">
                                {member.gender === 'female' ? 'Nữ' : 'Nam'}
                            </span>
                        </div>
                    </div>
                </div>
            </div>

            {/* Action Buttons */}
            <div className="space-y-2 pt-4 border-t">
                <button
                    onClick={() => alert(`Chức năng chỉnh sửa ID ${member.id} sẽ làm ở bước tiếp theo!`)}
                    className="w-full py-2.5 bg-blue-600 hover:bg-blue-700 text-white font-semibold rounded-lg text-sm transition-colors shadow-sm"
                >
                    Chỉnh sửa thông tin
                </button>
                <button
                    onClick={onClose}
                    className="w-full py-2 bg-gray-100 hover:bg-gray-200 text-gray-700 font-medium rounded-lg text-sm transition-colors"
                >
                    Đóng
                </button>
            </div>
        </div>
    );
}