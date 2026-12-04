package se.iths.vincent.labb3.model;

import jakarta.persistence.*;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String title;

    @ManyToOne(optional = false)
    @JoinColumn(name = "person_id")
    private Person person;

    protected Task() {}

    public Task(String title) {
        this.title = title;
    }


    public void setPerson(Person person) {
        this.person = person;
    }

}
