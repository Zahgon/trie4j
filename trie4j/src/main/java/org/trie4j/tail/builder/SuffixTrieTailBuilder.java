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
package org.trie4j.tail.builder;

import java.io.Serializable;
import org.trie4j.util.CharsCharSequence;

public class SuffixTrieTailBuilder implements Serializable, TailBuilder {

    public SuffixTrieTailBuilder() {
        tails = new StringBuilder();
    }

    public SuffixTrieTailBuilder(StringBuilder tails) {
        this.tails = tails;
    }

    public Node getRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSequence getTails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(CharSequence letters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(CharSequence letters, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(char[] letters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int insert(char[] letters, int offset, int len) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Node root;

    private StringBuilder tails = new StringBuilder();

    public static class Node implements Serializable {

        public final char[] emptyChars = {};

        public Node(int first, int last) {
            this.first = first;
            this.last = last;
        }

        public Node(int first, int last, Node parent) {
            this.first = first;
            this.last = last;
            this.parent = parent;
        }

        public Node(int first, int last, Node parent, Node[] children) {
            this.first = first;
            this.last = last;
            this.parent = parent;
            this.children = children;
        }

        public Node getParent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setParent(Node parent) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getFirst() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int getLast() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public CharSequence getLetters(CharSequence tails) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setLetters(int first, int last) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Node insertChild(StringBuilder tails, int childIndex, CharSequence letters, int begin, int offset) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Node[] getChildren() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void setChildren(Node[] children) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Node addChild(StringBuilder tails, int index, CharSequence letters, int min, int offset, int matchedCount) {
            int newFirst = tails.length();
            tails.append(letters, min, offset - matchedCount + 1);
            int newLast = tails.length() - 1;
            if (matchedCount == 0) {
                tails.append('\0');
                //*
            } else if (matchedCount < 3) {
                // make the copy of matched characters because those are too short to share.
                tails.append(letters, offset - matchedCount + 1, offset + 1);
                int cont = this.last + 1;
                if (tails.charAt(cont) == '\0') {
                    tails.append('\0');
                } else if (tails.charAt(cont) == '\1') {
                    tails.append('\1').append(tails.charAt(cont + 1)).append(tails.charAt(cont + 2));
                } else {
                    tails.append('\1').append((char) (cont & 0xffff)).append((char) ((cont & 0xffff0000) >> 16));
                }
                //*/
            } else {
                int cont = this.last - matchedCount + 1;
                tails.append('\1').append((char) (cont & 0xffff)).append((char) ((cont & 0xffff0000) >> 16));
            }
            Node child = new Node(newFirst, newLast, this, null);
            if (children != null) {
                Node[] newc = new Node[children.length + 1];
                System.arraycopy(children, 0, newc, 0, index);
                newc[index] = child;
                System.arraycopy(children, index, newc, index + 1, children.length - index);
                children = newc;
            } else {
                children = new Node[] { child };
            }
            return child;
        }

        private int first;

        private int last;

        private Node parent;

        private Node[] children;

        private static final long serialVersionUID = 6049322543029754258L;
    }

    private static final long serialVersionUID = 2700592335145146376L;
}
