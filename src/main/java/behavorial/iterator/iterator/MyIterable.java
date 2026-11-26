package behavorial.iterator.iterator;



public interface MyIterable<T> {
    MyIterator<T> createIterator();
}
