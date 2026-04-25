package com.vito.akunkeuangan.util;

import lombok.Generated;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class StreamUtils {
    public static <T> Stream<T> streamOf(Iterable<T> iterable) {
        return StreamSupport.stream(Spliterators.spliteratorUnknownSize(iterable.iterator(), 16), false);
    }

    public static <T> Optional<T> findFirst(Stream<?> stream, Class<T> type) {
        Objects.requireNonNull(type);
        Optional var10000 = stream.filter(type::isInstance).findFirst();
        Objects.requireNonNull(type);
        return var10000.map(type::cast);
    }

    public static <T> List<T> findAllOfType(Stream<?> stream, Class<T> type) {
        Objects.requireNonNull(type);
        Stream var10000 = stream.filter(type::isInstance);
        Objects.requireNonNull(type);
        return (List)var10000.map(type::cast).collect(Collectors.toList());
    }

    @Generated
    private StreamUtils() {
    }
}
