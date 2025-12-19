 
public class ActivityRecord extends HealthRecord {

 
    // PRIVATE ATTRIBUTE - ENCAPSULATION
    

    private int stps;

    
    // CONSTRUCTOR - USING INHERITANCE


    public ActivityRecord(String date, int steps) {
        super(date);        // Call parent constructor to set the date - INHERITANCE
        this.stps = steps; // Initialize the steps attribute specific to this class
    }

    
    // GETTER METHOD - ENCAPSULATION
    

    public int getSteps() {
        return stps;
    }

    
    // SETTER METHOD - ENCAPSULATION
    

    public void setSteps(int steps) {
        this.stps = steps;
    }

    
    // ADDITIONAL METHOD - CALORIE CALCULATION
    

    public double getCaloriesBurned() {
        return stps * 0.04;
    }

    
    // OVERRIDDEN METHOD - POLYMORPHISM

    @Override
    public void displayRecord() {
        System.out.println(" Activity Record ");
        System.out.println("Date: " + getDate());  // Using inherited method from parent
        System.out.println("Steps Walked: " + stps);
        System.out.println("Calories Burned: " + String.format("%.2f", getCaloriesBurned()) + " kcal");
        System.out.println(" \n end");
    }
}