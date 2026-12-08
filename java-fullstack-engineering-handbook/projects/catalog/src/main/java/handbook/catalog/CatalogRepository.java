package handbook.catalog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

interface CatalogRepository extends JpaRepository<CatalogItem, String> {
    @Modifying(clearAutomatically = true)
    @Query("update CatalogItem i set i.stock = i.stock - :quantity where i.sku = :sku and i.stock >= :quantity")
    int reserve(@Param("sku") String sku, @Param("quantity") int quantity);
}
