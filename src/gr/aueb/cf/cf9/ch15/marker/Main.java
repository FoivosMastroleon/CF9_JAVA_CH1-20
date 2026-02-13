package gr.aueb.cf.cf9.ch15.marker;

import gr.aueb.cf.cf9.ch11.Product;

public class Main {

    public static void main(String[] args) {
        Item book = new Book();

        Item cd = new CompactDisc(2, "CD A");



        deliver(cd);
    }

    public static void deliver(Item item){
        if (item instanceof Book) {
            System.out.println("Delivering book");

        } else if (item instanceof CompactDisc) {
            System.out.println("Delivering Cd...");
        } else {
            throw  new  AssertionError("Unknown item type!");
        }
    }
}
