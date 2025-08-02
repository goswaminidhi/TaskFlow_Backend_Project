package com.TaskFlow.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "User_Name")
    private String name;

    @Column(name = "User_Email")
    private String email;

    @Column(name = "User_Password")
    private String password;

    @Column(name = "User_Role")
    private String role = "ROLE_USER";  // ROLE_USER or ROLE_ADMIN

    private boolean enabled = true;

    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonManagedReference
    Set<Task>  tasks = new HashSet<>();

}
