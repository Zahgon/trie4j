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
import org.trie4j.AbstractTermIdTrie;
import org.trie4j.Node;
import org.trie4j.TermIdNode;
import org.trie4j.TermIdTrie;
import org.trie4j.Trie;
import org.trie4j.bv.BytesRank1OnlySuccinctBitVector;
import org.trie4j.bv.SuccinctBitVector;
import org.trie4j.louds.bvtree.BvTree;
import org.trie4j.louds.bvtree.LOUDSBvTree;
import org.trie4j.patricia.PatriciaTrie;
import org.trie4j.tail.ConcatTailArrayBuilder;
import org.trie4j.tail.TailArray;
import org.trie4j.tail.TailArrayBuilder;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.util.FastBitSet;
import org.trie4j.util.Pair;
import org.trie4j.util.Range;

public class TailLOUDSTrie extends AbstractTermIdTrie implements Externalizable, TermIdTrie {

    protected static interface NodeListener {

        void listen(Node node, int id);
    }

    public TailLOUDSTrie() {
        this(new PatriciaTrie());
    }

    public TailLOUDSTrie(Trie orig) {
        this(orig, new LOUDSBvTree(orig.nodeSize()));
    }

    public TailLOUDSTrie(Trie orig, BvTree bvTree) {
        this(orig, bvTree, new ConcatTailArrayBuilder(orig.size() * 4), new NodeListener() {

            @Override
            public void listen(Node node, int id) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    public TailLOUDSTrie(Trie orig, BvTree bvTree, TailArrayBuilder tailArrayBuilder) {
        this(orig, bvTree, tailArrayBuilder, new NodeListener() {

            @Override
            public void listen(Node node, int id) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    public TailLOUDSTrie(Trie orig, TailArrayBuilder tailArrayBuilder) {
        this(orig, tailArrayBuilder, new NodeListener() {

            @Override
            public void listen(Node node, int id) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    public TailLOUDSTrie(Trie orig, TailArrayBuilder tailArrayBuilder, NodeListener listener) {
        this(orig, new LOUDSBvTree(orig.size()), tailArrayBuilder, listener);
    }

    public TailLOUDSTrie(Trie orig, BvTree bvTree, TailArrayBuilder tailArrayBuilder, NodeListener listener) {
        FastBitSet bs = new FastBitSet(orig.size());
        build(orig, bvTree, tailArrayBuilder, bs, listener);
        this.term = new BytesRank1OnlySuccinctBitVector(bs.getBytes(), bs.size());
        this.tailArray = tailArrayBuilder.build();
        this.bvtree.trimToSize();
    }

    public TailLOUDSTrie(int size, int nodeSize, BvTree bvTree, char[] labels, TailArray tailArray, SuccinctBitVector term) {
        this.size = size;
        this.nodeSize = nodeSize;
        this.bvtree = bvTree;
        this.labels = labels;
        this.tailArray = tailArray;
        this.term = term;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNodeSize(int nodeSize) {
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

    private void build(Trie orig, BvTree bvtree, TailArrayBuilder tailArrayBuilder, FastBitSet termBs, NodeListener listener) {
        this.bvtree = bvtree;
        this.size = orig.size();
        this.labels = new char[size];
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
            listener.listen(node, index);
            if (node.isTerminate()) {
                termBs.set(index);
            } else if (termBs.size() <= index) {
                termBs.ensureCapacity(index);
            }
            for (Node c : node.getChildren()) {
                bvtree.appendChild();
                queue.offerLast(c);
            }
            bvtree.appendSelf();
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
        this.nodeSize = count;
    }

    public BvTree getBvTree() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBvtree(BvTree bvtree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] getLabels() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailArray getTailArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuccinctBitVector getTerm() {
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
    public int findShortestWord(CharSequence chars, int start, int end, StringBuilder word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int findLongestWord(CharSequence chars, int start, int end, StringBuilder word) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> commonPrefixSearchWithTermId(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> predictiveSearchWithTermId(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class LOUDSNode implements TermIdNode {

        public LOUDSNode(int nodeId) {
            this.nodeId = nodeId;
        }

        public int getNodeId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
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
        public LOUDSNode getChild(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public LOUDSNode[] getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private int nodeId;
    }

    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int getChildNode(int nodeId, char c, Range r) {
        bvtree.getChildNodeIds(nodeId, r);
        int start = r.getStart();
        int end = r.getEnd();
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
    }

    private BvTree bvtree;

    private int size;

    private char[] labels;

    private TailArray tailArray;

    private SuccinctBitVector term;

    private int nodeSize;
}
