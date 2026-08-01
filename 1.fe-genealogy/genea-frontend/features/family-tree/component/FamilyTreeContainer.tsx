'use client';

import React, { useState } from 'react';
import dynamic from 'next/dynamic';
import MemberDetailDrawer from './MemberDetailDrawer';
import { ExtendedBalkanNode } from '../services/familyTreeMapper';

const FamilyTreeWrapper = dynamic(
    () => import('./FamilyTreeWrapper'),
    { ssr: false }
);

interface Props {
    nodes: ExtendedBalkanNode[];
}

export default function FamilyTreeContainer({ nodes }: Props) {
    const [selectedMember, setSelectedMember] = useState<ExtendedBalkanNode | null>(null);

    const handleSelectNode = (nodeId: string | number) => {
        const member = nodes.find((n) => n.id === nodeId || String(n.id) === String(nodeId));
        if (member) {
            setSelectedMember(member);
        }
    };

    return (
        <div className="relative">
            <FamilyTreeWrapper nodes={nodes} onSelectNode={handleSelectNode} />

            {/* Component Sidebar Chi tiết */}
            <MemberDetailDrawer
                member={selectedMember}
                onClose={() => setSelectedMember(null)}
            />
        </div>
    );
}