package com.suren.SpringBootSecurityJwtMySQL.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Set;


@Data
@Entity
@Table(name = "usertab")
public class User {

    @Id
    @GeneratedValue
    private Integer id;
    private String name;
    private String username;
    private String password;
    @ElementCollection
    @CollectionTable(
            name = "rolestab",
            joinColumns = @JoinColumn(name = "id")
    )
    @Column(name = "role")
    private Set<String> roles;
}
