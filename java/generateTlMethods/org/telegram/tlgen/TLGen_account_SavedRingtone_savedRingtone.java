// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_account_SavedRingtone_savedRingtone extends TLGen_account_SavedRingtone {
    public static final int constructor = 0xb7263f6d;

    @Override
    public String getName() {
        return "account.savedRingtone";
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
    }
}
