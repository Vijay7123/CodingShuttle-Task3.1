package com.maverick.tasks.Task3_1.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Professor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(mappedBy = "professor", cascade = CascadeType.ALL) // inverse side.
    private List<Subjects> subjects = new ArrayList<>();

    @ManyToMany(mappedBy="professors") // inverse side.
    private List<Students> students = new ArrayList<>();

}
