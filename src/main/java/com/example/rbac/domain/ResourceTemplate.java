package com.example.rbac.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resource_templates")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ResourceTemplate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String code;
    
    private String description;
}
