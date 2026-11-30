class Artist {
    String artistName;
    int age;

    Artist(String artistName, int age) {
        this.artistName = artistName;
        this.age = age;
    }
}

class Painter extends Artist {
    String paintingStyle;

    Painter(String name, int age, String paintingStyle) {
        super(name, age);
        this.paintingStyle = paintingStyle;
    }
}

class Musician extends Artist {
    String instrument;

    Musician(String name, int age, String instrument) {
        super(name, age);
        this.instrument = instrument;
    }

    String getInstrument() {
        return instrument;
    }
}

class Actor extends Artist {
    String filmIndustry;

    Actor(String name, int age, String filmIndustry) {
        super(name, age);
        this.filmIndustry = filmIndustry;
    }
}

public class CulturalFest {

    static void checkMusicEventEligibility(Artist artist) {

        if (artist instanceof Musician) {

            Musician m = (Musician) artist;

            System.out.println(
                "Musician " + m.artistName +
                " is allowed for the Music Event and is playing " +
                m.getInstrument() + "."
            );

        } else {

            System.out.println(
                artist.artistName +
                " is not allowed for the Music Event."
            );
        }
    }

    public static void main(String[] args) {

        Artist[] artists = new Artist[3];

        artists[0] = new Painter("Rahul", 25, "Oil Painting");

        artists[1] = new Musician("Amit", 28, "Guitar");

        artists[2] = new Actor("Priya", 24, "Bollywood");

        for (int i = 0; i < artists.length; i++) {

            checkMusicEventEligibility(artists[i]);

        }
    }
}

