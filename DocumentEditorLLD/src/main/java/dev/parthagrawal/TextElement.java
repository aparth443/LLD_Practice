package dev.parthagrawal;

public class TextElement implements DocumentElement{
    private String text;

    public TextElement(String text){
        this.text = text;
    }
    @Override
    public String render() {
        System.out.println("Adding some text!");
        return text;
    }
}
