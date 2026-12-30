package software.ulpgc.katas;

import java.util.List;

public class CatalogTransformer {
    public CatalogSummary summarize(List<BookDto> books) {
        List<String> titles = books.stream()
                .map(BookDto::title)
                .filter(title -> title != null && !title.isBlank())
                .toList();
        return new CatalogSummary(titles, titles.size());
    }
}
