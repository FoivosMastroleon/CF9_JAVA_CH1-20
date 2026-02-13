package gr.aueb.cf.cf9.ch15;

public class Cat  implements ISpeakable{
    private String name;


    @Override
    public void speak() {
        System.out.println(name + "Qhifsa");

    }


    public Cat(){

    }
    public Cat (String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name= name;
    }

}
