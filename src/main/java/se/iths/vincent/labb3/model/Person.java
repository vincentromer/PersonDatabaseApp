package se.iths.vincent.labb3.model;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "person_id")
    private Integer id;

    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;

    protected Person() {}

    public Person(String firstName, String lastName, LocalDate dob, Double income) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return "["+id+"]" + " - "
                + firstName + " " + lastName
                + ", Born: " + dob
                + ", Income: " + income;
    }
}
