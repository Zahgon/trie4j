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
package org.trie4j.tail;

import java.util.NoSuchElementException;

public class TailCharIterator {

    public TailCharIterator(CharSequence chars, int index) {
        this.chars = chars;
        this.index = index;
        if (this.index != -1) {
            this.next = chars.charAt(index);
        }
    }

    public void setOffset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIndex(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNextIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char current() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CharSequence chars;

    private int index;

    private char current = '\0';

    private char next = '\0';
}
