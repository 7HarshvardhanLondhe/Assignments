
class Artist {
    String name;

    Artist(String name) {
        this.name = name;
    }

    void perform() {
        System.out.println(name + " is performing");
    }
}

class Painter extends Artist {
    Painter(String name) {
        super(name);
    }

    void perform() {
        System.out.println(name + " is painting");
    }
}

class Musician extends Artist {
    Musician(String name) {
        super(name);
    }

    void perform() {
        System.out.println(name + " is playing music");
    }
}

class Actor extends Artist {
    Actor(String name) {
        super(name);
    }

    void perform() {
        System.out.println(name + " is acting in a movie");
    }
}

public class ArtistDemo {
    public static void main(String[] args) {

        Artist a;

        a = new Painter("Rahul");
        a.perform();

        a = new Musician("Amit");
        a.perform();

        a = new Actor("Priya");
        a.perform();
    }
}
