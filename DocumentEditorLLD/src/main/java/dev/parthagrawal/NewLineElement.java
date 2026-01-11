package dev.parthagrawal;

public class NewLineElement implements DocumentElement{
    @Override
    public String render() {
        System.out.println("Adding new line");
        return "\n";
    }
}