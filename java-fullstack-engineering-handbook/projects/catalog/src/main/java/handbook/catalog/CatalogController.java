package handbook.catalog;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/items")
class CatalogController {
    private final CatalogService service;

    CatalogController(CatalogService service) { this.service = service; }

    @GetMapping
    List<Item> list(@RequestParam(defaultValue = "25") @Min(1) @Max(100) int limit) {
        return service.list(limit);
    }

    @GetMapping("/{sku}")
    Item get(@PathVariable String sku) { return service.get(sku); }

    @PostMapping
    ResponseEntity<Item> add(@Valid @RequestBody Create input) {
        return ResponseEntity.created(URI.create("/api/items/" + input.sku())).body(service.add(input));
    }

    @PostMapping("/{sku}/reservations")
    Item reserve(@PathVariable String sku, @Valid @RequestBody Reserve input) {
        return service.reserve(sku, input.quantity());
    }

    record Create(@NotBlank @Pattern(regexp = "[A-Z0-9_-]{1,40}") String sku,
                  @NotBlank @Size(max = 120) String name,
                  @NotNull @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal price,
                  @NotNull @Min(0) Integer stock) {}
    record Reserve(@NotNull @Min(1) Integer quantity) {}
    record Item(String sku, String name, BigDecimal price, int stock) {}
}
