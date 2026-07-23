/*
 * Copyright 2013 Takao Nakaguchi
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

import java.io.DataInputStream;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class BitVector01Divider implements Externalizable {

    public BitVector01Divider() {
    }

    public BitVector01Divider(BitVector r0, BitVector r1) {
        this.r0 = r0;
        this.r1 = r1;
    }

    public BitVector01Divider(boolean first, boolean zeroCounting) {
        this.first = first;
        this.zeroCounting = zeroCounting;
    }

    public boolean isFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isZeroCounting() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVectors(BitVector r0, BitVector r1) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append0() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void append1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void firstProc(boolean b) {
        zeroCounting = !b;
        r0.append0();
        r1.append0();
        first = false;
    }

    @Override
    public void readExternal(ObjectInput in) throws ClassNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void readFrom(InputStream is) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private transient BitVector r0;

    private transient BitVector r1;

    private boolean first = true;

    private boolean zeroCounting;
}
