// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

public final class TLGen_HighScore extends TLObject {
    public static final int constructor = 0x73a379eb;

    public int pos;
    public long user_id;
    public int score;

    public static TLGen_HighScore TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_HighScore result = TLGen_HighScore.constructor != constructor ? null : new TLGen_HighScore();
        return TLdeserialize("highScore", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "highScore";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        pos = stream.readInt32(exception);
        user_id = stream.readInt64(exception);
        score = stream.readInt32(exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        stream.writeInt32(pos);
        stream.writeInt64(user_id);
        stream.writeInt32(score);
    }
}
