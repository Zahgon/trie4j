package org.trie4j.util;

import java.util.Iterator;

public abstract class IterableAdapter<T, U> implements Iterable<U> {

    public IterableAdapter(Iterable<T> orig) {
        this.orig = orig;
    }

    @Override
    public Iterator<U> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract U convert(T value);

    private Iterable<T> orig;
}
