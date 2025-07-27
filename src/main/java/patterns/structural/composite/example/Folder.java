package patterns.structural.composite.example;

import java.util.ArrayList;

public class Folder implements FileSystemComponent{

    private String name;
    private ArrayList<FileSystemComponent> contents = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void add(FileSystemComponent file){
        this.contents.add(file);
    }

    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "+ Folder: " + this.name);
        this.contents.forEach(content -> content.showDetails(indent + " "));
    }
}
