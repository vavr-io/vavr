/* ____  ______________  ________________________  __________
 * \   \/   /      \   \/   /   __/   /      \   \/   /      \
 *  \______/___/\___\______/___/_____/___/\___\______/___/\___\
 *
 * Copyright 2014-2026 Vavr, https://vavr.io
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.vavr.collection;

import io.vavr.Tuple;
import io.vavr.Tuple2;
import java.math.BigDecimal;
import java.util.*;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.*;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

public class LinkedHashMultimapTest extends AbstractMultimapTest {

    @Override
    protected String className() {
        return "LinkedHashMultimap[" + containerName() + "]";
    }

    @Override
    <T1, T2> java.util.Map<T1, T2> javaEmptyMap() {
        return new java.util.LinkedHashMap<>();
    }

    @Override
    protected <T1 extends Comparable<T1>, T2> LinkedHashMultimap<T1, T2> emptyMap(Comparator<? super T2> comparator) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().empty();
            case SET:
                return LinkedHashMultimap.withSet().empty();
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(comparator).empty();
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T> Collector<Tuple2<Integer, T>, ArrayList<Tuple2<Integer, T>>, ? extends Multimap<Integer, T>> mapCollector() {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().collector();
            case SET:
                return LinkedHashMultimap.withSet().collector();
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).collector();
            default:
                throw new RuntimeException();
        }
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    @Override
    protected final <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapOfTuples(Tuple2<? extends K, ? extends V>... entries) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().ofEntries(entries);
            case SET:
                return LinkedHashMultimap.withSet().ofEntries(entries);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).ofEntries(entries);
            default:
                throw new RuntimeException();
        }
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    @Override
    protected final <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapOfEntries(java.util.Map.Entry<? extends K, ? extends V>... entries) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().ofEntries(entries);
            case SET:
                return LinkedHashMultimap.withSet().ofEntries(entries);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).ofEntries(entries);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapOfPairs(K k1, V v1, K k2, V v2, K k3, V v3) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().of(k1, v1, k2, v2, k3, v3);
            case SET:
                return LinkedHashMultimap.withSet().of(k1, v1, k2, v2, k3, v3);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).of(k1, v1, k2, v2, k3, v3);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapOf(K key, V value) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().of(key, value);
            case SET:
                return LinkedHashMultimap.withSet().of(key, value);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).of(key, value);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<? super K>, V> LinkedHashMultimap<K, V> mapOf(Map<? extends K, ? extends V> map) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().ofAll(map);
            case SET:
                return LinkedHashMultimap.withSet().ofAll(map);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).ofAll(map);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T, K extends Comparable<? super K>, V> LinkedHashMultimap<K, V> mapOf(Stream<? extends T> stream, Function<? super T, ? extends K> keyMapper, Function<? super T, ? extends V> valueMapper) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().ofAll(stream, keyMapper, valueMapper);
            case SET:
                return LinkedHashMultimap.withSet().ofAll(stream, keyMapper, valueMapper);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).ofAll(stream, keyMapper, valueMapper);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T, K extends Comparable<? super K>, V> LinkedHashMultimap<K, V> mapOf(Stream<? extends T> stream, Function<? super T, Tuple2<? extends K, ? extends V>> f) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().ofAll(stream, f);
            case SET:
                return LinkedHashMultimap.withSet().ofAll(stream, f);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).ofAll(stream, f);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapTabulate(int n, Function<? super Integer, ? extends Tuple2<? extends K, ? extends V>> f) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().tabulate(n, f);
            case SET:
                return LinkedHashMultimap.withSet().tabulate(n, f);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).tabulate(n, f);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> LinkedHashMultimap<K, V> mapFill(int n, Supplier<? extends Tuple2<? extends K, ? extends V>> s) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().fill(n, s);
            case SET:
                return LinkedHashMultimap.withSet().fill(n, s);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).fill(n, s);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> Multimap<K, V> mapFill(int n, Tuple2<? extends K, ? extends V> element) {
        switch (containerType) {
            case SEQ:
                return LinkedHashMultimap.withSeq().fill(n, element);
            case SET:
                return LinkedHashMultimap.withSet().fill(n, element);
            case SORTED_SET:
                return LinkedHashMultimap.withSortedSet(Comparators.naturalComparator()).fill(n, element);
            default:
                throw new RuntimeException();
        }
    }

    // -- narrow

    @TestTemplate
    public void shouldNarrowMap() {
        final LinkedHashMultimap<Integer, Number> int2doubleMap = (LinkedHashMultimap<Integer, Number>) this.<Integer, Number> emptyMap().put(1, 1.0d);
        final LinkedHashMultimap<Number, Number> number2numberMap = LinkedHashMultimap.narrow(int2doubleMap);
        final int actual = number2numberMap.put(new BigDecimal("2"), new BigDecimal("2.0")).values().sum().intValue();
        assertThat(actual).isEqualTo(3);
    }

    // -- spliterator

    @TestTemplate
    public void shouldNotHaveSortedSpliterator() {
        assertThat(of(1, 2, 3).spliterator().hasCharacteristics(Spliterator.SORTED)).isFalse();
    }

    @TestTemplate
    public void shouldHaveOrderedSpliterator() {
        assertThat(of(1, 2, 3).spliterator().hasCharacteristics(Spliterator.ORDERED)).isTrue();
    }

    // -- toJavaMap

    @TestTemplate
    public void shouldPreserveInsertionOrderInToJavaMap() {
        final Multimap<String, Integer> map = mapOfPairs("c", 3, "a", 1, "b", 2);
        final java.util.Map<String, java.util.Collection<Integer>> javaMap = map.toJavaMap();
        assertThat(javaMap).isInstanceOf(java.util.LinkedHashMap.class);
        assertThat(new ArrayList<>(javaMap.keySet())).isEqualTo(List.of("c", "a", "b").asJava());
    }

    // -- isSequential()

    @TestTemplate
    public void shouldReturnTrueWhenIsSequentialCalled() {
        final Multimap<Integer, Integer> map = LinkedHashMultimap.withSeq().of(1, 2, 3, 4);
        assertThat(map.isSequential()).isTrue();
    }

    // -- replace / replaceValue preserve insertion order

    @Test
    public void shouldPreserveOrderWhenReplacingAnEntry() {
        final LinkedHashMultimap<Integer, String> map = LinkedHashMultimap.withSet().of(1, "a", 2, "b", 3, "c");
        assertThat(map.replace(Tuple.of(2, "b"), Tuple.of(2, "B")).toList())
          .containsExactly(Tuple.of(1, "a"), Tuple.of(2, "B"), Tuple.of(3, "c"));
        assertThat(map.replace(2, "b", "B").toList())
          .containsExactly(Tuple.of(1, "a"), Tuple.of(2, "B"), Tuple.of(3, "c"));
    }

    @Test
    public void shouldPreserveOrderWhenReplacingAValue() {
        final LinkedHashMultimap<Integer, String> map = LinkedHashMultimap.withSet().of(1, "a", 2, "b", 2, "c", 3, "d");
        assertThat(map.replaceValue(2, "B").toList())
          .containsExactly(Tuple.of(1, "a"), Tuple.of(2, "B"), Tuple.of(3, "d"));
    }

    @Test
    public void shouldReplaceOnlyTheFirstMatchingEntry() {
        final LinkedHashMultimap<Integer, String> map = LinkedHashMultimap.withSeq().of(1, "a", 1, "a", 2, "b");
        assertThat(map.replace(Tuple.of(1, "a"), Tuple.of(1, "x")).toList())
          .containsExactly(Tuple.of(1, "x"), Tuple.of(1, "a"), Tuple.of(2, "b"));
    }
}
