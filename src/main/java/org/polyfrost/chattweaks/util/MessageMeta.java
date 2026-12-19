package org.polyfrost.chattweaks.util;

public interface MessageMeta {
    default int chattweaks$getStampWidth() {
        throw new UnsupportedOperationException("Implemented by MutableComponentMixin");
    }

    default void chattweaks$setStampWidth(int width) {
        throw new UnsupportedOperationException("Implemented by MutableComponentMixin");
    }
}
