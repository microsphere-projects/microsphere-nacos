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
package io.microsphere.nacos.client.discovery.spring.cloud;

import io.microsphere.nacos.client.common.model.Page;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.microsphere.nacos.client.discovery.spring.cloud.NacosDiscoveryClient.collectServiceNames;
import static java.util.Arrays.asList;
import static java.util.Collections.singletonList;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NacosDiscoveryClientTest {

    @Test
    void readsEachPageOnceIncludingThePartialLastPage() {
        List<String> services = asList("a", "b", "c", "d", "e");
        List<String> result = collectServiceNames(number -> {
            int start = (number - 1) * 2;
            return new Page<>(services.size(), services.subList(start, Math.min(start + 2, services.size())), number, 2);
        });
        assertEquals(services, result);
    }

    @Test
    void stopsAtTheInitialPageCountWhenTheRegistryGrows() {
        List<String> result = collectServiceNames(number -> {
            if (number > 2) {
                throw new AssertionError("Unexpected request for page " + number);
            }
            return new Page<>(number + 1, singletonList("service-" + number), number, 1);
        });
        assertEquals(asList("service-1", "service-2"), result);
    }

    @Test
    void rejectsRepeatedPageNumbers() {
        Page<String> first = new Page<>(2, singletonList("a"), 1, 1);
        assertThrows(IllegalStateException.class, () -> collectServiceNames(number -> first));
    }
}
