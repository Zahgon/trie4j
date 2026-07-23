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

import java.io.Serializable;
import java.util.Arrays;

public class LongsRank1OnlySuccinctBitVector implements Serializable, SuccinctBitVector {

    public LongsRank1OnlySuccinctBitVector() {
        this(16);
    }

    public LongsRank1OnlySuccinctBitVector(int initialCapacity) {
        if (initialCapacity == 0) {
            this.longs = new long[] {};
            this.countCache1 = new int[] {};
        } else {
            this.longs = new long[longsSize(initialCapacity)];
            this.countCache1 = new int[countCacheSize(initialCapacity)];
        }
    }

    public LongsRank1OnlySuccinctBitVector(byte[] bytes, int bitsSize) {
        this.size = bitsSize;
        this.longs = new long[longsSize(bitsSize)];
        this.countCache1 = new int[countCacheSize(bitsSize)];
        int n = bytes.length;
        for (int i = 0; i < n; i++) {
            int b = bytes[i] & 0xff;
            longs[i / 8] |= (long) b << ((7 - (i % 8)) * 8);
            byte[] onePosInB = BITPOS1[b];
            int rest = bitsSize - i * 8;
            if (rest < 8) {
                // 残りより後の0の位置は扱わない
                int nz = onePosInB.length;
                for (int j = 0; j < nz; j++) {
                    if (onePosInB[j] >= rest) {
                        onePosInB = Arrays.copyOf(onePosInB, j);
                        break;
                    }
                }
            }
            size1 += onePosInB.length;
            if ((i + 1) % (BITS_IN_COUNTCACHE / 8) == 0) {
                countCache1[i / (BITS_IN_COUNTCACHE / 8)] = size1;
            }
            if (rest < 8)
                break;
        }
        countCache1[(size - 1) / BITS_IN_COUNTCACHE] = size1;
    }

