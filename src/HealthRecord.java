
public class HealthRecord {

    
    // PRIVATE ATTRIBUTE - ENCAPSULATION
    

    private String date;

    
    // CONSTRUCTOR

    public HealthRecord(String date) {
        this.date = date;  // 'this' keyword refers to the current object's attribute
    }

    
    // GETTER METHOD - ENCAPSULATION
    

    public String getDate() {
        return date;
    }

    
    // METHOD TO BE OVERRIDDEN - POLYMORPHISM BASE
    

    public void displayRecord() {
        System.out.println("Date: " + date);
    }
}