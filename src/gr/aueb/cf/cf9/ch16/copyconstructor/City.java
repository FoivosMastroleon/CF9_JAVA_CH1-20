package gr.aueb.cf.cf9.ch16.copyconstructor;

public class City {
    private String description;

    public City() {


    }

    public City(String description) {
        this.description = description;
    }

    public City(City city){
        this.description = city.description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
