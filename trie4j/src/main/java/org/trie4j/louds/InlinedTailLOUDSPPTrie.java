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
import java.util.BitSet;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import org.trie4j.AbstractTrie;
import org.trie4j.Node;
import org.trie4j.Trie;
import org.trie4j.bv.BitVector01Divider;
import org.trie4j.bv.BytesSuccinctBitVector;
import org.trie4j.bv.BytesRank0OnlySuccinctBitVector;
import org.trie4j.tail.ConcatTailArrayBuilder;
import org.trie4j.tail.TailArray;
import org.trie4j.tail.TailArrayBuilder;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.util.Pair;

public class InlinedTailLOUDSPPTrie extends AbstractTrie implements Externalizable, Trie {

    public InlinedTailLOUDSPPTrie() {
        tailArray = newTailArrayBuilder(0).build();
        r0 = new BytesRank0OnlySuccinctBitVector();
        r1 = new BytesSuccinctBitVector();
    }

    public InlinedTailLOUDSPPTrie(Trie orig) {
        this(orig, new BytesRank0OnlySuccinctBitVector(orig.size() + 1), new BytesSuccinctBitVector(orig.size() + 1));
    }

    public InlinedTailLOUDSPPTrie(Trie orig, BytesRank0OnlySuccinctBitVector r0, BytesSuccinctBitVector r1) {
        this.r0 = r0;
        this.r1 = r1;
        size = orig.size();
        TailArrayBuilder tailArrayBuilder = newTailArrayBuilder(size);
        labels = new char[size];
        term = new BitSet(size);
        LinkedList<Node> queue = new LinkedList<Node>();
        int count = 0;
        BitVector01Divider d = new BitVector01Divider(r0, r1);
        if (orig.getRoot() != null)
            queue.add(orig.getRoot());
        while (!queue.isEmpty()) {
            Node node = queue.pollFirst();
            int index = count++;
            if (index >= labels.length) {
                extend();
            }
            if (node.isTerminate())
                term.set(index);
            for (Node c : node.getChildren()) {
                d.append1();
                queue.offerLast(c);
            }
            d.append0();
            char[] letters = node.getLetters();
            if (letters.length == 0) {
                labels[index] = 0xffff;
                tailArrayBuilder.appendEmpty(index);
            } else {
                labels[index] = letters[0];
                if (letters.length >= 2) {
                    tailArrayBuilder.append(index, letters, 1, letters.length - 1);
                } else {
                    tailArrayBuilder.appendEmpty(index);
                }
            }
        }
        nodeSize = count;
        this.tailArray = tailArrayBuilder.build();
    }

    public BytesRank0OnlySuccinctBitVector getR0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesSuccinctBitVector getR1() {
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
    public void dump(Writer writer) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean contains(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> commonPrefixSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<String> predictiveSearch(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void insert(String word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class LOUDSNode implements Node {

        public LOUDSNode(int nodeId) {
            this.nodeId = nodeId;
        }

        public int getId() {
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
        public Node getChild(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Node[] getChildren() {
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
        if (!r0.isZero(nodeId))
            return -1;
        int start = r1.select0(r0.rank0(nodeId)) + 1;
        int end = r1.next0(start) + 1;
        if (end == -1)
            return -1;
        if ((end - start) <= 16) {
            for (int i = start; i < end; i++) {
                int d = c - labels[i];
                if (d == 0) {
                    return i;
                }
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
    }

    protected TailArrayBuilder newTailArrayBuilder(int initialCapacity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private BytesRank0OnlySuccinctBitVector r0;

    private BytesSuccinctBitVector r1;

    private int size;

    private char[] labels;

    private TailArray tailArray;

    private BitSet term;

    private int nodeSize;
}
