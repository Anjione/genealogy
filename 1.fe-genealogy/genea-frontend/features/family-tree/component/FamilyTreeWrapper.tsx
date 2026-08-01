'use client';

import FamilyTree from '@balkangraph/familytree.js';
import React, { useEffect, useRef } from 'react';

interface FamilyTreeWrapperProps {
    nodes: any[];
    onSelectNode?: (nodeId: string | number) => void; // Prop mới bắt sự kiện click
}

export default function FamilyTreeWrapper({ nodes, onSelectNode }: FamilyTreeWrapperProps) {
    const containerRef = useRef<HTMLDivElement>(null);
    const treeInstanceRef = useRef<FamilyTree | null>(null);

    useEffect(() => {
        if (!containerRef.current || !nodes || nodes.length === 0) return;

        if (treeInstanceRef.current) {
            try {
                treeInstanceRef.current.destroy();
            } catch (e) { }
        }

        FamilyTree.templates.vn_node = Object.assign({}, FamilyTree.templates.tommy);
        FamilyTree.templates.vn_node.size = [230, 95];
        FamilyTree.templates.vn_node.node =
            '<rect x="0" y="0" height="95" width="230" fill="#FFFFFF" stroke-width="2" stroke="#2563EB" rx="10" ry="10"></rect>';
        FamilyTree.templates.vn_node.field_0 =
            '<text style="font-size: 14px; font-weight: bold; fill: #0F172A;" x="115" y="40" text-anchor="middle">{val}</text>';
        FamilyTree.templates.vn_node.field_1 =
            '<text style="font-size: 12px; fill: #64748B;" x="115" y="65" text-anchor="middle">{val}</text>';

        FamilyTree.templates.vn_node_female = Object.assign({}, FamilyTree.templates.vn_node);
        FamilyTree.templates.vn_node_female.node =
            '<rect x="0" y="0" height="95" width="230" fill="#FFFFFF" stroke-width="2" stroke="#EC4899" rx="10" ry="10"></rect>';

        const familyTree = new FamilyTree(containerRef.current, {
            nodes: nodes,
            template: 'vn_node',
            enableSearch: true,
            nodeBinding: {
                field_0: 'name',
                field_1: 'title',
            },
            tags: {
                female: { template: 'vn_node_female' },
                male: { template: 'vn_node' }
            },
        });

        // BẮT SỰ KIỆN CLICK VÀO NODE
        familyTree.onNodeClick((args) => {
            if (onSelectNode && args.node?.id !== undefined) {
                onSelectNode(args.node.id);
            }
        });

        treeInstanceRef.current = familyTree;

        return () => {
            if (treeInstanceRef.current) {
                try {
                    treeInstanceRef.current.destroy();
                } catch (e) {
                } finally {
                    treeInstanceRef.current = null;
                }
            }
        };
    }, [nodes, onSelectNode]);

    return (
        <div className="w-full h-[calc(100vh-200px)] bg-slate-50 rounded-xl shadow-inner border border-gray-200 overflow-hidden relative">
            <div ref={containerRef} className="w-full h-full" id="tree-container" />
        </div>
    );
}