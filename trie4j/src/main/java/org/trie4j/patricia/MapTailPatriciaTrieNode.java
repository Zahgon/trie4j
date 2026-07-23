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

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import org.trie4j.tail.TailCharIterator;

public class MapTailPatriciaTrieNode<T> extends org.trie4j.patricia.TailPatriciaTrieNode implements Serializable {

    public MapTailPatriciaTrieNode(char firstChar, int tailIndex, boolean terminated, MapTailPatriciaTrieNode<T>[] children) {
        super(firstChar, tailIndex, terminated, children);
    }

    public MapTailPatriciaTrieNode(char firstChar, int tailIndex, boolean terminated, MapTailPatriciaTrieNode<T>[] children, T value) {
        super(firstChar, tailIndex, terminated, children);
        this.value = value;
    }

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValue(T value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char[] getLetters(CharSequence tails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public MapTailPatriciaTrieNode<T> getChild(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public MapTailPatriciaTrieNode<T>[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setChildren(TailPatriciaTrieNode[] children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SuppressWarnings("unchecked")
    public TailPatriciaTrieNode addChild(int index, TailPatriciaTrieNode n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private T value;

    private static final long serialVersionUID = 3917921848712069426L;
}
