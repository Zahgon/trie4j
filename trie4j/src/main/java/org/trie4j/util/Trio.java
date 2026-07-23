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

public class Trio<T, U, V> {

    public static <T, U, V> Trio<T, U, V> create(T first, U second, V third) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Trio(T first, U second, V third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }

    public T getFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirst(T first) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public U getSecond() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSecond(U second) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public V getThird() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setThird(V third) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private T first;

    private U second;

    private V third;
}
