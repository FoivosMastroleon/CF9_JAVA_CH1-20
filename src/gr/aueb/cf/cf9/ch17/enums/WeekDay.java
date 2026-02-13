package gr.aueb.cf.cf9.ch17.enums;

public enum WeekDay {
    SUNDAY("Sunday"),
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday");

    private String day;
    WeekDay(String day) {
        this.day = day;

    }

    public String getDay() {
        return day;
    }

}
