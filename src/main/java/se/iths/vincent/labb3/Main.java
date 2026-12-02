package se.iths.vincent.labb3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.vincent.labb3.model.Person;
import se.iths.vincent.labb3.model.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {

    PersonRepository personRepository;
    IOHandler ioHandler;

    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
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
                3. Exit application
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
                    quit = true;
                    ioHandler.print("Quitting application...");
                }
                default -> ioHandler.print("Please enter a valid choice");
           }

        }
    }
}
