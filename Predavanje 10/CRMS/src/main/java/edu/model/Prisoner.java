
package edu.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.types.ObjectId;

public class Prisoner {

    @BsonId
    private ObjectId id;
    private String prisonerId;
    private String name;

    // preko ova dva id-a povezujemo zatvorenika sa dosjeom i optuznicom
    private ObjectId criminalRecordId;
    private ObjectId chargeSheetId;

    private String crime;
    private String prison;
    private String sentence;
    private String status;
    private String dateIncarcerated;
    private String addedBy;

    public Prisoner() {}

    public Prisoner(String prisonerId, String name, ObjectId criminalRecordId,
                    ObjectId chargeSheetId, String crime, String prison,
                    String sentence, String status, String dateIncarcerated,
                    String addedBy) {
        this.prisonerId = prisonerId;
        this.name = name;
        this.criminalRecordId = criminalRecordId;
        this.chargeSheetId = chargeSheetId;
        this.crime = crime;
        this.prison = prison;
        this.sentence = sentence;
        this.status = status;
        this.dateIncarcerated = dateIncarcerated;
        this.addedBy = addedBy;
    }

    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }

    public String getPrisonerId() { return prisonerId; }
    public void setPrisonerId(String prisonerId) { this.prisonerId = prisonerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ObjectId getCriminalRecordId() { return criminalRecordId; }
    public void setCriminalRecordId(ObjectId criminalRecordId) {
        this.criminalRecordId = criminalRecordId;
    }

    public ObjectId getChargeSheetId() { return chargeSheetId; }
    public void setChargeSheetId(ObjectId chargeSheetId) {
        this.chargeSheetId = chargeSheetId;
    }

    public String getCrime() { return crime; }
    public void setCrime(String crime) { this.crime = crime; }

    public String getPrison() { return prison; }
    public void setPrison(String prison) { this.prison = prison; }

    public String getSentence() { return sentence; }
    public void setSentence(String sentence) { this.sentence = sentence; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDateIncarcerated() { return dateIncarcerated; }
    public void setDateIncarcerated(String dateIncarcerated) {
        this.dateIncarcerated = dateIncarcerated;
    }

    public String getAddedBy() { return addedBy; }
    public void setAddedBy(String addedBy) { this.addedBy = addedBy; }

    @Override
    public String toString() {
        return "Prisoner: " + prisonerId + ", " + name + ", " + crime + ", "
                + prison + ", " + sentence + ", " + status;
    }
}
