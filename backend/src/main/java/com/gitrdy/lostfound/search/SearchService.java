package com.gitrdy.lostfound.search;

import com.gitrdy.lostfound.items.ItemReport;
import java.util.List;

public interface SearchService {
    List<ItemReport> search(String name, String category, String location);
}
