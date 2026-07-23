/*
 * Copyright (C) 2012 Takao Nakaguchi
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
import org.trie4j.NodeVisitor;

public class PatriciaTrieNode implements Serializable, org.trie4j.Node {

    public PatriciaTrieNode() {
        this(new char[] {}, false);
    }

    public PatriciaTrieNode(char[] letters, boolean terminated) {
        this(letters, terminated, emptyChildren);
    }

    public PatriciaTrieNode(char[] letters, boolean terminated, PatriciaTrieNode[] children) {
        this.letters = letters;
        this.terminate = terminated;
        this.children = children;
    }

    public PatriciaTrieNode[] getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildren(PatriciaTrieNode[] children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] getLetters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLetters(char[] letters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTerminate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTerminate(boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PatriciaTrieNode getChild(char c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void visit(NodeVisitor visitor, int nest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PatriciaTrieNode addChild(int index, PatriciaTrieNode n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char[] letters;

    private boolean terminate;

    private PatriciaTrieNode[] children;

    private static PatriciaTrieNode[] emptyChildren = {};

    private static final long serialVersionUID = -1625115329685564809L;
}
