package behavorial.iterator.iterator;


import java.util.List;

class PlaylistIterator implements MyIterator<Song> {
    private List<Song> songs;
    private int pos;

    PlaylistIterator(List<Song> songs)
    {
        this.songs = songs;
        pos = 0;
    }
    @Override
    public boolean hasNext() {
        // abhi jis index par hai wo return nhi hua hai
        // wo access tb hoga jb next call kregene
        // size = 5 & pos = 4
        // last element par hai pointer, but wo access nhi hua hai
        return pos < songs.size();
    }

    @Override
    public Song next() {

        Song s = songs.get(pos);
        pos++;
        return s;

    }
}

class ReversePlaylistIterator implements MyIterator<Song> {
    List<Song> songs;
    int pos;
    ReversePlaylistIterator(List<Song> songs)
    {
        this.songs = songs;
        pos = songs.size() - 1;
    }
    @Override
    public boolean hasNext() {
        return pos >= 0;
    }

    @Override
    public Song next() {
        Song s = songs.get(pos);
        pos--;
        return s;
    }
}

public class ConcreteIterators {
}
