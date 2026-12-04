package se.iths.vincent.labb3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.vincent.labb3.model.Person;
import se.iths.vincent.labb3.model.Task;
import se.iths.vincent.labb3.model.repository.PersonRepository;
import se.iths.vincent.labb3.model.repository.TaskRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Main implements CommandLineRunner {

    PersonRepository personRepository;
    TaskRepository taskRepository;
    IOHandler ioHandler;

    public Main(PersonRepository personRepository, TaskRepository taskRepository) {
        this.personRepository = personRepository;
        this.taskRepository = taskRepository;
        ioHandler = new IOHandler();
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        boolean quit = false;
        while (!quit) {
            ioHandler.print("""
                1. Create new person
                2. List all persons
                3. Add a task to a person
                4. Exit application
                """);
            String choice = ioHandler.prompt("Which choice? ");

            switch (choice) {
                case "1" -> {
                    Person person;

                    String firstName = ioHandler.prompt("Enter first name: ");
                    String lastName = ioHandler.prompt("Enter last name: ");
                    String dobInput = ioHandler.prompt("Enter date of birth (YYYY-MM-DD): ");
                    String incomeInput = ioHandler.prompt("Enter income: ");

                    LocalDate dob = LocalDate.parse(dobInput);
                    Double income = Double.parseDouble(incomeInput);

                    person = new Person(firstName, lastName, dob, income);
                    personRepository.save(person);

                    ioHandler.print("Successfully saved new person");
                }
                case "2" -> {
                    List<Person> personList = personRepository.findAll();
                    for (Person person : personList) {
                        ioHandler.print(person.toString());
                    }
                    ioHandler.prompt("\nPress enter to continue");
                    ioHandler.print("");

                }
                case "3" -> {
                    String personIdInput = ioHandler.prompt("Enter id of person: ");
                    String taskTitle = ioHandler.prompt("Enter title of task: ");

                    Integer personId = Integer.parseInt(personIdInput);

                    Task task = new Task(taskTitle);

                    Optional<Person> person = personRepository.findById(personId);

                    if (person.isPresent()) {
                        task.setPerson(person.get());
                        taskRepository.save(task);
                    }
                    else {
                        ioHandler.print("Could not find person");
                    }
                }
                case "4" -> {
                    quit = true;
                    ioHandler.print("Quitting application...");
                }
                default -> ioHandler.print("Please enter a valid choice");
           }

        }
    }
}
