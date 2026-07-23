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

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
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

public class TrieWriter implements Constants {

    public TrieWriter(OutputStream os) {
        dos = new DataOutputStream(os);
    }

    public void flush() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void write(Trie trie) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTailLOUDSTrie(TailLOUDSTrie trie) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBvTree(BvTree bvTree) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLOUDSBvTree(LOUDSBvTree bvTree) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLOUDSPPBvTree(LOUDSPPBvTree bvTree) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTailArray(TailArray tailArray) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDefaultTailArray(DefaultTailArray tailArray) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeTailIndex(TailIndex tailIndex) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeArrayTailIndex(ArrayTailIndex tailIndex) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDenseArrayTailIndex(DenseArrayTailIndex tailIndex) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeSBVTailIndex(SBVTailIndex tailIndex) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBitVector01Divider(BitVector01Divider divider) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeSuccinctBitVector(SuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void writeLongsRank0OnlySuccinctBitVector(LongsRank0OnlySuccinctBitVector sbv) throws IOException {
        sbv.trimToSize();
        writeLongs(sbv.getLongs());
        dos.writeInt(sbv.size());
        dos.writeInt(sbv.getSize0());
        writeInts(sbv.getCountCache0());
    }

    public void writeLongsRank1OnlySuccinctBitVector(LongsRank1OnlySuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeRank0OnlySuccinctBitVector(BytesRank0OnlySuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeRank1OnlySuccinctBitVector(BytesRank1OnlySuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBytesSuccinctBitVector(BytesSuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLongsSuccinctBitVector(LongsSuccinctBitVector sbv) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeBytes(byte[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeChars(char[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeChars(CharSequence data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeInts(int[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeLongs(long[] data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeIntArray(IntArray data) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DataOutputStream dos;
}
