import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class MyMarvelCollection implements Iterable<Film> {
    private int size = 0;
    private Film[] movies;

    public MyMarvelCollection (Film[] movies)
    {
        this.movies = movies;
    }

    public void add(Film movie) {
        movies[size] = movie;
        size++;
    }

    private class MarvelIterator implements Iterator<Film> {
        private int i = 0;

        @Override
        public boolean hasNext() {
            return i < size;
        }

        @Override
        public Film next() {
            return(movies[i++]);
        }
    }

    @Override
    public Iterator<Film> iterator() {
        return new MarvelIterator();
    }

    @Override
    public void forEach(Consumer<? super Film> action) {
        Iterable.super.forEach(action);
    }

    @Override
    public Spliterator<Film> spliterator() {
        return Iterable.super.spliterator();
    }
}

