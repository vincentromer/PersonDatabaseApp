package se.iths.vincent.labb3.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Getter
    private String title;

    @Setter
    @ManyToOne(optional = false)
    @JoinColumn(name = "person_id")
    private Person person;

    protected Task() {}

    public Task(String title) {
        this.title = title;
    }


}
