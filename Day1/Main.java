 
 enum WeekDays{

    Monday(1010,"monday"),
    Tuesday(1020,"tuesday"),
    Wednesday(1030,"wednesday"),
    Thursday(1040,"thursday"),
    Friday(1050,"friday"),
    Saturday(1060,"saturday"),
    Sunday(1070,"sunday");

    private int dayCode;
    private String dayName;

    WeekDays(int dayCode, String dayName) {
        this.dayCode = dayCode;
        this.dayName = dayName;
    }
    public int getDayCode() {
        return dayCode;
    }
    public String getDayName() {
        return dayName;
    }
    
}
 public class Main {
    public static void main(String[] args) {
        WeekDays today = WeekDays.Wednesday;
        System.out.println("Today is: " + today.getDayName() + " with code: " + today.getDayCode());
    

    for(WeekDays day : WeekDays.values()) {
        System.out.println(day.getDayCode() + " : " + day.getDayName());
    }
}
}