// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_StickerSetInstallResult_stickerSetInstallResultArchive extends TLGen_messages_StickerSetInstallResult {
    public static final int constructor = 0x35e410a8;

    public ArrayList<TLGen_StickerSetCovered> sets = new ArrayList<>();

    @Override
    public String getName() {
        return "messages.stickerSetInstallResultArchive";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        sets = Vector.deserialize(stream, TLGen_StickerSetCovered::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, sets);
    }
}
