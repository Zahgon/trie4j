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
package org.trie4j.bv;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Arrays;

public class BytesConstantTimeSelect0SuccinctBitVector implements Externalizable, SuccinctBitVector {

    public BytesConstantTimeSelect0SuccinctBitVector() {
        this(16);
    }

    public BytesConstantTimeSelect0SuccinctBitVector(int initialCapacity) {
        this.bytes = new byte[bytesSize(initialCapacity)];
        this.countCache0 = new int[countCache0Size(initialCapacity)];
        this.bvD = new BytesRank1OnlySuccinctBitVector();
        this.bvR = new BytesRank1OnlySuccinctBitVector();
        this.arS = new int[] { 0 };
        this.arSSize = 1;
    }

    public BytesConstantTimeSelect0SuccinctBitVector(byte[] bytes, int bitsSize) {
        this.size = bitsSize;
        this.bytes = Arrays.copyOf(bytes, bytesSize(bitsSize));
        this.countCache0 = new int[countCache0Size(bitsSize)];
        this.bvD = new BytesRank1OnlySuccinctBitVector();
        this.bvR = new BytesRank1OnlySuccinctBitVector();
        this.arS = new int[] { 0 };
        this.arSSize = 1;
        // cache, indexCache(0のCACHE_WIDTH個毎に位置を記憶), node1/2/3pos(0)
        int n = bytes.length;
        for (int i = 0; i < n; i++) {
            // 8bit毎に処理を行う
            int b = bytes[i] & 0xff;
            byte[] zeroPosInB = BITPOS0[b];
            int rest = bitsSize - i * 8;
            if (rest < 8) {
                // 残りより後の0の位置は扱わない
                int nz = zeroPosInB.length;
                for (int j = 0; j < nz; j++) {
                    if (zeroPosInB[j] >= rest) {
                        zeroPosInB = Arrays.copyOf(zeroPosInB, j);
                        break;
                    }
                }
            }
            int zeroCount = zeroPosInB.length;
            if (size0 < 3 && zeroCount > 0) {
                if (size0 == 0) {
                    node1pos = zeroPosInB[0] + 8 * i;
                    if (zeroPosInB.length > 1)
                        node2pos = zeroPosInB[1] + 8 * i;
                    if (zeroPosInB.length > 2)
                        node3pos = zeroPosInB[2] + 8 * i;
                } else if (size0 == 1) {
                    node2pos = zeroPosInB[0] + 8 * i;
                    if (zeroPosInB.length > 1)
                        node3pos = zeroPosInB[1] + 8 * i;
                } else {
                    node3pos = zeroPosInB[0] + 8 * i;
                }
            }
            // D, C, Rを構築
            // Dはbytesの0bitに対応。8bitブロック内で最初に現れるものに1、それ以外は0。
            // Cはbytesの8bitブロックに対応。0を含むものに1、含まないものに0。
            // RはCの1bitに対応。最初に現れるものに1、続いて現れるものに0。0は無視。
            prevBsC = currentBsC;
            if (zeroPosInB.length > 0) {
                bvD.append1();
                for (int j = 1; j < zeroPosInB.length; j++) bvD.append0();
                currentBsC = true;
                if (prevBsC) {
                    bvR.append0();
                } else {
                    bvR.append1();
                    addArS();
                }
            } else {
                currentBsC = false;
                arS[arSSize - 1]++;
            }
            size0 += zeroCount;
            if ((i + 1) % (CACHE_WIDTH / 8) == 0) {
                countCache0[i / (CACHE_WIDTH / 8)] = size0;
            }
            if (rest < 8)
                break;
        }
        countCache0[(size - 1) / CACHE_WIDTH] = size0;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public byte[] getBytes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getCountCache0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean get(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isZero(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOne(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSize0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BytesConstantTimeSelect0SuccinctBitVector(byte[] bytes, int size, int size0, int node1pos, int node2pos, int node3pos, int[] countCache0, SuccinctBitVector bvD, SuccinctBitVector bvR, boolean first0bitInBlock, boolean prevBsC, boolean currentBsC, int[] arS, int arSSize) {
        this.bytes = bytes;
        this.size = size;
        this.size0 = size0;
        this.node1pos = node1pos;
        this.node2pos = node2pos;
        this.node3pos = node3pos;
        this.countCache0 = countCache0;
        this.bvD = bvD;
        this.bvR = bvR;
        this.first0bitInBlock = first0bitInBlock;
        this.prevBsC = prevBsC;
        this.currentBsC = currentBsC;
        this.arS = arS;
        this.arSSize = arSSize;
    }

    public int getNode1pos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNode2pos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNode3pos() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuccinctBitVector getBvD() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SuccinctBitVector getBvR() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getArS() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getArSSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append(boolean bit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rank1(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rank0(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rank(int pos, boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select0(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int select1(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int select(int count, boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int next0(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void extend() {
        int vectorSize = (int) (bytes.length * 1.2) + 1;
        bytes = Arrays.copyOf(bytes, vectorSize);
        int blockSize = CACHE_WIDTH / 8;
        int size = vectorSize / blockSize + (((vectorSize % blockSize) != 0) ? 1 : 0);
        countCache0 = Arrays.copyOf(countCache0, size);
    }

    private void addArS() {
        if (arSSize == arS.length) {
            arS = Arrays.copyOf(arS, (int) (arSSize * 1.2) + 1);
        }
        if (arSSize > 0) {
            arS[arSSize] = arS[arSSize - 1];
        }
        arSSize++;
    }

    private static int bytesSize(int bitSize) {
        return (bitSize - 1) / BITS_IN_BYTE + 1;
    }

    private static int countCache0Size(int bitSize) {
        return (bitSize - 1) / CACHE_WIDTH + 1;
    }

    private static final int BITS_IN_BYTE = 8;

    private static final int CACHE_WIDTH = 64;

    private byte[] bytes;

    private int size;

    private int size0;

    private int node1pos = -1;

    private int node2pos = -1;

    private int node3pos = -1;

    private int[] countCache0;

    private SuccinctBitVector bvD;

    private boolean first0bitInBlock = true;

    private boolean prevBsC;

    private boolean currentBsC;

    private SuccinctBitVector bvR;

    private int[] arS;

    private int arSSize;

    private static final int[] MASKS = { 0x80, 0xc0, 0xe0, 0xf0, 0xf8, 0xfc, 0xfe, 0xff };

    private static final byte[] BITS = { (byte) 0x80, (byte) 0x40, (byte) 0x20, (byte) 0x10, (byte) 0x08, (byte) 0x04, (byte) 0x02, (byte) 0x01 };

    private static final byte[] BITCOUNTS1 = { 0, 1, 1, 2, 1, 2, 2, 3, 1, 2, 2, 3, 2, 3, 3, 4, 1, 2, 2, 3, 2, 3, 3, 4, 2, 3, 3, 4, 3, 4, 4, 5, 1, 2, 2, 3, 2, 3, 3, 4, 2, 3, 3, 4, 3, 4, 4, 5, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 1, 2, 2, 3, 2, 3, 3, 4, 2, 3, 3, 4, 3, 4, 4, 5, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 3, 4, 4, 5, 4, 5, 5, 6, 4, 5, 5, 6, 5, 6, 6, 7, 1, 2, 2, 3, 2, 3, 3, 4, 2, 3, 3, 4, 3, 4, 4, 5, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 3, 4, 4, 5, 4, 5, 5, 6, 4, 5, 5, 6, 5, 6, 6, 7, 2, 3, 3, 4, 3, 4, 4, 5, 3, 4, 4, 5, 4, 5, 5, 6, 3, 4, 4, 5, 4, 5, 5, 6, 4, 5, 5, 6, 5, 6, 6, 7, 3, 4, 4, 5, 4, 5, 5, 6, 4, 5, 5, 6, 5, 6, 6, 7, 4, 5, 5, 6, 5, 6, 6, 7, 5, 6, 6, 7, 6, 7, 7, 8 };

    private static final byte[] BITCOUNTS0 = { 8, 7, 7, 6, 7, 6, 6, 5, 7, 6, 6, 5, 6, 5, 5, 4, 7, 6, 6, 5, 6, 5, 5, 4, 6, 5, 5, 4, 5, 4, 4, 3, 7, 6, 6, 5, 6, 5, 5, 4, 6, 5, 5, 4, 5, 4, 4, 3, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 7, 6, 6, 5, 6, 5, 5, 4, 6, 5, 5, 4, 5, 4, 4, 3, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 5, 4, 4, 3, 4, 3, 3, 2, 4, 3, 3, 2, 3, 2, 2, 1, 7, 6, 6, 5, 6, 5, 5, 4, 6, 5, 5, 4, 5, 4, 4, 3, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 5, 4, 4, 3, 4, 3, 3, 2, 4, 3, 3, 2, 3, 2, 2, 1, 6, 5, 5, 4, 5, 4, 4, 3, 5, 4, 4, 3, 4, 3, 3, 2, 5, 4, 4, 3, 4, 3, 3, 2, 4, 3, 3, 2, 3, 2, 2, 1, 5, 4, 4, 3, 4, 3, 3, 2, 4, 3, 3, 2, 3, 2, 2, 1, 4, 3, 3, 2, 3, 2, 2, 1, 3, 2, 2, 1, 2, 1, 1, 0 };

    private static final byte[][] BITPOS0 = { // 0(0)
    { 0, 1, 2, 3, 4, 5, 6, 7 }, // 1(1)
    { 0, 1, 2, 3, 4, 5, 6 }, // 2(2)
    { 0, 1, 2, 3, 4, 5, 7 }, // 3(3)
    { 0, 1, 2, 3, 4, 5 }, // 4(4)
    { 0, 1, 2, 3, 4, 6, 7 }, // 5(5)
    { 0, 1, 2, 3, 4, 6 }, // 6(6)
    { 0, 1, 2, 3, 4, 7 }, // 7(7)
    { 0, 1, 2, 3, 4 }, // 8(8)
    { 0, 1, 2, 3, 5, 6, 7 }, // 9(9)
    { 0, 1, 2, 3, 5, 6 }, // 10(a)
    { 0, 1, 2, 3, 5, 7 }, // 11(b)
    { 0, 1, 2, 3, 5 }, // 12(c)
    { 0, 1, 2, 3, 6, 7 }, // 13(d)
    { 0, 1, 2, 3, 6 }, // 14(e)
    { 0, 1, 2, 3, 7 }, // 15(f)
    { 0, 1, 2, 3 }, // 16(10)
    { 0, 1, 2, 4, 5, 6, 7 }, // 17(11)
    { 0, 1, 2, 4, 5, 6 }, // 18(12)
    { 0, 1, 2, 4, 5, 7 }, // 19(13)
    { 0, 1, 2, 4, 5 }, // 20(14)
    { 0, 1, 2, 4, 6, 7 }, // 21(15)
    { 0, 1, 2, 4, 6 }, // 22(16)
    { 0, 1, 2, 4, 7 }, // 23(17)
    { 0, 1, 2, 4 }, // 24(18)
    { 0, 1, 2, 5, 6, 7 }, // 25(19)
    { 0, 1, 2, 5, 6 }, // 26(1a)
    { 0, 1, 2, 5, 7 }, // 27(1b)
    { 0, 1, 2, 5 }, // 28(1c)
    { 0, 1, 2, 6, 7 }, // 29(1d)
    { 0, 1, 2, 6 }, // 30(1e)
    { 0, 1, 2, 7 }, // 31(1f)
    { 0, 1, 2 }, // 32(20)
    { 0, 1, 3, 4, 5, 6, 7 }, // 33(21)
    { 0, 1, 3, 4, 5, 6 }, // 34(22)
    { 0, 1, 3, 4, 5, 7 }, // 35(23)
    { 0, 1, 3, 4, 5 }, // 36(24)
    { 0, 1, 3, 4, 6, 7 }, // 37(25)
    { 0, 1, 3, 4, 6 }, // 38(26)
    { 0, 1, 3, 4, 7 }, // 39(27)
    { 0, 1, 3, 4 }, // 40(28)
    { 0, 1, 3, 5, 6, 7 }, // 41(29)
    { 0, 1, 3, 5, 6 }, // 42(2a)
    { 0, 1, 3, 5, 7 }, // 43(2b)
    { 0, 1, 3, 5 }, // 44(2c)
    { 0, 1, 3, 6, 7 }, // 45(2d)
    { 0, 1, 3, 6 }, // 46(2e)
    { 0, 1, 3, 7 }, // 47(2f)
    { 0, 1, 3 }, // 48(30)
    { 0, 1, 4, 5, 6, 7 }, // 49(31)
    { 0, 1, 4, 5, 6 }, // 50(32)
    { 0, 1, 4, 5, 7 }, // 51(33)
    { 0, 1, 4, 5 }, // 52(34)
    { 0, 1, 4, 6, 7 }, // 53(35)
    { 0, 1, 4, 6 }, // 54(36)
    { 0, 1, 4, 7 }, // 55(37)
    { 0, 1, 4 }, // 56(38)
    { 0, 1, 5, 6, 7 }, // 57(39)
    { 0, 1, 5, 6 }, // 58(3a)
    { 0, 1, 5, 7 }, // 59(3b)
    { 0, 1, 5 }, // 60(3c)
    { 0, 1, 6, 7 }, // 61(3d)
    { 0, 1, 6 }, // 62(3e)
    { 0, 1, 7 }, // 63(3f)
    { 0, 1 }, // 64(40)
    { 0, 2, 3, 4, 5, 6, 7 }, // 65(41)
    { 0, 2, 3, 4, 5, 6 }, // 66(42)
    { 0, 2, 3, 4, 5, 7 }, // 67(43)
    { 0, 2, 3, 4, 5 }, // 68(44)
    { 0, 2, 3, 4, 6, 7 }, // 69(45)
    { 0, 2, 3, 4, 6 }, // 70(46)
    { 0, 2, 3, 4, 7 }, // 71(47)
    { 0, 2, 3, 4 }, // 72(48)
    { 0, 2, 3, 5, 6, 7 }, // 73(49)
    { 0, 2, 3, 5, 6 }, // 74(4a)
    { 0, 2, 3, 5, 7 }, // 75(4b)
    { 0, 2, 3, 5 }, // 76(4c)
    { 0, 2, 3, 6, 7 }, // 77(4d)
    { 0, 2, 3, 6 }, // 78(4e)
    { 0, 2, 3, 7 }, // 79(4f)
    { 0, 2, 3 }, // 80(50)
    { 0, 2, 4, 5, 6, 7 }, // 81(51)
    { 0, 2, 4, 5, 6 }, // 82(52)
    { 0, 2, 4, 5, 7 }, // 83(53)
    { 0, 2, 4, 5 }, // 84(54)
    { 0, 2, 4, 6, 7 }, // 85(55)
    { 0, 2, 4, 6 }, // 86(56)
    { 0, 2, 4, 7 }, // 87(57)
    { 0, 2, 4 }, // 88(58)
    { 0, 2, 5, 6, 7 }, // 89(59)
    { 0, 2, 5, 6 }, // 90(5a)
    { 0, 2, 5, 7 }, // 91(5b)
    { 0, 2, 5 }, // 92(5c)
    { 0, 2, 6, 7 }, // 93(5d)
    { 0, 2, 6 }, // 94(5e)
    { 0, 2, 7 }, // 95(5f)
    { 0, 2 }, // 96(60)
    { 0, 3, 4, 5, 6, 7 }, // 97(61)
    { 0, 3, 4, 5, 6 }, // 98(62)
    { 0, 3, 4, 5, 7 }, // 99(63)
    { 0, 3, 4, 5 }, // 100(64)
    { 0, 3, 4, 6, 7 }, // 101(65)
    { 0, 3, 4, 6 }, // 102(66)
    { 0, 3, 4, 7 }, // 103(67)
    { 0, 3, 4 }, // 104(68)
    { 0, 3, 5, 6, 7 }, // 105(69)
    { 0, 3, 5, 6 }, // 106(6a)
    { 0, 3, 5, 7 }, // 107(6b)
    { 0, 3, 5 }, // 108(6c)
    { 0, 3, 6, 7 }, // 109(6d)
    { 0, 3, 6 }, // 110(6e)
    { 0, 3, 7 }, // 111(6f)
    { 0, 3 }, // 112(70)
    { 0, 4, 5, 6, 7 }, // 113(71)
    { 0, 4, 5, 6 }, // 114(72)
    { 0, 4, 5, 7 }, // 115(73)
    { 0, 4, 5 }, // 116(74)
    { 0, 4, 6, 7 }, // 117(75)
    { 0, 4, 6 }, // 118(76)
    { 0, 4, 7 }, // 119(77)
    { 0, 4 }, // 120(78)
    { 0, 5, 6, 7 }, // 121(79)
    { 0, 5, 6 }, // 122(7a)
    { 0, 5, 7 }, // 123(7b)
    { 0, 5 }, // 124(7c)
    { 0, 6, 7 }, // 125(7d)
    { 0, 6 }, // 126(7e)
    { 0, 7 }, // 127(7f)
    { 0 }, // 128(80)
    { 1, 2, 3, 4, 5, 6, 7 }, // 129(81)
    { 1, 2, 3, 4, 5, 6 }, // 130(82)
    { 1, 2, 3, 4, 5, 7 }, // 131(83)
    { 1, 2, 3, 4, 5 }, // 132(84)
    { 1, 2, 3, 4, 6, 7 }, // 133(85)
    { 1, 2, 3, 4, 6 }, // 134(86)
    { 1, 2, 3, 4, 7 }, // 135(87)
    { 1, 2, 3, 4 }, // 136(88)
    { 1, 2, 3, 5, 6, 7 }, // 137(89)
    { 1, 2, 3, 5, 6 }, // 138(8a)
    { 1, 2, 3, 5, 7 }, // 139(8b)
    { 1, 2, 3, 5 }, // 140(8c)
    { 1, 2, 3, 6, 7 }, // 141(8d)
    { 1, 2, 3, 6 }, // 142(8e)
    { 1, 2, 3, 7 }, // 143(8f)
    { 1, 2, 3 }, // 144(90)
    { 1, 2, 4, 5, 6, 7 }, // 145(91)
    { 1, 2, 4, 5, 6 }, // 146(92)
    { 1, 2, 4, 5, 7 }, // 147(93)
    { 1, 2, 4, 5 }, // 148(94)
    { 1, 2, 4, 6, 7 }, // 149(95)
    { 1, 2, 4, 6 }, // 150(96)
    { 1, 2, 4, 7 }, // 151(97)
    { 1, 2, 4 }, // 152(98)
    { 1, 2, 5, 6, 7 }, // 153(99)
    { 1, 2, 5, 6 }, // 154(9a)
    { 1, 2, 5, 7 }, // 155(9b)
    { 1, 2, 5 }, // 156(9c)
    { 1, 2, 6, 7 }, // 157(9d)
    { 1, 2, 6 }, // 158(9e)
    { 1, 2, 7 }, // 159(9f)
    { 1, 2 }, // 160(a0)
    { 1, 3, 4, 5, 6, 7 }, // 161(a1)
    { 1, 3, 4, 5, 6 }, // 162(a2)
    { 1, 3, 4, 5, 7 }, // 163(a3)
    { 1, 3, 4, 5 }, // 164(a4)
    { 1, 3, 4, 6, 7 }, // 165(a5)
    { 1, 3, 4, 6 }, // 166(a6)
    { 1, 3, 4, 7 }, // 167(a7)
    { 1, 3, 4 }, // 168(a8)
    { 1, 3, 5, 6, 7 }, // 169(a9)
    { 1, 3, 5, 6 }, // 170(aa)
    { 1, 3, 5, 7 }, // 171(ab)
    { 1, 3, 5 }, // 172(ac)
    { 1, 3, 6, 7 }, // 173(ad)
    { 1, 3, 6 }, // 174(ae)
    { 1, 3, 7 }, // 175(af)
    { 1, 3 }, // 176(b0)
    { 1, 4, 5, 6, 7 }, // 177(b1)
    { 1, 4, 5, 6 }, // 178(b2)
    { 1, 4, 5, 7 }, // 179(b3)
    { 1, 4, 5 }, // 180(b4)
    { 1, 4, 6, 7 }, // 181(b5)
    { 1, 4, 6 }, // 182(b6)
    { 1, 4, 7 }, // 183(b7)
    { 1, 4 }, // 184(b8)
    { 1, 5, 6, 7 }, // 185(b9)
    { 1, 5, 6 }, // 186(ba)
    { 1, 5, 7 }, // 187(bb)
    { 1, 5 }, // 188(bc)
    { 1, 6, 7 }, // 189(bd)
    { 1, 6 }, // 190(be)
    { 1, 7 }, // 191(bf)
    { 1 }, // 192(c0)
    { 2, 3, 4, 5, 6, 7 }, // 193(c1)
    { 2, 3, 4, 5, 6 }, // 194(c2)
    { 2, 3, 4, 5, 7 }, // 195(c3)
    { 2, 3, 4, 5 }, // 196(c4)
    { 2, 3, 4, 6, 7 }, // 197(c5)
    { 2, 3, 4, 6 }, // 198(c6)
    { 2, 3, 4, 7 }, // 199(c7)
    { 2, 3, 4 }, // 200(c8)
    { 2, 3, 5, 6, 7 }, // 201(c9)
    { 2, 3, 5, 6 }, // 202(ca)
    { 2, 3, 5, 7 }, // 203(cb)
    { 2, 3, 5 }, // 204(cc)
    { 2, 3, 6, 7 }, // 205(cd)
    { 2, 3, 6 }, // 206(ce)
    { 2, 3, 7 }, // 207(cf)
    { 2, 3 }, // 208(d0)
    { 2, 4, 5, 6, 7 }, // 209(d1)
    { 2, 4, 5, 6 }, // 210(d2)
    { 2, 4, 5, 7 }, // 211(d3)
    { 2, 4, 5 }, // 212(d4)
    { 2, 4, 6, 7 }, // 213(d5)
    { 2, 4, 6 }, // 214(d6)
    { 2, 4, 7 }, // 215(d7)
    { 2, 4 }, // 216(d8)
    { 2, 5, 6, 7 }, // 217(d9)
    { 2, 5, 6 }, // 218(da)
    { 2, 5, 7 }, // 219(db)
    { 2, 5 }, // 220(dc)
    { 2, 6, 7 }, // 221(dd)
    { 2, 6 }, // 222(de)
    { 2, 7 }, // 223(df)
    { 2 }, // 224(e0)
    { 3, 4, 5, 6, 7 }, // 225(e1)
    { 3, 4, 5, 6 }, // 226(e2)
    { 3, 4, 5, 7 }, // 227(e3)
    { 3, 4, 5 }, // 228(e4)
    { 3, 4, 6, 7 }, // 229(e5)
    { 3, 4, 6 }, // 230(e6)
    { 3, 4, 7 }, // 231(e7)
    { 3, 4 }, // 232(e8)
    { 3, 5, 6, 7 }, // 233(e9)
    { 3, 5, 6 }, // 234(ea)
    { 3, 5, 7 }, // 235(eb)
    { 3, 5 }, // 236(ec)
    { 3, 6, 7 }, // 237(ed)
    { 3, 6 }, // 238(ee)
    { 3, 7 }, // 239(ef)
    { 3 }, // 240(f0)
    { 4, 5, 6, 7 }, // 241(f1)
    { 4, 5, 6 }, // 242(f2)
    { 4, 5, 7 }, // 243(f3)
    { 4, 5 }, // 244(f4)
    { 4, 6, 7 }, // 245(f5)
    { 4, 6 }, // 246(f6)
    { 4, 7 }, // 247(f7)
    { 4 }, // 248(f8)
    { 5, 6, 7 }, // 249(f9)
    { 5, 6 }, // 250(fa)
    { 5, 7 }, // 251(fb)
    { 5 }, // 252(fc)
    { 6, 7 }, // 253(fd)
    { 6 }, // 254(fe)
    { 7 }, // 255(ff)
    {} };

    private static final long serialVersionUID = -7658605229245494623L;
}
