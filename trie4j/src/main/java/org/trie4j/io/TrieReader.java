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
package org.trie4j.io;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import org.trie4j.Trie;
import org.trie4j.bv.*;
import org.trie4j.louds.TailLOUDSTrie;
import org.trie4j.louds.bvtree.BvTree;
import org.trie4j.louds.bvtree.LOUDSBvTree;
import org.trie4j.louds.bvtree.LOUDSPPBvTree;
import org.trie4j.tail.DefaultTailArray;
import org.trie4j.tail.TailArray;
import org.trie4j.tail.index.ArrayTailIndex;
import org.trie4j.tail.index.DenseArrayTailIndex;
import org.trie4j.tail.index.SBVTailIndex;
import org.trie4j.tail.index.TailIndex;
import org.trie4j.util.IntArray;

public class TrieReader implements Constants {

    public TrieReader(InputStream is) {
        dis = new DataInputStream(is);
    }

    public Trie read() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailLOUDSTrie readTailLOUDSTrie() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BvTree readBvTree() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LOUDSBvTree readLOUDSBvTree() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LOUDSPPBvTree readLOUDSPPBvTree() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailArray readTailArray() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DefaultTailArray readDefaultTailArray() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailIndex readTailIndex() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ArrayTailIndex readArrayTailIndex() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public DenseArrayTailIndex readDenseArrayTailIndex() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SBVTailIndex readSBVTailIndex() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BitVector01Divider readBitVector01Divider() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuccinctBitVector readSuccinctBitVector() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SuccinctBitVector readLongsRank0SuccinctBitVector() throws IOException {
        return new LongsRank0OnlySuccinctBitVector(readLongs(), dis.readInt(), dis.readInt(), readInts());
    }

    private SuccinctBitVector readLongsRank1SuccinctBitVector() throws IOException {
        return new LongsRank1OnlySuccinctBitVector(readLongs(), dis.readInt(), dis.readInt(), readInts());
    }

    public BytesSuccinctBitVector readBytesSuccinctBitVector() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LongsSuccinctBitVector readLongsSuccinctBitVector() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesRank0OnlySuccinctBitVector readRank0OnlySuccinctBitVector() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesRank1OnlySuccinctBitVector readRank1OnlySuccinctBitVector() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] readBytes() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public char[] readChars() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] readInts() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] readLongs() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntArray readIntArray() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DataInputStream dis;
}
