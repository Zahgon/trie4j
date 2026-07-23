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

public class TailPatriciaTrieNodeAdapter implements org.trie4j.Node {

    public TailPatriciaTrieNodeAdapter(TailPatriciaTrieNode node, CharSequence tails) {
        this.node = node;
        this.tails = tails;
    }

    public TailPatriciaTrieNode getNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.trie4j.Node getChild(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public org.trie4j.Node[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char getFirstLetter() {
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

    private TailPatriciaTrieNode node;

    private CharSequence tails;
}
