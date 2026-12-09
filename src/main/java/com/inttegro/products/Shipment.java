package com.inttegro.products;

public class Shipment {
    public ShipmentType type;
    public Delivery delivery;
    public Download download;
    public Render render;
    public Service service;
    public Stream stream;

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Shipment shipment = new Shipment();
        public Builder type(ShipmentType type) { shipment.type = type; return this; }
        public Builder delivery(Delivery delivery) { shipment.delivery = delivery; return this; }
        public Builder download(Download download) { shipment.download = download; return this; }
        public Builder render(Render render) { shipment.render = render; return this; }
        public Builder service(Service service) { shipment.service = service; return this; }
        public Builder stream(Stream stream) { shipment.stream = stream; return this; }
        public Shipment build() { return shipment; }
    }
}
