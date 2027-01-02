// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_OnrampProviderInfo extends TLObject {
    public static final int constructor = 0xdc27582;

    private int flags;
    public boolean supports_base_currencies;
    public boolean supports_limits;
    public boolean supports_quote;
    public String id;
    public String name;
    public ArrayList<String> crypto_currencies = new ArrayList<>();

    public static TLGen_OnrampProviderInfo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_OnrampProviderInfo result = TLGen_OnrampProviderInfo.constructor != constructor ? null : new TLGen_OnrampProviderInfo();
        return TLdeserialize("onrampProviderInfo", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "onrampProviderInfo";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        supports_base_currencies = hasFlag(flags, FLAG_0);
        supports_limits = hasFlag(flags, FLAG_1);
        supports_quote = hasFlag(flags, FLAG_2);
        id = stream.readString(exception);
        name = stream.readString(exception);
        crypto_currencies = Vector.deserializeString(stream, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, supports_base_currencies);
        flags = setFlag(flags, FLAG_1, supports_limits);
        flags = setFlag(flags, FLAG_2, supports_quote);
        stream.writeInt32(flags);
        stream.writeString(id);
        stream.writeString(name);
        Vector.serializeString(stream, crypto_currencies);
    }
}
