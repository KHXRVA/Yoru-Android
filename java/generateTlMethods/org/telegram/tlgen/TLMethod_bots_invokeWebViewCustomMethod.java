// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

public final class TLMethod_bots_invokeWebViewCustomMethod extends TLMethod<TLGen_DataJSON> {
    public static final int constructor = 0x87fc5e7;

    public TLGen_InputUser bot;
    public String custom_method;
    public TLGen_DataJSON params;

    @Override
    public String getName() {
        return "bots.invokeWebViewCustomMethod";
    }

    @Override
    public TLGen_DataJSON deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_DataJSON.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        bot.serializeToStream(stream);
        stream.writeString(custom_method);
        params.serializeToStream(stream);
    }
}
