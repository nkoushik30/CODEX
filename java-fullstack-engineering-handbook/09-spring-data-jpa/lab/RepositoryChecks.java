package lab;

import java.util.List;

public final class RepositoryChecks {
    private RepositoryChecks() {}
    public static void main(String[] args) {
        var page = new RepositoryContract.Page<>(List.of("a","b"), 2);
        assert page.content().size()==2;
        boolean immutable=false; try { page.content().add("c"); } catch (UnsupportedOperationException expected) { immutable=true; }
        assert immutable;
        boolean rejected=false; try { new RepositoryContract.PageRequest(0,1000,"id"); } catch (IllegalArgumentException expected) { rejected=true; }
        assert rejected; System.out.println("JPA repository contract checks passed: 3");
    }
}
