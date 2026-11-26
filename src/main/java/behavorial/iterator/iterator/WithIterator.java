package behavorial.iterator.iterator;


import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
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

class Playlist implements MyIterable<Song>{

    List<Song> songs = new ArrayList<>();

    public void add(Song s)
    {
        songs.add(s);
    }

    @Override
    public MyIterator<Song> createIterator() {
        return new PlaylistIterator(songs);
    }

    public MyIterator<Song> createReverseIterator()
    {
        return new ReversePlaylistIterator(songs);
    }

}




public class WithIterator {
    public static void main(String[] args) {

        Playlist p = new Playlist();
        p.add(new Song("1. Knife Brows"));
        p.add(new Song("2. Not guilty"));
        p.add(new Song("3. Rubicorn"));

        MyIterator<Song> it = p.createIterator();

        while (it.hasNext())
        {
            System.out.println(it.next().getName());
        }

        System.out.println("-------- Printing Reverse ------------");
        MyIterator<Song> itR = p.createReverseIterator();

        while (itR.hasNext())
        {
            System.out.println(itR.next().getName());
        }


    }
}
