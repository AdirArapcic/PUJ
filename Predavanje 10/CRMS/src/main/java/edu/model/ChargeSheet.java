
package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class ChargeSheet {

    @BsonId
    private ObjectId id;
    private String caseNumber;

    // ovdje cuvamo id kriminalnog dosjea sa kojim je optuznica povezana
    private ObjectId criminalRecordId;

    private String criminalName;
    private String crimeTitle;
    private String charges;
    private String dateFiled;
    private String status;
    private String filedBy;

    public ChargeSheet() {}

    public ChargeSheet(String caseNumber, ObjectId criminalRecordId, String criminalName,
                       String crimeTitle, String charges, String dateFiled,
                       String status, String filedBy) {
        this.caseNumber = caseNumber;
        this.criminalRecordId = criminalRecordId;
        this.criminalName = criminalName;
        this.crimeTitle = crimeTitle;
        this.charges = charges;
        this.dateFiled = dateFiled;
        this.status = status;
        this.filedBy = filedBy;
    }

    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getCaseNumber() { return caseNumber; }
    public void setCaseNumber(String caseNumber) { this.caseNumber = caseNumber; }

    public ObjectId getCriminalRecordId() { return criminalRecordId; }
    public void setCriminalRecordId(ObjectId criminalRecordId) {
        this.criminalRecordId = criminalRecordId;
    }

    public String getCriminalName() { return criminalName; }
    public void setCriminalName(String criminalName) { this.criminalName = criminalName; }

    public String getCrimeTitle() { return crimeTitle; }
    public void setCrimeTitle(String crimeTitle) { this.crimeTitle = crimeTitle; }

    public String getCharges() { return charges; }
    public void setCharges(String charges) { this.charges = charges; }

    public String getDateFiled() { return dateFiled; }
    public void setDateFiled(String dateFiled) { this.dateFiled = dateFiled; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getFiledBy() { return filedBy; }
    public void setFiledBy(String filedBy) { this.filedBy = filedBy; }

    @Override
    public String toString() {
        return "ChargeSheet: " + caseNumber + ", " + criminalName + ", "
                + crimeTitle + ", " + charges + ", " + dateFiled + ", " + status;
    }
}
