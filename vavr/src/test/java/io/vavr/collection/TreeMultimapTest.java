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

import io.vavr.Tuple2;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

public class TreeMultimapTest extends AbstractMultimapTest {

    @Override
    protected String className() {
        return "TreeMultimap[" + containerName() + "]";
    }

    @Override
    <T1, T2> java.util.Map<T1, T2> javaEmptyMap() {
        return new java.util.TreeMap<>();
    }

    @Override
    protected <T1 extends Comparable<T1>, T2> TreeMultimap<T1, T2> emptyMap(Comparator<? super T2> comparator) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().empty();
            case SET:
                return TreeMultimap.withSet().empty();
            case SORTED_SET:
                return TreeMultimap.withSortedSet(comparator).empty();
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T> Collector<Tuple2<Integer, T>, ArrayList<Tuple2<Integer, T>>, ? extends Multimap<Integer, T>> mapCollector() {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().collector();
            case SET:
                return TreeMultimap.withSet().collector();
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).collector();
            default:
                throw new RuntimeException();
        }
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    @Override
    protected final <K extends Comparable<K>, V> TreeMultimap<K, V> mapOfTuples(Tuple2<? extends K, ? extends V>... entries) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().ofEntries(entries);
            case SET:
                return TreeMultimap.withSet().ofEntries(entries);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).ofEntries(entries);
            default:
                throw new RuntimeException();
        }
    }

    @SuppressWarnings("varargs")
    @SafeVarargs
    @Override
    protected final <K extends Comparable<K>, V> TreeMultimap<K, V> mapOfEntries(java.util.Map.Entry<? extends K, ? extends V>... entries) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().ofEntries(entries);
            case SET:
                return TreeMultimap.withSet().ofEntries(entries);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).ofEntries(entries);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> TreeMultimap<K, V> mapOfPairs(K k1, V v1, K k2, V v2, K k3, V v3) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().of(k1, v1, k2, v2, k3, v3);
            case SET:
                return TreeMultimap.withSet().of(k1, v1, k2, v2, k3, v3);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).of(k1, v1, k2, v2, k3, v3);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> TreeMultimap<K, V> mapOf(K key, V value) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().of(key, value);
            case SET:
                return TreeMultimap.withSet().of(key, value);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).of(key, value);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<? super K>, V> TreeMultimap<K, V> mapOf(Map<? extends K, ? extends V> map) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().ofAll(map);
            case SET:
                return TreeMultimap.withSet().ofAll(map);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).ofAll(map);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T, K extends Comparable<? super K>, V> TreeMultimap<K, V> mapOf(Stream<? extends T> stream, Function<? super T, ? extends K> keyMapper, Function<? super T, ? extends V> valueMapper) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().ofAll(stream, keyMapper, valueMapper);
            case SET:
                return TreeMultimap.withSet().ofAll(stream, keyMapper, valueMapper);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator())
                  .ofAll(stream, keyMapper, valueMapper);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <T, K extends Comparable<? super K>, V> TreeMultimap<K, V> mapOf(Stream<? extends T> stream, Function<? super T, Tuple2<? extends K, ? extends V>> f) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().ofAll(stream, f);
            case SET:
                return TreeMultimap.withSet().ofAll(stream, f);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).ofAll(stream, f);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> TreeMultimap<K, V> mapTabulate(int n, Function<? super Integer, ? extends Tuple2<? extends K, ? extends V>> f) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().tabulate(n, f);
            case SET:
                return TreeMultimap.withSet().tabulate(n, f);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).tabulate(n, f);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> TreeMultimap<K, V> mapFill(int n, Supplier<? extends Tuple2<? extends K, ? extends V>> s) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().fill(n, s);
            case SET:
                return TreeMultimap.withSet().fill(n, s);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).fill(n, s);
            default:
                throw new RuntimeException();
        }
    }

    @Override
    protected <K extends Comparable<K>, V> Multimap<K, V> mapFill(int n, Tuple2<? extends K, ? extends V> element) {
        switch (containerType) {
            case SEQ:
                return TreeMultimap.withSeq().fill(n, element);
            case SET:
                return TreeMultimap.withSet().fill(n, element);
            case SORTED_SET:
                return TreeMultimap.withSortedSet(Comparators.naturalComparator()).fill(n, element);
            default:
                throw new RuntimeException();
        }
    }
    

    @Test
    public void shouldGroupSequenceEntriesByKeyComparator() {
        final Comparator<String> byLength = Comparator.comparingInt(String::length);
        final TreeMultimap<String, Integer> map = TreeMultimap.withSeq().ofEntries(byLength,
                List.of(new Tuple2<>("aa", 3), new Tuple2<>("b", 1), new Tuple2<>("cc", 2)));

        Assertions.assertThat(map.keySet().toList().map(String::length)).isEqualTo(List.of(1, 2));
        Assertions.assertThat(map.get("dd").get()).isEqualTo(List.of(3, 2));
    }

    // -- toJavaMap

    @TestTemplate
    public void shouldReturnJavaMapSortedUsingSameComparator() {
        final TreeMultimap<String, String> vavrMap = TreeMultimap.withSeq().of(Comparator.comparing(String::length), "aa", "aa", "b", "b");

        final LinkedList<String> orderedJavaMapKeys = new LinkedList<>();
        final LinkedList<String> orderedVavrMapKeys = new LinkedList<>();
        vavrMap.forEach((k,v) -> orderedVavrMapKeys.add(k));
        vavrMap.toJavaMap().forEach((k, v) -> orderedJavaMapKeys.add(k));
        
        Assertions.assertThat(orderedJavaMapKeys).containsExactly("b", "aa");
        Assertions.assertThat(orderedVavrMapKeys).containsExactly("b", "aa");
    }

    // -- static narrow

    @TestTemplate
    public void shouldNarrowMap() {
        final TreeMultimap<Integer, Number> int2doubleMap = (TreeMultimap<Integer, Number>) this.<Integer, Number>emptyMap()
          .put(1, 1.0d);
        final TreeMultimap<Number, Number> number2numberMap = TreeMultimap.narrow(int2doubleMap);
        final int actual = number2numberMap.put(2, new BigDecimal("2.0")).values().sum().intValue();
        assertThat(actual).isEqualTo(3);
    }

    // -- spliterator

    @TestTemplate
    public void shouldNotHaveSortedSpliterator() {
        assertThat(of(1, 2, 3).spliterator().hasCharacteristics(Spliterator.SORTED)).isFalse();
    }

    @TestTemplate
    public void shouldNotHaveOrderedSpliterator() {
        assertThat(of(1, 2, 3).spliterator().hasCharacteristics(Spliterator.ORDERED)).isFalse();
    }

    // -- comparator preservation

    @TestTemplate
    public void shouldPreserveComparatorOnFilter() {
        final Comparator<String> comparator = Comparator.comparing(String::length);
        final TreeMultimap<String, String> map = TreeMultimap.withSeq().of(comparator, "aa", "v1", "b", "v2", "ccc", "v3");
        final TreeMultimap<String, String> filtered = (TreeMultimap<String, String>) map.filter((k, v) -> k.length() <= 2);
        assertThat(filtered.comparator()).isSameAs(comparator);
        Assertions.assertThat(filtered.keySet().toList()).containsExactly("b", "aa");
    }

    @TestTemplate
    public void shouldPreserveComparatorOnDrop() {
        final Comparator<String> comparator = Comparator.comparing(String::length);
        final TreeMultimap<String, String> map = TreeMultimap.withSeq().of(comparator, "aa", "v1", "b", "v2", "ccc", "v3");
        final TreeMultimap<String, String> dropped = (TreeMultimap<String, String>) map.drop(1);
        assertThat(dropped.comparator()).isSameAs(comparator);
    }

    @TestTemplate
    public void shouldPreserveComparatorOnTake() {
        final Comparator<String> comparator = Comparator.comparing(String::length);
        final TreeMultimap<String, String> map = TreeMultimap.withSeq().of(comparator, "aa", "v1", "b", "v2", "ccc", "v3");
        final TreeMultimap<String, String> taken = (TreeMultimap<String, String>) map.take(2);
        assertThat(taken.comparator()).isSameAs(comparator);
    }

    // -- isSequential()

    @TestTemplate
    public void shouldReturnTrueWhenIsSequentialCalled() {
        assertThat(of(1, 2, 3).isSequential()).isFalse();
    }
}
