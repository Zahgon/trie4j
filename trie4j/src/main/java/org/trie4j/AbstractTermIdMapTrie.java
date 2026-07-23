/*
 * Copyright 2014 Takao Nakaguchi
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.trie4j;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Writer;
import java.util.Map;
import java.util.Map.Entry;
import java.util.NoSuchElementException;
import org.trie4j.util.Pair;

public abstract class AbstractTermIdMapTrie<T> implements Externalizable, MapTrie<T> {

    protected AbstractTermIdMapTrie() {
    }

    protected AbstractTermIdMapTrie(TermIdTrie trie) {
        this.trie = trie;
    }

    @Override
    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> commonPrefixSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("deprecation")
    @Override
    public int findWord(CharSequence chars, int start, int end, StringBuilder word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int findShortestWord(CharSequence chars, int start, int end, StringBuilder word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int findLongestWord(CharSequence chars, int start, int end, StringBuilder word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> predictiveSearch(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dump(Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void freeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class MapNodeAdapter implements MapNode<T> {

        public MapNodeAdapter(TermIdNode orig) {
            this.orig = orig;
        }

        @Override
        public char[] getLetters() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isTerminate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MapNode<T> getChild(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public MapNode<T>[] getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @SuppressWarnings("unchecked")
        public T getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void setValue(T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private TermIdNode orig;
    }

    @Override
    public MapNode<T> getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public T get(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public T put(String text, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T insert(String word, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class IterableAdapter extends org.trie4j.util.IterableAdapter<Pair<String, Integer>, Map.Entry<String, T>> {

        public IterableAdapter(Iterable<Pair<String, Integer>> iterable) {
            super(iterable);
        }

        @Override
        protected Entry<String, T> convert(final Pair<String, Integer> value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Override
    public Iterable<Map.Entry<String, T>> commonPrefixSearchEntries(final String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Entry<String, T>> predictiveSearchEntries(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TermIdTrie getTrie() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setTrie(TermIdTrie trie) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object[] getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void setValues(Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TermIdTrie trie;

    private Object[] values = {};
}
