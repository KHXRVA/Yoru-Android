// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;

public final class TLMethod_account_updateConnectedBot extends TLMethod<TLGen_Updates> {
    public static final int constructor = 0x66a08c7e;

    private int flags;
    public boolean deleted;
    public TL_account.TL_businessBotRights rights;
    public TLGen_InputUser bot;
    public TLGen_InputBusinessBotRecipients recipients;

    @Override
    public String getName() {
        return "account.updateConnectedBot";
    }

    @Override
    public TLGen_Updates deserializeResponseT(InputSerializedData stream, int constructor, boolean exception) {
        return TLGen_Updates.TLdeserialize(stream, constructor, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_1, deleted);
        flags = setFlag(flags, FLAG_0, rights != null);
        stream.writeInt32(flags);
        if (hasFlag(flags, FLAG_0)) {
            rights.serializeToStream(stream);
        }
        bot.serializeToStream(stream);
        recipients.serializeToStream(stream);
    }
}
