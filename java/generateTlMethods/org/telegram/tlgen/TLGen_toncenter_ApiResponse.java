// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_toncenter_ApiResponse extends TLObject {
    public static final int constructor = 0xac8dfe19;

    public TLGen_DataJSON response;

    public static TLGen_toncenter_ApiResponse TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_toncenter_ApiResponse result = TLGen_toncenter_ApiResponse.constructor != constructor ? null : new TLGen_toncenter_ApiResponse();
        return TLdeserialize("toncenter.apiResponse", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "toncenter.apiResponse";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        response = TLGen_DataJSON.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        response.serializeToStream(stream);
    }
}
