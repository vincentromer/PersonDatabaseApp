package se.iths.vincent.labb3.model;


import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    @Getter
    private Integer id;

    @Column(nullable = false, length = 20)
    @Getter
    private String firstName;

    @Column(nullable = false, length = 20)
    @Getter
    private String lastName;

    @Getter
    private LocalDate dob;

    @Getter
    private Double income;

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @Getter
    private List<Task> tasks = new ArrayList<>();

    protected Person() {}

    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }
    @Override
    public String toString() {
        return "["+id+"]" + " - "
                + firstName + " " + lastName
                + ", Born: " + dob
                + ", Income: " + income;
    }


/*    public void addTask(Task task) {
        tasks.add(task);
        task.setPerson(this);
    }*/
}
