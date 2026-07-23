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
package org.trie4j.patricia;

import org.trie4j.MapNode;

public class MapTailPatriciaTrieNodeAdapter<T> implements MapNode<T> {

    public MapTailPatriciaTrieNodeAdapter(MapTailPatriciaTrieNode<T> node, CharSequence tails) {
        this.node = node;
        this.tails = tails;
    }

    public MapTailPatriciaTrieNode<T> getNode() {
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
    public char[] getLetters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isTerminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private MapTailPatriciaTrieNode<T> node;

    private CharSequence tails;
}
