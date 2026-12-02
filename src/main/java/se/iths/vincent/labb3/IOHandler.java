package se.iths.vincent.labb3;

public class IOHandler {

    public void print(String message) {
        IO.println(message);
    }

    public String prompt(String prompt) {
        return IO.readln(prompt);
    }

}
