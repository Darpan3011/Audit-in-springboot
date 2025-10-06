package com.example.demo.model.helper;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@NoArgsConstructor
@MappedSuperclass
//This annotation is used in JPA to indicate that the class is not a complete entity itself, but its fields will be inherited by other entity classes.
//It allows you to define common fields (like createdBy, createdDate, etc.) in one place and reuse them across multiple entities
//The class itself won't be mapped to a database table, but its fields will be included in the tables of the entities that extend it
@EntityListeners(AuditingEntityListener.class)
@SuperBuilder
public class Audit {
    @CreatedDate
    @Column(updatable = false)
    private Date createdAt;
    
    @LastModifiedDate
    private Date updatedAt;
    
    @CreatedBy
    @Column(updatable = false)
    private String createdBy;
    
    @LastModifiedBy
    private String lastModifiedBy;
}
