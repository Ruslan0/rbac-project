package com.example.rbac.repository;

import com.example.rbac.domain.PermissionRule;
import com.example.rbac.domain.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface PermissionRuleRepository extends JpaRepository<PermissionRule, Long> {
    
    @Query("SELECT pr FROM PermissionRule pr LEFT JOIN FETCH pr.operations WHERE pr.role IN :roles AND pr.resourceTemplate.code = :templateCode")
    List<PermissionRule> findAllByRolesAndResourceTemplateCode(@Param("roles") Set<Role> roles, @Param("templateCode") String templateCode);
}
