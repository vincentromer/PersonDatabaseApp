package se.iths.vincent.labb3.model.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import se.iths.vincent.labb3.model.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    /*
    JOIN FETCH is used to get a Person with their tasks since the tasks list uses FetchType.LAZY.
    If you try to call getTasks() on a Person retrieved with findById(), it will throw a LazyInitializationException.
    A LEFT JOIN is used specifically, to include Persons who do not have any tasks.
    (LEFT JOINs will include columns that don't have any matches, i.e. Persons with no tasks)
    */
    @Query("SELECT p FROM Person p LEFT JOIN FETCH p.tasks WHERE p.id = :personId")
    Optional<Person> findPersonWithTasks(Integer personId);
}
