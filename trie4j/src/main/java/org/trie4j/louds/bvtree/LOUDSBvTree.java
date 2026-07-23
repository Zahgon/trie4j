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
package org.trie4j.louds.bvtree;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import org.trie4j.bv.BytesSuccinctBitVector;
import org.trie4j.bv.SuccinctBitVector;
import org.trie4j.util.Range;

public class LOUDSBvTree implements Externalizable, BvTree {

    public LOUDSBvTree() {
        this(0);
    }

    public LOUDSBvTree(int initialNodeCapacity) {
        sbv = new BytesSuccinctBitVector(initialNodeCapacity * 2);
    }

    public LOUDSBvTree(SuccinctBitVector sbv) {
        this.sbv = sbv;
    }

    public SuccinctBitVector getSbv() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void appendSelf() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void getChildNodeIds(int selfNodeId, Range range) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void trimToSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SuccinctBitVector sbv;
}
