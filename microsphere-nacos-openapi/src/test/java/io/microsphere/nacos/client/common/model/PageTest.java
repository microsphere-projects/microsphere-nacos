/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.microsphere.nacos.client.common.model;

import org.junit.jupiter.api.Test;

import static java.util.Collections.emptyList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PageTest {

    @Test
    void usesOneBasedPageNumbers() {
        Page<String> page = new Page<>(3, singletonList("service"), 1, 1);
        assertTrue(page.isFirst());
        assertFalse(page.hasPrevious());
        assertTrue(page.hasNext());
        assertFalse(page.isLast());

        page.setPageNumber(2);
        assertFalse(page.isFirst());
        assertTrue(page.hasPrevious());
        assertTrue(page.hasNext());
        assertFalse(page.isLast());

        page.setPageNumber(3);
        assertTrue(page.hasPrevious());
        assertFalse(page.hasNext());
        assertTrue(page.isLast());

        page.setPageNumber(4);
        assertFalse(page.hasNext());
        assertTrue(page.isLast());
    }

    @Test
    void emptyResultHasNoAdjacentPages() {
        Page<String> page = new Page<>(0, emptyList(), 1, 10);
        assertTrue(page.isFirst());
        assertTrue(page.isLast());
        assertFalse(page.hasPrevious());
        assertFalse(page.hasNext());
    }
}
