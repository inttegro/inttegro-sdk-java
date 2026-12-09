package com.inttegro.orders;

import java.util.function.Consumer;

public class LineItem {
    public LineItemType type;
    public ProductLineItem product;
    public FeeLineItem fee;
    public ShippingLineItem shipping;
    public DiscountLineItem discount;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final LineItem item = new LineItem();
        public Builder type(LineItemType type) { item.type = type; return this; }
        public Builder product(ProductLineItem product) { item.product = product; return this; }
        public Builder fee(FeeLineItem fee) { item.fee = fee; return this; }
        public Builder shipping(ShippingLineItem shipping) { item.shipping = shipping; return this; }
        public Builder discount(DiscountLineItem discount) { item.discount = discount; return this; }
        public LineItem build() { return item; }
    }

    public static LineItem product(ProductLineItem product) {
        LineItem li = new LineItem();
        li.type = LineItemType.PRODUCT;
        li.product = product;
        return li;
    }

    public static LineItem product(Consumer<ProductLineItem.Builder> fn) {
        ProductLineItem.Builder b = new ProductLineItem.Builder();
        fn.accept(b);
        return product(b.build());
    }

    public static LineItem fee(FeeLineItem fee) {
        LineItem li = new LineItem();
        li.type = LineItemType.FEE;
        li.fee = fee;
        return li;
    }

    public static LineItem fee(Consumer<FeeLineItem> fn) {
        FeeLineItem f = new FeeLineItem();
        fn.accept(f);
        return fee(f);
    }

    public static LineItem shipping(ShippingLineItem shipping) {
        LineItem li = new LineItem();
        li.type = LineItemType.SHIPPING;
        li.shipping = shipping;
        return li;
    }

    public static LineItem shipping(Consumer<ShippingLineItem> fn) {
        ShippingLineItem s = new ShippingLineItem();
        fn.accept(s);
        return shipping(s);
    }
}
