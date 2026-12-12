package in.homecure.api.catalog;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/services")
public class ServiceCatalogController {
    private final JdbcTemplate jdbcTemplate;

    public ServiceCatalogController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public List<ServiceItem> listActiveServices() {
        return jdbcTemplate.query("""
                SELECT id, code, name, slug, description, service_type, highlights
                FROM services
                WHERE active = TRUE
                ORDER BY display_order, name
                """, (rs, rowNum) -> new ServiceItem(
                rs.getObject("id", UUID.class),
                rs.getString("code"),
                rs.getString("name"),
                rs.getString("slug"),
                rs.getString("description"),
                rs.getString("service_type"),
                rs.getString("highlights")
        ));
    }

    public record ServiceItem(UUID id, String code, String name, String slug,
                              String description, String serviceType, String highlights) {}
}
