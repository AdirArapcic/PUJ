
package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class Complaint {

    @BsonId
    private ObjectId id;
    private String title;
    private String category;
    private String location;
    private String date;
    private String status;
    private String description;
    private String reportedBy;

    public Complaint() {}

    public Complaint(String title, String category, String location, String date,
                     String status, String description, String reportedBy) {
        this.title = title;
        this.category = category;
        this.location = location;
        this.date = date;
        this.status = status;
        this.description = description;
        this.reportedBy = reportedBy;
    }

    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }

    @Override
    public String toString() {
        return "Complaint: " + title + ", " + category + ", " + location
                + ", " + date + ", " + status + ", " + description + ", " + reportedBy;
    }
}
