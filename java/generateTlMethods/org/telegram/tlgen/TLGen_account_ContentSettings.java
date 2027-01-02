// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_account_ContentSettings extends TLObject {
    public static final int constructor = 0x57e28221;

    private int flags;
    public boolean sensitive_enabled;
    public boolean sensitive_can_change;

    public static TLGen_account_ContentSettings TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_account_ContentSettings result = TLGen_account_ContentSettings.constructor != constructor ? null : new TLGen_account_ContentSettings();
        return TLdeserialize("account.contentSettings", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "account.contentSettings";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        sensitive_enabled = hasFlag(flags, FLAG_0);
        sensitive_can_change = hasFlag(flags, FLAG_1);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, sensitive_enabled);
        flags = setFlag(flags, FLAG_1, sensitive_can_change);
        stream.writeInt32(flags);
    }
}
