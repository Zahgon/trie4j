/*
 * Copyright 2014 Takao Nakaguchi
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
package org.trie4j.util;

import java.util.Arrays;

public class CharsCharSequence implements CharSequence {

    public CharsCharSequence(char[] chars) {
        this(chars, 0, chars.length);
    }

    public CharsCharSequence(char[] chars, int start, int end) {
        if (chars.length < end)
            throw new ArrayIndexOutOfBoundsException(end);
        this.chars = chars;
        this.start = start;
        this.end = end;
    }

    @Override
    public int length() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public char charAt(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CharSequence subSequence(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] toCharArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] subChars(int start, int end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char[] chars;

    private int start;

    private int end;
}
