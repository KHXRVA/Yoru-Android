// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

public final class TLGen_account_SavedRingtone_savedRingtoneConverted extends TLGen_account_SavedRingtone {
    public static final int constructor = 0x1f307eb7;

    public TLRPC.Document document;

    @Override
    public String getName() {
        return "account.savedRingtoneConverted";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        document = TLRPC.Document.TLdeserialize(stream, stream.readInt32(exception), exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        document.serializeToStream(stream);
    }
}
