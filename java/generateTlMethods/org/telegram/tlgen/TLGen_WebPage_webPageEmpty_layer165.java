// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_WebPage_webPageEmpty_layer165 extends TLGen_WebPage_webPageEmpty {
    public static final int constructor = 0xeb1477e8;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
    }
}
