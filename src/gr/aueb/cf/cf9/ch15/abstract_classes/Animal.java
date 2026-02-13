package gr.aueb.cf.cf9.ch15.abstract_classes;

public abstract class Animal {

    private long id;
    private  String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public abstract void speak();
    public void eat(){
        System.out.println("Eating" );
    }
}





