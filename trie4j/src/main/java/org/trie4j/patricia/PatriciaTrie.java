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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.trie4j.AbstractTrie;
import org.trie4j.NodeVisitor;
import org.trie4j.Trie;
import org.trie4j.util.Pair;

public class PatriciaTrie extends AbstractTrie implements Serializable, Trie {

    public PatriciaTrie() {
    }

    public PatriciaTrie(String... words) {
        for (String s : words) insert(s);
    }

    @Override
    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PatriciaTrieNode getNode(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> commonPrefixSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Pair<String, PatriciaTrieNode>> commonPrefixSearchWithNode(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> predictiveSearch(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Pair<String, PatriciaTrieNode>> predictiveSearchWithNode(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insert(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatriciaTrieNode insert(PatriciaTrieNode node, String letters, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(NodeVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PatriciaTrieNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatriciaTrieNode newNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatriciaTrieNode newNode(char[] letters, PatriciaTrieNode source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatriciaTrieNode newNode(char[] letters, boolean terminated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PatriciaTrieNode[] newNodeArray(PatriciaTrieNode... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void enumLetters(PatriciaTrieNode node, String prefix, List<String> letters) {
        for (PatriciaTrieNode child : node.getChildren()) {
            String text = prefix + new String(child.getLetters());
            if (child.isTerminate())
                letters.add(text);
            enumLetters(child, text, letters);
        }
    }

    private static void enumLettersWithNode(PatriciaTrieNode node, String prefix, List<Pair<String, PatriciaTrieNode>> letters) {
        for (PatriciaTrieNode child : node.getChildren()) {
            String text = prefix + new String(child.getLetters());
            if (child.isTerminate())
                letters.add(Pair.create(text, child));
            enumLettersWithNode(child, text, letters);
        }
    }

    private int size;

    private int nodeSize;

    private PatriciaTrieNode root = newNode();

    private static final long serialVersionUID = -7611399538600722195L;
}
