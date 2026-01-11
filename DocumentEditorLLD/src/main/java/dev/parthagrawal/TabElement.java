package dev.parthagrawal;

public class TabElement implements DocumentElement{
    @Override
    public String render() {
        System.out.println("Adding new tab");
        return "\t";
    }
}
