// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_InlineBotSwitchPM extends TLObject {
    public static final int constructor = 0x3c20629f;

    public String text;
    public String start_param;

    public static TLGen_InlineBotSwitchPM TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_InlineBotSwitchPM result = TLGen_InlineBotSwitchPM.constructor != constructor ? null : new TLGen_InlineBotSwitchPM();
        return TLdeserialize("inlineBotSwitchPM", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "inlineBotSwitchPM";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        text = stream.readString(exception);
        start_param = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(text);
        stream.writeString(start_param);
    }
}
