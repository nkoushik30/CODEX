package handbook.catalog;

import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityManager;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
class CatalogService {
    private final CatalogRepository items;
    private final EntityManager em;

    CatalogService(CatalogRepository items, EntityManager em) {
        this.items = items;
        this.em = em;
    }

    @Transactional(readOnly = true)
    List<CatalogController.Item> list(int limit) {
        return items.findAll(PageRequest.of(0, limit, Sort.by("sku"))).map(CatalogItem::view).getContent();
    }

    @Transactional(readOnly = true)
    CatalogController.Item get(String sku) {
        return items.findById(sku).map(CatalogItem::view)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "item not found"));
    }

    @Transactional
    CatalogController.Item add(CatalogController.Create input) {
        CatalogItem item = new CatalogItem(input.sku(), input.name().strip(), input.price(), input.stock());
        em.persist(item);
        em.flush();
        return item.view();
    }

    @Transactional
    CatalogController.Item reserve(String sku, int quantity) {
        if (items.reserve(sku, quantity) != 1) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "inventory reservation declined");
        }
        return get(sku);
    }
}
