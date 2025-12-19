
public class DietRecord extends HealthRecord {

    
    // PRIVATE ATTRIBUTE - ENCAPSULATION
    

    private int calories;

    
    // CONSTRUCTOR - USING INHERITANCE
    

    public DietRecord(String date, int calories) {
        super(date);            // Call parent constructor to set the date - INHERITANCE
        this.calories = calories; // Initialize the calories attribute specific to this class
    }

    
    // GETTER METHOD - ENCAPSULATION

    public int getCalories() {
        return calories;
    }

    
    // SETTER METHOD - ENCAPSULATION
    

    public void setCalories(int calories) {
        this.calories = calories;
    }

    
    // ADDITIONAL METHOD - HEALTH STATUS EVALUATION

    public String getCalorieStatus() {
        if (calories < 1500) {
            return "Low - Consider eating more for adequate energy";
        } else if (calories <= 2500) {
            return "Normal - Good balanced intake";
        } else {
            return "High - Consider reducing intake for better health";
        }
    }

    
    // OVERRIDDEN METHOD - POLYMORPHISM
    

    @Override
    public void displayRecord() {
        System.out.println("Diet Record");
        System.out.println("Date: " + getDate());  // Using inherited method from parent
        System.out.println("Calories Consumed: " + calories + " kcal");
        System.out.println("Status: " + getCalorieStatus());
        System.out.println(" \n End");
    }
}