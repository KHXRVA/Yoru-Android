// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_BankCardOpenUrl extends TLObject {
    public static final int constructor = 0xf568028a;

    public String url;
    public String name;

    public static TLGen_BankCardOpenUrl TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_BankCardOpenUrl result = TLGen_BankCardOpenUrl.constructor != constructor ? null : new TLGen_BankCardOpenUrl();
        return TLdeserialize("bankCardOpenUrl", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "bankCardOpenUrl";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        url = stream.readString(exception);
        name = stream.readString(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeString(url);
        stream.writeString(name);
    }
}
