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
package org.trie4j.louds;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import org.trie4j.AbstractTrie;
import org.trie4j.Node;
import org.trie4j.TermIdNode;
import org.trie4j.TermIdTrie;
import org.trie4j.Trie;
import org.trie4j.bv.BytesRank1OnlySuccinctBitVector;
import org.trie4j.bv.BytesSuccinctBitVector;
import org.trie4j.bv.SuccinctBitVector;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.tail.TailUtil;
import org.trie4j.tail.builder.SuffixTrieTailBuilder;
import org.trie4j.tail.builder.TailBuilder;
import org.trie4j.util.FastBitSet;
import org.trie4j.util.Pair;
import org.trie4j.util.Range;

public class InlinedTailLOUDSTrie extends AbstractTrie implements Externalizable, TermIdTrie {

    public InlinedTailLOUDSTrie() {
        bv = new BytesSuccinctBitVector(0);
    }

    public InlinedTailLOUDSTrie(Trie orig) {
        this(orig, new SuffixTrieTailBuilder());
    }

    public InlinedTailLOUDSTrie(Trie orig, TailBuilder tb) {
        this(orig, tb, new BytesSuccinctBitVector(orig.size() * 2));
    }

    public InlinedTailLOUDSTrie(Trie orig, TailBuilder tb, BytesSuccinctBitVector bv) {
        this.bv = bv;
        size = orig.size();
        labels = new char[size];
        tail = new int[size];
        FastBitSet termBs = new FastBitSet(size);
        LinkedList<Node> queue = new LinkedList<Node>();
        int count = 0;
        if (orig.getRoot() != null)
            queue.add(orig.getRoot());
        while (!queue.isEmpty()) {
            Node node = queue.pollFirst();
            int index = count++;
            if (index >= labels.length) {
                extend();
            }
            if (node.isTerminate()) {
                termBs.set(index);
            } else if (termBs.size() <= index) {
                termBs.ensureCapacity(index);
            }
            for (Node c : node.getChildren()) {
                bv.append1();
                queue.offerLast(c);
            }
            bv.append0();
            char[] letters = node.getLetters();
            if (letters.length == 0) {
                labels[index] = 0xffff;
                tail[index] = -1;
            } else {
                labels[index] = letters[0];
                if (letters.length >= 2) {
                    tail[index] = tb.insert(letters, 1, letters.length - 1);
                } else {
                    tail[index] = -1;
                }
            }
        }
        nodeSize = count;
        tails = tb.getTails();
        this.term = new BytesRank1OnlySuccinctBitVector(termBs.getBytes(), termBs.size());
    }

    public BytesSuccinctBitVector getBv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TermIdNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dump(Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNodeId(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getTermId(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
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
    public Iterable<String> commonPrefixSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> commonPrefixSearchWithTermId(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> predictiveSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> predictiveSearchWithTermId(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class LOUDSNode implements TermIdNode {

        public LOUDSNode(int nodeId) {
            this.nodeId = nodeId;
        }

        public int getTermId() {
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
        public TermIdNode getChild(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TermIdNode[] getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int nodeId;
    }

    public void trimToSize() {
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

    private int getChildNode(int nodeId, char c) {
        int start = bv.select0(nodeId) + 1;
        int end = bv.next0(start);
        if (end == -1)
            return -1;
        int pos2Id = bv.rank1(start) - start;
        if ((end - start) <= 16) {
            for (int i = start; i < end; i++) {
                int index = i + pos2Id;
                int d = c - labels[index];
                if (d == 0) {
                    return index;
                }
            }
            return -1;
        } else {
            do {
                int i = (start + end) / 2;
                int index = i + pos2Id;
                int d = c - labels[index];
                if (d < 0) {
                    end = i;
                } else if (d > 0) {
                    if (start == i)
                        return -1;
                    else
                        start = i;
                } else {
                    return index;
                }
            } while (start != end);
            return -1;
        }
    }

    private int getChildNode(int nodeId, char c, Range r) {
        int start = bv.select0(nodeId) + 1;
        int end = bv.next0(start);
        if (end == -1)
            return -1;
        if ((end - start) <= 16) {
            for (int i = start; i < end; i++) {
                if (c == labels[i])
                    return i;
            }
            return -1;
        } else {
            do {
                int i = (start + end) / 2;
                int d = c - labels[i];
                if (d < 0) {
                    end = i;
                } else if (d > 0) {
                    if (start == i)
                        return -1;
                    else
                        start = i;
                } else {
                    return i;
                }
            } while (start != end);
            return -1;
        }
    }

    private void extend() {
        int nsz = (int) (labels.length * 1.2);
        if (nsz <= labels.length)
            nsz = labels.length * 2 + 1;
        labels = Arrays.copyOf(labels, nsz);
        tail = Arrays.copyOf(tail, nsz);
    }

    private BytesSuccinctBitVector bv;

    private int size;

    private char[] labels;

    private int[] tail;

    private CharSequence tails;

    private SuccinctBitVector term;

    private int nodeSize;
}
