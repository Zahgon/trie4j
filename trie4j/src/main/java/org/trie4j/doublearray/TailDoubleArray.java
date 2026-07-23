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
package org.trie4j.doublearray;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import org.trie4j.AbstractTermIdTrie;
import org.trie4j.Node;
import org.trie4j.TermIdNode;
import org.trie4j.TermIdTrie;
import org.trie4j.Trie;
import org.trie4j.bv.BytesRank1OnlySuccinctBitVector;
import org.trie4j.bv.SuccinctBitVector;
import org.trie4j.tail.SuffixTrieTailArray;
import org.trie4j.tail.TailArray;
import org.trie4j.tail.TailArrayBuilder;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.tail.TailUtil;
import org.trie4j.util.BitSet;
import org.trie4j.util.FastBitSet;
import org.trie4j.util.Pair;

public class TailDoubleArray extends AbstractTermIdTrie implements TermIdTrie, Externalizable {

    public static interface TermNodeListener {

        void listen(Node node, int nodeIndex);
    }

    public TailDoubleArray() {
    }

    public TailDoubleArray(Trie orig) {
        this(orig, new SuffixTrieTailArray());
    }

    public TailDoubleArray(Trie orig, TailArrayBuilder tab) {
        this(orig, tab, new TermNodeListener() {

            @Override
            public void listen(Node node, int nodeIndex) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    @Override
    public int nodeSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailDoubleArray(Trie orig, TailArrayBuilder tab, TermNodeListener listener) {
        size = orig.size();
        nodeSize = orig.nodeSize();
        int as = size;
        if (as <= 1)
            as = 2;
        base = new int[as];
        Arrays.fill(base, BASE_EMPTY);
        check = new int[as];
        Arrays.fill(check, -1);
        Arrays.fill(charToCode, (char) 0);
        FastBitSet bs = new FastBitSet(orig.size() * 2);
        build(orig.getRoot(), 0, tab, bs, listener);
        term = new BytesRank1OnlySuccinctBitVector(bs.getBytes(), bs.size());
        tailArray = tab.build();
        base = Arrays.copyOf(base, last + chars.size());
        check = Arrays.copyOf(check, last + chars.size());
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TermIdNode getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getBase() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getCheck() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitSet getTerm() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailArray getTailArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class TailDoubleArrayNode implements TermIdNode {

        public TailDoubleArrayNode(int nodeId) {
            this.nodeId = nodeId;
        }

        public TailDoubleArrayNode(int nodeId, char firstChar) {
            this.nodeId = nodeId;
            this.firstChar = firstChar;
        }

        @Override
        public boolean isTerminate() {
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
        public TermIdNode[] getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TailDoubleArrayNode getChild(char c) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private char firstChar = 0;

        private int nodeId;
    }

    @Override
    public int getTermId(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> commonPrefixSearchWithTermId(String query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterable<Pair<String, Integer>> predictiveSearchWithTermId(String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void save(OutputStream os) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void load(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void dump(Writer w) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void build(Node node, int nodeIndex, TailArrayBuilder tailArrayBuilder, FastBitSet bs, TermNodeListener listener) {
        // letters
        char[] letters = node.getLetters();
        if (letters.length > 1) {
            tailArrayBuilder.append(nodeIndex, letters, 1, letters.length - 1);
        }
        if (node.isTerminate()) {
            bs.set(nodeIndex);
            listener.listen(node, nodeIndex);
        } else {
            bs.unsetIfLE(nodeIndex);
        }
        // children
        Node[] children = node.getChildren();
        int childrenLen = children.length;
        if (childrenLen == 0)
            return;
        int[] heads = new int[childrenLen];
        int maxHead = 0;
        int minHead = Integer.MAX_VALUE;
        for (int i = 0; i < childrenLen; i++) {
            heads[i] = getCharId(children[i].getLetters()[0]);
            maxHead = Math.max(maxHead, heads[i]);
            minHead = Math.min(minHead, heads[i]);
        }
        int offset = findInsertOffset(heads, minHead, maxHead);
        base[nodeIndex] = offset;
        for (int cid : heads) {
            setCheck(offset + cid, nodeIndex);
        }
        /*
		for(int i = 0; i < children.length; i++){
			build(children[i], offset + heads[i]);
		}
/*/
        // sort children by children's children count.
        Map<Integer, List<Pair<Node, Integer>>> nodes = new TreeMap<Integer, List<Pair<Node, Integer>>>(new Comparator<Integer>() {

            @Override
            public int compare(Integer arg0, Integer arg1) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
        for (int i = 0; i < children.length; i++) {
            Node[] c = children[i].getChildren();
            int n = 0;
            if (c != null) {
                n = c.length;
            }
            List<Pair<Node, Integer>> p = nodes.get(n);
            if (p == null) {
                p = new ArrayList<Pair<Node, Integer>>();
                nodes.put(n, p);
            }
            p.add(Pair.create(children[i], heads[i]));
        }
        for (Map.Entry<Integer, List<Pair<Node, Integer>>> e : nodes.entrySet()) {
            for (Pair<Node, Integer> e2 : e.getValue()) {
                build(e2.getFirst(), e2.getSecond() + offset, tailArrayBuilder, bs, listener);
            }
        }
        //*/
    }

    private int findInsertOffset(int[] heads, int minHead, int maxHead) {
        for (int empty = findFirstEmptyCheck(); ; empty = findNextEmptyCheck(empty)) {
            int offset = empty - minHead;
            if ((offset + maxHead) >= check.length) {
                extend(offset + maxHead);
            }
            // find space
            boolean found = true;
            for (int cid : heads) {
                if (check[offset + cid] >= 0) {
                    found = false;
                    break;
                }
            }
            if (found)
                return offset;
        }
    }

    private int getCharId(char c) {
        char v = charToCode[c];
        if (v != 0)
            return v;
        v = (char) (chars.size() + 1);
        chars.add(c);
        charToCode[c] = v;
        return v;
    }

    private int findCharId(char c) {
        char v = charToCode[c];
        if (v != 0)
            return v;
        return -1;
    }

    private void extend(int i) {
        int sz = base.length;
        int nsz = Math.max(i + 0xFFFF, (int) (sz * 1.5));
        //		System.out.println("extend to " + nsz);
        base = Arrays.copyOf(base, nsz);
        Arrays.fill(base, sz, nsz, BASE_EMPTY);
        check = Arrays.copyOf(check, nsz);
        Arrays.fill(check, sz, nsz, -1);
    }

    private int findFirstEmptyCheck() {
        int i = firstEmptyCheck;
        while (check[i] >= 0 || base[i] != BASE_EMPTY) {
            i++;
        }
        firstEmptyCheck = i;
        return i;
    }

    private int findNextEmptyCheck(int i) {
        /*
		for(i++; i < check.length; i++){
			if(check[i] < 0) return i;
		}
		extend(i);
		return i;
/*/
        int d = check[i] * -1;
        if (d <= 0) {
            throw new RuntimeException();
        }
        int prev = i;
        i += d;
        if (i >= check.length) {
            extend(i);
            return i;
        }
        if (check[i] < 0) {
            return i;
        }
        for (i++; i < check.length; i++) {
            if (check[i] < 0) {
                check[prev] = prev - i;
                return i;
            }
        }
        extend(i);
        check[prev] = prev - i;
        return i;
        //*/
    }

    private void setCheck(int index, int value) {
        if (firstEmptyCheck == index) {
            firstEmptyCheck = findNextEmptyCheck(firstEmptyCheck);
        }
        check[index] = value;
        last = Math.max(last, index);
    }

    private int size;

    private int nodeSize;

    private int[] base;

    private int[] check;

    private int firstEmptyCheck = 1;

    private int last;

    private SuccinctBitVector term;

    private TailArray tailArray;

    private Set<Character> chars = new TreeSet<Character>();

    private char[] charToCode = new char[Character.MAX_VALUE + 1];

    private static final TermIdNode[] emptyNodes = {};

    private static final int BASE_EMPTY = Integer.MAX_VALUE;
}
