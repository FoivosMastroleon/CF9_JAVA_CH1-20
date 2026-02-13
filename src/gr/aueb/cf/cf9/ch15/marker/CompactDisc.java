package gr.aueb.cf.cf9.ch15.marker;

public class CompactDisc implements  Item{
    private int id;
    private String title;

    public CompactDisc(){


    }

    public CompactDisc(int id, String title) {
        this.id = id;
        this.title = title;
    }
}
