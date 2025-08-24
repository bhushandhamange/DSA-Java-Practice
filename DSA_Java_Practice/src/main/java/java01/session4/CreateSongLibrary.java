package java01.session4;

public class CreateSongLibrary {

	String title;
    String artist;
    int count;

    public CreateSongLibrary(String title, String artist){
        this.title = title;
        this.artist = artist;
    }

    public String getArtist(){
        return artist;
    }

    public String getTitle(){
        return title;
    }

    public int howMany(int count){
        this.count = this.count + count;
        return this.count;
    }

    public static void main(String args[]) {
    	CreateSongLibrary hikaruNara = new CreateSongLibrary("Hikaru Nara", "Goose House");
        assert hikaruNara.getArtist().equals("Goose House") : "Expect \"Goose House\" for getArtist() when Solution = [\"Hikaru Nara\", \"Goose House\"]";
        assert hikaruNara.getTitle().equals("Hikaru Nara") : "Expect \"Hikaru Nara\" for getTitle() when Solution = [\"Hikaru Nara\", \"Goose House\"]";
        assert hikaruNara.howMany(5) == 5 : "howMany for Hikaru Naru => 3";
        assert hikaruNara.howMany(22) == 27 : "howMany for Hikaru Naru => 27";

        System.out.println("All test cases in main function passed");

    }
}


/*
Problem Description
Your job is to create a class called Solution, which represents a song. Create attributes and methods to satisfy this requirement:

A new song (Solution object) will take two parameters, title and artist.

Solution soulMeetsBody = new Solution("Soul Meets Body", "Death Cab for Cutie");

soulMeetsBody.getTitle() => "Soul Meets Body";
soulMeetsBody.getArtist() => "Death Cab for Cutie";

You will also have to create a method named `howMany()`. This method takes the number of people who listened to the song on a particular day as input and adds it to the existing total listener count across all days. It then returns the total listener count.
Example -

Song mountMoose = new Song("Soul Meets Body", "Death Cab for Cutie");

day 1 (or test 1) - mountMoose.howMany(5)); => 5

(They are 5 listeners for the song so far)

day 2 - mountMoose.howMany(10); => 15

(We already had 5 listeners, now 10 more, so 5 + 10 is 15)

(Source: Codewars)


Hint: Create the attributes in the Solution class - title, artist and songListenerCount. Initialize these to appropriate values in the constructor.

Hint: Check the main function and implement the functions expected by it.

Hint: For the howMany() function, take the input value, add it to the existing count and return the resulting count.


Sample Input 1
Solution hikaruNara = new Solution("Hikaru Nara", "Goose House");

hikaruNara.getArtist();

hikaruNara.getTitle();

hikaruNara.howMany(5);

hikaruNara.howMany(22);

Sample Output 1
Goose House

Hikaru Nara

5

27

Explanation 1
For the current song object "hikaruNara"

"Goose House" is the artist's name.

"Hikaru Nara" is the title.

5 is the listener count after one update.

27 is the listener count after two updates, 5 + 22 = 27.
*/