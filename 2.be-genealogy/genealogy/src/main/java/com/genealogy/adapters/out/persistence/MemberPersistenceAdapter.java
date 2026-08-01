package com.genealogy.adapters.out.persistence;

import com.genealogy.adapters.out.persistence.entity.MemberEntity;
import com.genealogy.adapters.out.persistence.entity.UnionEntity;
import com.genealogy.adapters.out.persistence.repository.MemberRepository;
import com.genealogy.adapters.out.persistence.repository.UnionRepository;
import com.genealogy.domain.model.Member;
import com.genealogy.domain.model.Union;
import com.genealogy.ports.out.MemberStoragePort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component // Khai báo Spring Bean ở đây vì đây là lớp hạ tầng Adapter
public class MemberPersistenceAdapter implements MemberStoragePort {

    private final MemberRepository memberRepository;
    private final UnionRepository unionRepository;

    public MemberPersistenceAdapter(MemberRepository memberRepository, UnionRepository unionRepository) {
        this.memberRepository = memberRepository;
        this.unionRepository = unionRepository;
    }

    @Override
    public Optional<Member> findById(Integer id) {
        return memberRepository.findById(id).map(this::mapToDomainMember);
    }

    @Override
    public List<Member> findAllMembersConnectedTo(Integer rootMemberId) {
        List<MemberEntity> entities = memberRepository.findAllConnectedMembers(rootMemberId);
        return entities.stream()
                .map(this::mapToDomainMember)
                .collect(Collectors.toList());
    }

    @Override
    public List<Union> findAllUnionsConnectedTo(Integer rootMemberId) {
        List<UnionEntity> entities = unionRepository.findAllConnectedUnions(rootMemberId);
        return entities.stream()
                .map(this::mapToDomainUnion)
                .collect(Collectors.toList());
    }

    // ==========================================
    // CÁC HÀM MAPPER (Chuyển Entity sang Domain)
    // ==========================================

    private Member mapToDomainMember(MemberEntity entity) {
        return Member.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .gender(entity.getGender())
                .generation(entity.getGeneration())
                .avatarUrl(entity.getAvatarUrl())
                .birthday(entity.getBirthday())
                .deathday(entity.getDeathday())
                .isAlive(entity.isAlive())
                .biography(entity.getBiography())
                .build();
    }

    private Union mapToDomainUnion(UnionEntity entity) {
        List<Union.ChildOrder> domainChildren = entity.getChildren().stream()
                .map(childEntity -> new Union.ChildOrder(childEntity.getChildId(), childEntity.getOrderInFamily()))
                .collect(Collectors.toList());

        return Union.builder()
                .id(entity.getId())
                .husbandId(entity.getHusbandId())
                .wifeId(entity.getWifeId())
                .children(domainChildren)
                .build();
    }
}