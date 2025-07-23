package patterns.structural.composite;

public class App {
    public static void main(String[] args) {
        FolderComposite root = new FolderComposite("raíz");
        FileLeaf file1 = new FileLeaf("README.md");
        FileLeaf file2 = new FileLeaf("pattern.java");

        FolderComposite subFolder = new FolderComposite("src");
        subFolder.add(new FileLeaf("Main.java"));
        subFolder.add(new FileLeaf("Utils.java"));

        root.add(file1);
        root.add(file2);
        root.add(subFolder);

        root.display("");
    }
}
