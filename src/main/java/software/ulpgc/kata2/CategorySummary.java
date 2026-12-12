package software.ulpgc.kata2;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public final class CategorySummary {
    public Map<String, Long> count(List<Book> books) {
        return books.stream()
                .collect(Collectors.groupingBy(
                        Book::category,
                        TreeMap::new,
                        Collectors.counting()));
    }
}