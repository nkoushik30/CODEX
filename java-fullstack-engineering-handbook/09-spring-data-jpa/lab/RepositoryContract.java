package lab;

import java.util.List;

public interface RepositoryContract<T, ID> {
    record PageRequest(int number, int size, String orderBy) {
        public PageRequest {
            if (number < 0 || size < 1 || size > 100) throw new IllegalArgumentException("invalid page bounds");
            if (!List.of("createdAt", "id").contains(orderBy)) throw new IllegalArgumentException("unsupported order");
        }
    }
    record Page<T>(List<T> content, long totalElements) {
        public Page { content = List.copyOf(content); if (totalElements < content.size()) throw new IllegalArgumentException("invalid total"); }
    }
    T findById(ID id);
    Page<T> findByOwner(String ownerId, PageRequest request);
}
