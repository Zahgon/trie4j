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
package org.trie4j.util;

import java.io.Serializable;
import java.util.Arrays;

public class FastBitSet implements Serializable, BitSet {

    public FastBitSet() {
    }

    public FastBitSet(int bitSize) {
        bytes = new byte[bitSize / 8 + 1];
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean get(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void set(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unset(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unsetIfLE(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void ensureCapacity(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void extend(int index) {
        bytes = Arrays.copyOf(bytes, Math.max(index / 8 + 1, (int) (bytes.length * 1.5)));
    }

    private int size;

    private byte[] bytes = {};

    private static final long serialVersionUID = -3346250300546707823L;
}
