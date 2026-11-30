
class Player {
    String name;

    Player(String name) {
        this.name = name;
    }

    void play() {
        System.out.println(name + " is playing");
    }
}

class CricketPlayer extends Player {
    CricketPlayer(String name) {
        super(name);
    }

    void play() {
        System.out.println(name + " is playing Cricket");
    }
}

class FootballPlayer extends Player {
    FootballPlayer(String name) {
        super(name);
    }

    void play() {
        System.out.println(name + " is playing Football");
    }
}

public class PlayerDemo {
    public static void main(String[] args) {

        Player p;

        p = new CricketPlayer("Rahul");
        p.play();

        p = new FootballPlayer("Messi");
        p.play();
    }
}
