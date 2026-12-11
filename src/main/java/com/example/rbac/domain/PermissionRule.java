package com.example.rbac.domain;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity
@Table(name = "permission_rules")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PermissionRule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    private ResourceTemplate resourceTemplate;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "permission_rule_operations", joinColumns = @JoinColumn(name = "permission_rule_id"))
    @Enumerated(EnumType.STRING)
    private Set<AccessOperation> operations;
}
