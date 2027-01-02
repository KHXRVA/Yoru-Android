// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_bots_RequestedButton extends TLObject {
    public static final int constructor = 0xf13bbcd7;

    public String webapp_req_id;

    public static TLGen_bots_RequestedButton TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_bots_RequestedButton result = TLGen_bots_RequestedButton.constructor != constructor ? null : new TLGen_bots_RequestedButton();
        return TLdeserialize("bots.requestedButton", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "bots.requestedButton";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        webapp_req_id = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(webapp_req_id);
    }
}
