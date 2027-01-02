// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

public final class TLGen_MessageAction_messageActionGameScore extends TLGen_MessageAction {
    public static final int constructor = 0x92a72876;

    public long game_id;

    @Override
    public String getName() {
        return "messageActionGameScore";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        game_id = stream.readInt64(exception);
        score = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt64(game_id);
        stream.writeInt32(score);
    }
}
