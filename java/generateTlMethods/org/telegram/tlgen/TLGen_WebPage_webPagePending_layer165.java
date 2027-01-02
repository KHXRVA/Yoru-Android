// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_WebPage_webPagePending_layer165 extends TLGen_WebPage_webPagePending {
    public static final int constructor = 0xc586da1c;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        id = stream.readInt64(exception);
        date = stream.readInt32(exception);
    }
}
