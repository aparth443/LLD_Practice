package dev.parthagrawal;

public class ImageElement implements DocumentElement{
    private String imageText;

    public ImageElement(String imageText){
        this.imageText = imageText;
    }
    @Override
    public String render() {
        String finalText = "[Image: " + imageText + " ]";
        System.out.println("Adding some image:");
        return finalText;
    }
}
