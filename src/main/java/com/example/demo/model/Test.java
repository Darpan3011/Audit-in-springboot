package com.example.demo.model;

import com.example.demo.model.helper.Audit;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "test")
@Slf4j
public class Test extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String description;

    @PrePersist
    public void prePersist() {
        log.error("PrePersist method called {} {} {}", id, name, description);
    }

    @PostPersist
    public void postPersist() {
        log.error("PostPersist method called {} {} {}", id, name, description);
    }

    @PreUpdate
    public void preUpdate() {
        log.error("PreUpdate method called {} {} {}", id, name, description);
    }

    @PostUpdate
    public void postUpdate() {
        log.error("PostUpdate method called {} {} {}", id, name, description);
    }

    @PreRemove
    public void preRemove() {
        log.error("PreRemove method called {} {} {}", id, name, description);
    }

    @PostRemove
    public void postRemove() {
        log.error("PostRemove method called {} {} {}", id, name, description);
    }
}
