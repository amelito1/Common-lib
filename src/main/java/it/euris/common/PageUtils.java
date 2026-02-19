package it.euris.common;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class PageUtils {

    private PageUtils() {}

    public static <T> Page<T> toPage(List<T> list, Pageable pageable) {
        int start = (int) pageable.getOffset();

        int end = Math.min(start + pageable.getPageSize(), list.size());
        return new PageImpl<>(list.subList(start, end), pageable, list.size());
    }

    public static <T> Page<T> toPage(Stream<T> stream, Pageable pageable) {
        return toPage(stream.collect(Collectors.toList()), pageable);
    }



}
