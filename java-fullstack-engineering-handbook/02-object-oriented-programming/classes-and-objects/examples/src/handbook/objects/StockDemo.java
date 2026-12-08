package handbook.objects;

public final class StockDemo {
    private StockDemo() {}

    public static void main(String[] args) {
        var first = new StockLot("BK-1", "A1", 4);
        var second = new StockLot("BK-1", "A2");
        var historical = first.snapshot();
        second.add(2);
        boolean moved = first.take(3);
        System.out.println("accepted=" + moved + " old=" + historical.quantity()
                + " first=" + first.snapshot().quantity() + " second=" + second.snapshot().quantity());
    }
}
