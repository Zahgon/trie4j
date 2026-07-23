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

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.trie4j.AbstractTrie;
import org.trie4j.Node;
import org.trie4j.Trie;
import org.trie4j.tail.FastTailCharIterator;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.tail.builder.SuffixTrieTailBuilder;
import org.trie4j.tail.builder.TailBuilder;
import org.trie4j.util.Pair;

public class TailPatriciaTrie extends AbstractTrie implements Serializable, Trie {

    public TailPatriciaTrie() {
        this(new SuffixTrieTailBuilder());
    }

    public TailPatriciaTrie(TailBuilder builder) {
        this.tailBuilder = builder;
        this.tails = builder.getTails();
    }

    public TailPatriciaTrie(Trie orig, TailBuilder builder) {
        this.tailBuilder = builder;
        this.tails = builder.getTails();
        this.root = cloneNode(orig.getRoot());
        this.size = orig.size();
        this.nodeSize = orig.nodeSize();
        trimToSize();
    }

    private TailPatriciaTrieNode cloneNode(Node node) {
        char[] letters = node.getLetters();
        char fc = letters.length == 0 ? (char) 0xffff : letters[0];
        int ti = letters.length < 2 ? -1 : tailBuilder.insert(letters, 1, letters.length - 1);
        Node[] orgChildren = node.getChildren();
        TailPatriciaTrieNode[] children = newNodeArray(orgChildren.length);
        for (int i = 0; i < children.length; i++) {
            children[i] = cloneNode(orgChildren[i]);
        }
        return new TailPatriciaTrieNode(fc, ti, node.isTerminate(), children);
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Node getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailPatriciaTrieNode getNode(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CharSequence getTails() {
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
    public Iterable<String> commonPrefixSearch(final String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Pair<String, TailPatriciaTrieNode>> commonPrefixSearchWithNode(final String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> predictiveSearch(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Iterable<Pair<String, TailPatriciaTrieNode>> predictiveSearchWithNode(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void enumLetters(TailPatriciaTrieNode node, String prefix, List<String> letters) {
        TailPatriciaTrieNode[] children = node.getChildren();
        if (children == null)
            return;
        for (TailPatriciaTrieNode child : children) {
            String text = prefix + new String(child.getLetters(tails));
            if (child.isTerminate())
                letters.add(text);
            enumLetters(child, text, letters);
        }
    }

    private void enumLettersWithNode(TailPatriciaTrieNode node, String prefix, List<Pair<String, TailPatriciaTrieNode>> letters) {
        TailPatriciaTrieNode[] children = node.getChildren();
        if (children == null)
            return;
        for (TailPatriciaTrieNode child : children) {
            String text = prefix + new String(child.getLetters(tails));
            if (child.isTerminate())
                letters.add(Pair.create(text, child));
            enumLettersWithNode(child, text, letters);
        }
    }

    @Override
    public void insert(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TailPatriciaTrieNode insert(TailPatriciaTrieNode node, String letters, int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void freeze() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailBuilder getTailBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        trimToSize();
        out.defaultWriteObject();
    }

    protected TailPatriciaTrieNode newNode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TailPatriciaTrieNode newNode(char firstChar, int tailIndex, TailPatriciaTrieNode source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TailPatriciaTrieNode newNode(char firstChar, int tailIndex, boolean terminated) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TailPatriciaTrieNode[] newNodeArray(TailPatriciaTrieNode... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TailPatriciaTrieNode[] newNodeArray(int size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int size;

    private int nodeSize;

    private TailPatriciaTrieNode root = newNode();

    private TailBuilder tailBuilder;

    private CharSequence tails;

    private static final long serialVersionUID = -2084269385978925271L;
}
