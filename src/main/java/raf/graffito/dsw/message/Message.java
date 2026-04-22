package raf.graffito.dsw.message;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Message {

    private String content;
    private String type;
    private Date date = new Date();

    public Message(String content, String type) {
        this.content = content;
        this.type = type;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy. HH:mm");
        return "[" + type + "][" + sdf.format(date) + "] " + content;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
