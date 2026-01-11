package dev.parthagrawal;

import java.io.IOException;

public class DocumentEditor {
    private Document document;

    public DocumentEditor(Document d){
        this.document = d;
    }
    public String renderDocument(){
         return document.renderDocument();
    }

    public void renderDocumentToFile() throws IOException {
         document.renderDocumentToFile();
    }
}
