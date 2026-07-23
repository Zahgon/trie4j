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
import java.util.List;
import org.trie4j.NodeVisitor;
import org.trie4j.tail.TailCharIterator;
import org.trie4j.util.Pair;

public class TailPatriciaTrieNode implements Serializable {

    public TailPatriciaTrieNode(char firstChar, int tailIndex, boolean terminate, TailPatriciaTrieNode[] children) {
        this.firstChar = firstChar;
        this.tailIndex = tailIndex;
        this.terminate = terminate;
        this.children = children;
    }

    public char[] getLetters(CharSequence tails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTerminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTerminate(boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char getFirstLetter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTailIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTailIndex(int tailIndex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailCharIterator getSecondLetters(CharSequence tails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailPatriciaTrieNode getChild(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailPatriciaTrieNode[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildren(TailPatriciaTrieNode[] children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(NodeVisitor visitor, int nest, CharSequence tails) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailPatriciaTrieNode addChild(int index, TailPatriciaTrieNode n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Pair<TailPatriciaTrieNode, Integer> findNode(char firstChar) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TailPatriciaTrieNode findNodeOnly(char firstChar) {
        int end = children.length;
        if (end > 16) {
            int start = 0;
            while (start < end) {
                int i = (start + end) / 2;
                TailPatriciaTrieNode child = children[i];
                int d = firstChar - child.getFirstLetter();
                if (d == 0) {
                    return child;
                } else if (d < 0) {
                    end = i;
                } else if (start == i) {
                    return null;
                } else {
                    start = i;
                }
            }
        } else {
            for (int i = 0; i < end; i++) {
                TailPatriciaTrieNode child = children[i];
                int c = firstChar - child.getFirstLetter();
                if (c < 0) {
                    return null;
                } else if (c == 0) {
                    return child;
                }
            }
        }
        return null;
    }

    private char firstChar;

    private int tailIndex;

    private boolean terminate;

    private TailPatriciaTrieNode[] children;

    private static final long serialVersionUID = -4622654571874519425L;
}
