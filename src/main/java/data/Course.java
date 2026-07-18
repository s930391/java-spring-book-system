package data;

import lombok.Data;

@Data
public class Course {

    private String cid;        // 書籍代碼
    private String courseName; // 書名
    private String author;     // 作者
    private String publisher;  // 出版社

    public Course() {}

    public Course(String cid, String courseName, String author, String publisher) {
        this.setCid(cid);
        this.setCourseName(courseName);
        this.setAuthor(author);
        this.setPublisher(publisher);
    }

    public String getCid() {
        return cid;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }
}