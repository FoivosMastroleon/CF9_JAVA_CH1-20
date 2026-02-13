package gr.aueb.cf.cf9.ch15;

public class Main {

    public static void main(String[] args) {
        ISpeakable cat = new Cat();
        ISpeakable dog = new Dog();

        doSpeak(cat);
        doSpeak(dog);
    }

    public static void  doSpeak(ISpeakable iSpeakable) {
        iSpeakable.speak();
    }
}
