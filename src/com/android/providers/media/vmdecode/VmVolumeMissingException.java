/* Copyright (C) 2026 DiamaneOS */
package com.android.providers.media.vmdecode;

import java.io.FileNotFoundException;

/** The media row's volume is not attached, so MediaProvider refused the row lookup. */
public final class VmVolumeMissingException extends FileNotFoundException {
    final String volume;
    VmVolumeMissingException(String volume, IllegalArgumentException refused) {
        super(refused.getMessage());
        this.volume = volume;
        initCause(refused);
    }
}
