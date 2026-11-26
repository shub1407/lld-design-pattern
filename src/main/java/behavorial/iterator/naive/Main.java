package behavorial.iterator.naive;

import java.util.ArrayList;
import java.util.List;

class Song{
    private final String  name;

    public Song(String name)
    {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Playlist{
    private List<Song> songs = new ArrayList<>();

    public void addSong(Song s){
        songs.add(s);
    }

    public List<Song> getSongs()
    {
        return songs;
    }
}


public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();

        playlist.addSong(new Song("Shape of You"));
        playlist.addSong(new Song("Knife Brows"));
        playlist.addSong(new Song("Not guilty"));

        List<Song> allSongs = playlist.getSongs();

        for(Song s : allSongs)
        {
            System.out.println("Playing: "+s.getName());
        }



    }
}
