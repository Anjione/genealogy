package com.genealogy.config;

import com.genealogy.domain.service.FamilyTreeDomainService;
import com.genealogy.ports.in.GetFamilyTreeUseCase;
import com.genealogy.ports.out.MemberStoragePort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Đánh dấu đây là file cấu hình hệ thống của Spring Boot
public class FamilyTreeConfig {

    /**
     * Khởi tạo Bean FamilyTreeDomainService và tự động nạp MemberStoragePort 
     * (được triển khai bởi MemberPersistenceAdapter) vào trong hàm dựng.
     */
    @Bean
    public GetFamilyTreeUseCase getFamilyTreeUseCase(MemberStoragePort memberStoragePort) {
        return new FamilyTreeDomainService(memberStoragePort);
    }
}