package dev.parthagrawal;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Document document = new Document();
        document.addElement(new TextElement("Hello World!"));
        document.addElement(new ImageElement("helloworld.png"));
        document.addElement(new NewLineElement());
        document.addElement(new TabElement());
        document.addElement(new TextElement("Document ends!"));
        DocumentEditor documentEditor = new DocumentEditor(document);
        System.out.println(documentEditor.renderDocument());
        documentEditor.renderDocumentToFile();
    }
}