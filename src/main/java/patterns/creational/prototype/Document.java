package patterns.creational.prototype;

public class Document {
    protected String title;
    protected String content;
    protected String author;

    public Document( String title, String content, String author) {
        this.author = author;
        this.content = content;
        this.title = title;
    }

     public void displayInfo(){
         System.out.println(this.toString());
     }

     public Document clone(){
        return new Document(this.title, this.content, this.author);
     }

    @Override
    public String toString() {
        return "Document{" +
                "title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
