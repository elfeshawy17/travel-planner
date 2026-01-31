package org.ecommercapp.traveldestinationplanner.destination.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ecommercapp.traveldestinationplanner.user.entity.User;

import java.util.Set;

@Entity
@Table(name = "destinations")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private String capital;

    @Column(nullable = false)
    private String region;

    @Column(nullable = false)
    private Long population;

    @Column(nullable = false)
    private String currency;

    @Column(nullable = false)
    private String flag;

    @ManyToMany(mappedBy = "destinations")
    private Set<User> users;

}