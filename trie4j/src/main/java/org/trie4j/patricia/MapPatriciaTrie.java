/*
 * Copyright 2012 Takao Nakaguchi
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
package org.trie4j.patricia;

import java.io.Serializable;
import java.util.Map;
import org.trie4j.MapTrie;
import org.trie4j.util.Pair;

public class MapPatriciaTrie<T> extends PatriciaTrie implements Serializable, MapTrie<T> {

    @Override
    @SuppressWarnings("unchecked")
    public MapPatriciaTrieNode<T> getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public T insert(String text, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T put(String word, T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public MapPatriciaTrieNode<T> getNode(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Map.Entry<String, T>> commonPrefixSearchEntries(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Map.Entry<String, T>> predictiveSearchEntries(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MapPatriciaTrieNode<T> newNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected PatriciaTrieNode newNode(char[] letters, PatriciaTrieNode source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MapPatriciaTrieNode<T> newNode(char[] letters, boolean terminated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    protected MapPatriciaTrieNode<T>[] newNodeArray(PatriciaTrieNode... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class Entry implements Map.Entry<String, T> {

        public Entry(String key, MapPatriciaTrieNode<T> node) {
            this.key = key;
            this.node = node;
        }

        @Override
        public String getKey() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public T setValue(T value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private String key;

        private MapPatriciaTrieNode<T> node;
    }

    private class IterableAdapter extends org.trie4j.util.IterableAdapter<Pair<String, PatriciaTrieNode>, Map.Entry<String, T>> {

        public IterableAdapter(Iterable<Pair<String, PatriciaTrieNode>> orig) {
            super(orig);
        }

        @Override
        @SuppressWarnings("unchecked")
        protected Map.Entry<String, T> convert(Pair<String, PatriciaTrieNode> value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final long serialVersionUID = 2165079531157534766L;
}
