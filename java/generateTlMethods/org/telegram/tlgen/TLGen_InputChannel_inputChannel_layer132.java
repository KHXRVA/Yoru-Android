// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;

final class TLGen_InputChannel_inputChannel_layer132 extends TLGen_InputChannel_inputChannel {
    public static final int constructor = 0xafeb712e;

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        channel_id = stream.readInt32(exception);
        access_hash = stream.readInt64(exception);
    }
}
