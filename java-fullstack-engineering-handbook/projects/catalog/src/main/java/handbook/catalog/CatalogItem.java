package handbook.catalog;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "catalog_item")
public class CatalogItem {
    @Id
    @Column(length = 40, nullable = false)
    private String sku;
    @Column(length = 120, nullable = false)
    private String name;
    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal price;
    @Column(nullable = false)
    private int stock;

    protected CatalogItem() {}

    CatalogItem(String sku, String name, BigDecimal price, int stock) {
        this.sku = sku;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    CatalogController.Item view() {
        return new CatalogController.Item(sku, name, price, stock);
    }
}
