package se.iths.vincent.labb3;

public class IOHandler {

    public void println(String text) {
        IO.println(text);
    }

    public String prompt(String prompt) {
        return IO.readln(prompt).trim();
    }

}
