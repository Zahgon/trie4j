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
package org.trie4j.tail;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import org.trie4j.tail.index.TailIndex;

public class DefaultTailArray implements Externalizable, TailArray {

    public DefaultTailArray() {
    }

    public DefaultTailArray(CharSequence tail, TailIndex tailIndex) {
        this.tail = tail;
        this.tailIndex = tailIndex;
    }

    public CharSequence getTail() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailIndex getTailIndex() {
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

    public TailCharIterator newIterator(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TailCharIterator newIterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getIteratorOffset(int nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void getChars(StringBuilder builder, int nodeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CharSequence tail;

    private TailIndex tailIndex;
}
