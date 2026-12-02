package se.iths.vincent.labb3.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.vincent.labb3.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}