    public LongsRank1OnlySuccinctBitVector(long[] longs, int size, int size1, int[] countCache1) {
        this.longs = longs;
        this.size = size;
        this.size1 = size1;
        this.countCache1 = countCache1;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long[] getLongs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int[] getCountCache1() {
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

    public int getSize1() {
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

    public int rank0(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rank1(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int rank(int pos, boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select0(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int select1(int count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int select(int count, boolean b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int next0(int pos) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void extendLongsAndCountCache() {
        int longsSize = (int) (longs.length * 1.2) + 1;
        longs = Arrays.copyOf(longs, longsSize);
        int cacheSize = longsSize * BITS_IN_BLOCK / BITS_IN_COUNTCACHE + 1;
        countCache1 = Arrays.copyOf(countCache1, cacheSize);
    }

    private static int longsSize(int bitSize) {
        return (bitSize - 1) / BITS_IN_BLOCK + 1;
    }

    private static int countCacheSize(int bitSize) {
        return (bitSize - 1) / BITS_IN_COUNTCACHE + 1;
    }

    static final int BITS_IN_BLOCK = 64;

    static final int BITS_IN_COUNTCACHE = 1 * 64;

    private long[] longs;

    private int size;

    private int size1;

    private int[] countCache1;

    private static final byte[][] BITPOS1 = { // 0(0)
    {}, // 1(1)
    { 7 }, // 2(2)
    { 6 }, // 3(3)
    { 6, 7 }, // 4(4)
    { 5 }, // 5(5)
    { 5, 7 }, // 6(6)
    { 5, 6 }, // 7(7)
    { 5, 6, 7 }, // 8(8)
    { 4 }, // 9(9)
    { 4, 7 }, // 10(a)
    { 4, 6 }, // 11(b)
    { 4, 6, 7 }, // 12(c)
    { 4, 5 }, // 13(d)
    { 4, 5, 7 }, // 14(e)
    { 4, 5, 6 }, // 15(f)
    { 4, 5, 6, 7 }, // 16(10)
    { 3 }, // 17(11)
    { 3, 7 }, // 18(12)
    { 3, 6 }, // 19(13)
    { 3, 6, 7 }, // 20(14)
    { 3, 5 }, // 21(15)
    { 3, 5, 7 }, // 22(16)
    { 3, 5, 6 }, // 23(17)
    { 3, 5, 6, 7 }, // 24(18)
    { 3, 4 }, // 25(19)
    { 3, 4, 7 }, // 26(1a)
    { 3, 4, 6 }, // 27(1b)
    { 3, 4, 6, 7 }, // 28(1c)
    { 3, 4, 5 }, // 29(1d)
    { 3, 4, 5, 7 }, // 30(1e)
    { 3, 4, 5, 6 }, // 31(1f)
    { 3, 4, 5, 6, 7 }, // 32(20)
    { 2 }, // 33(21)
    { 2, 7 }, // 34(22)
    { 2, 6 }, // 35(23)
    { 2, 6, 7 }, // 36(24)
    { 2, 5 }, // 37(25)
    { 2, 5, 7 }, // 38(26)
    { 2, 5, 6 }, // 39(27)
    { 2, 5, 6, 7 }, // 40(28)
    { 2, 4 }, // 41(29)
    { 2, 4, 7 }, // 42(2a)
    { 2, 4, 6 }, // 43(2b)
    { 2, 4, 6, 7 }, // 44(2c)
    { 2, 4, 5 }, // 45(2d)
    { 2, 4, 5, 7 }, // 46(2e)
    { 2, 4, 5, 6 }, // 47(2f)
    { 2, 4, 5, 6, 7 }, // 48(30)
    { 2, 3 }, // 49(31)
    { 2, 3, 7 }, // 50(32)
    { 2, 3, 6 }, // 51(33)
    { 2, 3, 6, 7 }, // 52(34)
    { 2, 3, 5 }, // 53(35)
    { 2, 3, 5, 7 }, // 54(36)
    { 2, 3, 5, 6 }, // 55(37)
    { 2, 3, 5, 6, 7 }, // 56(38)
    { 2, 3, 4 }, // 57(39)
    { 2, 3, 4, 7 }, // 58(3a)
    { 2, 3, 4, 6 }, // 59(3b)
    { 2, 3, 4, 6, 7 }, // 60(3c)
    { 2, 3, 4, 5 }, // 61(3d)
    { 2, 3, 4, 5, 7 }, // 62(3e)
    { 2, 3, 4, 5, 6 }, // 63(3f)
    { 2, 3, 4, 5, 6, 7 }, // 64(40)
    { 1 }, // 65(41)
    { 1, 7 }, // 66(42)
    { 1, 6 }, // 67(43)
    { 1, 6, 7 }, // 68(44)
    { 1, 5 }, // 69(45)
    { 1, 5, 7 }, // 70(46)
    { 1, 5, 6 }, // 71(47)
    { 1, 5, 6, 7 }, // 72(48)
    { 1, 4 }, // 73(49)
    { 1, 4, 7 }, // 74(4a)
    { 1, 4, 6 }, // 75(4b)
    { 1, 4, 6, 7 }, // 76(4c)
    { 1, 4, 5 }, // 77(4d)
    { 1, 4, 5, 7 }, // 78(4e)
    { 1, 4, 5, 6 }, // 79(4f)
    { 1, 4, 5, 6, 7 }, // 80(50)
    { 1, 3 }, // 81(51)
    { 1, 3, 7 }, // 82(52)
    { 1, 3, 6 }, // 83(53)
    { 1, 3, 6, 7 }, // 84(54)
    { 1, 3, 5 }, // 85(55)
    { 1, 3, 5, 7 }, // 86(56)
    { 1, 3, 5, 6 }, // 87(57)
    { 1, 3, 5, 6, 7 }, // 88(58)
    { 1, 3, 4 }, // 89(59)
    { 1, 3, 4, 7 }, // 90(5a)
    { 1, 3, 4, 6 }, // 91(5b)
    { 1, 3, 4, 6, 7 }, // 92(5c)
    { 1, 3, 4, 5 }, // 93(5d)
    { 1, 3, 4, 5, 7 }, // 94(5e)
    { 1, 3, 4, 5, 6 }, // 95(5f)
    { 1, 3, 4, 5, 6, 7 }, // 96(60)
    { 1, 2 }, // 97(61)
    { 1, 2, 7 }, // 98(62)
    { 1, 2, 6 }, // 99(63)
    { 1, 2, 6, 7 }, // 100(64)
    { 1, 2, 5 }, // 101(65)
    { 1, 2, 5, 7 }, // 102(66)
    { 1, 2, 5, 6 }, // 103(67)
    { 1, 2, 5, 6, 7 }, // 104(68)
    { 1, 2, 4 }, // 105(69)
    { 1, 2, 4, 7 }, // 106(6a)
    { 1, 2, 4, 6 }, // 107(6b)
    { 1, 2, 4, 6, 7 }, // 108(6c)
    { 1, 2, 4, 5 }, // 109(6d)
    { 1, 2, 4, 5, 7 }, // 110(6e)
    { 1, 2, 4, 5, 6 }, // 111(6f)
    { 1, 2, 4, 5, 6, 7 }, // 112(70)
    { 1, 2, 3 }, // 113(71)
    { 1, 2, 3, 7 }, // 114(72)
    { 1, 2, 3, 6 }, // 115(73)
    { 1, 2, 3, 6, 7 }, // 116(74)
    { 1, 2, 3, 5 }, // 117(75)
    { 1, 2, 3, 5, 7 }, // 118(76)
    { 1, 2, 3, 5, 6 }, // 119(77)
    { 1, 2, 3, 5, 6, 7 }, // 120(78)
    { 1, 2, 3, 4 }, // 121(79)
    { 1, 2, 3, 4, 7 }, // 122(7a)
    { 1, 2, 3, 4, 6 }, // 123(7b)
    { 1, 2, 3, 4, 6, 7 }, // 124(7c)
    { 1, 2, 3, 4, 5 }, // 125(7d)
    { 1, 2, 3, 4, 5, 7 }, // 126(7e)
    { 1, 2, 3, 4, 5, 6 }, // 127(7f)
    { 1, 2, 3, 4, 5, 6, 7 }, // 128(80)
    { 0 }, // 129(81)
    { 0, 7 }, // 130(82)
    { 0, 6 }, // 131(83)
    { 0, 6, 7 }, // 132(84)
    { 0, 5 }, // 133(85)
    { 0, 5, 7 }, // 134(86)
    { 0, 5, 6 }, // 135(87)
    { 0, 5, 6, 7 }, // 136(88)
    { 0, 4 }, // 137(89)
    { 0, 4, 7 }, // 138(8a)
    { 0, 4, 6 }, // 139(8b)
    { 0, 4, 6, 7 }, // 140(8c)
    { 0, 4, 5 }, // 141(8d)
    { 0, 4, 5, 7 }, // 142(8e)
    { 0, 4, 5, 6 }, // 143(8f)
    { 0, 4, 5, 6, 7 }, // 144(90)
    { 0, 3 }, // 145(91)
    { 0, 3, 7 }, // 146(92)
    { 0, 3, 6 }, // 147(93)
    { 0, 3, 6, 7 }, // 148(94)
    { 0, 3, 5 }, // 149(95)
    { 0, 3, 5, 7 }, // 150(96)
    { 0, 3, 5, 6 }, // 151(97)
    { 0, 3, 5, 6, 7 }, // 152(98)
    { 0, 3, 4 }, // 153(99)
    { 0, 3, 4, 7 }, // 154(9a)
    { 0, 3, 4, 6 }, // 155(9b)
    { 0, 3, 4, 6, 7 }, // 156(9c)
    { 0, 3, 4, 5 }, // 157(9d)
    { 0, 3, 4, 5, 7 }, // 158(9e)
    { 0, 3, 4, 5, 6 }, // 159(9f)
    { 0, 3, 4, 5, 6, 7 }, // 160(a0)
    { 0, 2 }, // 161(a1)
    { 0, 2, 7 }, // 162(a2)
    { 0, 2, 6 }, // 163(a3)
    { 0, 2, 6, 7 }, // 164(a4)
    { 0, 2, 5 }, // 165(a5)
    { 0, 2, 5, 7 }, // 166(a6)
    { 0, 2, 5, 6 }, // 167(a7)
    { 0, 2, 5, 6, 7 }, // 168(a8)
    { 0, 2, 4 }, // 169(a9)
    { 0, 2, 4, 7 }, // 170(aa)
    { 0, 2, 4, 6 }, // 171(ab)
    { 0, 2, 4, 6, 7 }, // 172(ac)
    { 0, 2, 4, 5 }, // 173(ad)
    { 0, 2, 4, 5, 7 }, // 174(ae)
    { 0, 2, 4, 5, 6 }, // 175(af)
    { 0, 2, 4, 5, 6, 7 }, // 176(b0)
    { 0, 2, 3 }, // 177(b1)
    { 0, 2, 3, 7 }, // 178(b2)
    { 0, 2, 3, 6 }, // 179(b3)
    { 0, 2, 3, 6, 7 }, // 180(b4)
    { 0, 2, 3, 5 }, // 181(b5)
    { 0, 2, 3, 5, 7 }, // 182(b6)
    { 0, 2, 3, 5, 6 }, // 183(b7)
    { 0, 2, 3, 5, 6, 7 }, // 184(b8)
    { 0, 2, 3, 4 }, // 185(b9)
    { 0, 2, 3, 4, 7 }, // 186(ba)
    { 0, 2, 3, 4, 6 }, // 187(bb)
    { 0, 2, 3, 4, 6, 7 }, // 188(bc)
    { 0, 2, 3, 4, 5 }, // 189(bd)
    { 0, 2, 3, 4, 5, 7 }, // 190(be)
    { 0, 2, 3, 4, 5, 6 }, // 191(bf)
    { 0, 2, 3, 4, 5, 6, 7 }, // 192(c0)
    { 0, 1 }, // 193(c1)
    { 0, 1, 7 }, // 194(c2)
    { 0, 1, 6 }, // 195(c3)
    { 0, 1, 6, 7 }, // 196(c4)
    { 0, 1, 5 }, // 197(c5)
    { 0, 1, 5, 7 }, // 198(c6)
    { 0, 1, 5, 6 }, // 199(c7)
    { 0, 1, 5, 6, 7 }, // 200(c8)
    { 0, 1, 4 }, // 201(c9)
    { 0, 1, 4, 7 }, // 202(ca)
    { 0, 1, 4, 6 }, // 203(cb)
    { 0, 1, 4, 6, 7 }, // 204(cc)
    { 0, 1, 4, 5 }, // 205(cd)
    { 0, 1, 4, 5, 7 }, // 206(ce)
    { 0, 1, 4, 5, 6 }, // 207(cf)
    { 0, 1, 4, 5, 6, 7 }, // 208(d0)
    { 0, 1, 3 }, // 209(d1)
    { 0, 1, 3, 7 }, // 210(d2)
    { 0, 1, 3, 6 }, // 211(d3)
    { 0, 1, 3, 6, 7 }, // 212(d4)
    { 0, 1, 3, 5 }, // 213(d5)
    { 0, 1, 3, 5, 7 }, // 214(d6)
    { 0, 1, 3, 5, 6 }, // 215(d7)
    { 0, 1, 3, 5, 6, 7 }, // 216(d8)
    { 0, 1, 3, 4 }, // 217(d9)
    { 0, 1, 3, 4, 7 }, // 218(da)
    { 0, 1, 3, 4, 6 }, // 219(db)
    { 0, 1, 3, 4, 6, 7 }, // 220(dc)
    { 0, 1, 3, 4, 5 }, // 221(dd)
    { 0, 1, 3, 4, 5, 7 }, // 222(de)
    { 0, 1, 3, 4, 5, 6 }, // 223(df)
    { 0, 1, 3, 4, 5, 6, 7 }, // 224(e0)
    { 0, 1, 2 }, // 225(e1)
    { 0, 1, 2, 7 }, // 226(e2)
    { 0, 1, 2, 6 }, // 227(e3)
    { 0, 1, 2, 6, 7 }, // 228(e4)
    { 0, 1, 2, 5 }, // 229(e5)
    { 0, 1, 2, 5, 7 }, // 230(e6)
    { 0, 1, 2, 5, 6 }, // 231(e7)
    { 0, 1, 2, 5, 6, 7 }, // 232(e8)
    { 0, 1, 2, 4 }, // 233(e9)
    { 0, 1, 2, 4, 7 }, // 234(ea)
    { 0, 1, 2, 4, 6 }, // 235(eb)
    { 0, 1, 2, 4, 6, 7 }, // 236(ec)
    { 0, 1, 2, 4, 5 }, // 237(ed)
    { 0, 1, 2, 4, 5, 7 }, // 238(ee)
    { 0, 1, 2, 4, 5, 6 }, // 239(ef)
    { 0, 1, 2, 4, 5, 6, 7 }, // 240(f0)
    { 0, 1, 2, 3 }, // 241(f1)
    { 0, 1, 2, 3, 7 }, // 242(f2)
    { 0, 1, 2, 3, 6 }, // 243(f3)
    { 0, 1, 2, 3, 6, 7 }, // 244(f4)
    { 0, 1, 2, 3, 5 }, // 245(f5)
    { 0, 1, 2, 3, 5, 7 }, // 246(f6)
    { 0, 1, 2, 3, 5, 6 }, // 247(f7)
    { 0, 1, 2, 3, 5, 6, 7 }, // 248(f8)
    { 0, 1, 2, 3, 4 }, // 249(f9)
    { 0, 1, 2, 3, 4, 7 }, // 250(fa)
    { 0, 1, 2, 3, 4, 6 }, // 251(fb)
    { 0, 1, 2, 3, 4, 6, 7 }, // 252(fc)
    { 0, 1, 2, 3, 4, 5 }, // 253(fd)
    { 0, 1, 2, 3, 4, 5, 7 }, // 254(fe)
    { 0, 1, 2, 3, 4, 5, 6 }, // 255(ff)
    { 0, 1, 2, 3, 4, 5, 6, 7 } };

    private static final long serialVersionUID = -7658605229245494623L;
}
