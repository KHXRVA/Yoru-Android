// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

import java.util.ArrayList;

public final class TLGen_messages_HighScores extends TLObject {
    public static final int constructor = 0x9a3bfd99;

    public ArrayList<TLGen_HighScore> scores = new ArrayList<>();
    public ArrayList<TLGen_User> users = new ArrayList<>();

    public static TLGen_messages_HighScores TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        final TLGen_messages_HighScores result = TLGen_messages_HighScores.constructor != constructor ? null : new TLGen_messages_HighScores();
        return TLdeserialize("messages.highScores", result, stream, constructor, exception);
    }

    @Override
    public String getName() {
        return "messages.highScores";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        scores = Vector.deserialize(stream, TLGen_HighScore::TLdeserialize, exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        Vector.serialize(stream, scores);
        Vector.serialize(stream, users);
    }
}
