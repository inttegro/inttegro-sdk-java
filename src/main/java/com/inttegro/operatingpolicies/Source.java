package com.inttegro.operatingpolicies;

public record Source(Type type, String id, Long version) {
    public enum Type { inline, template }
}
