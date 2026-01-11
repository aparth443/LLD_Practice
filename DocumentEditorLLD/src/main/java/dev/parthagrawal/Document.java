package dev.parthagrawal;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Document {
    StringBuilder documentTexts = new StringBuilder();
    private List<DocumentElement> documentElements;

    public Document(){
        documentElements = new ArrayList<>();
    }

    public void addElement(DocumentElement docEle){
        documentElements.add(docEle);
        documentTexts.append(docEle.render());
    }

    public String renderDocument(){
        return documentTexts.toString();
    }

    public void renderDocumentToFile() throws IOException {
        try(FileWriter fileWriter = new FileWriter("document.txt")){
            fileWriter.write(documentTexts.toString());
        }
    }
}
