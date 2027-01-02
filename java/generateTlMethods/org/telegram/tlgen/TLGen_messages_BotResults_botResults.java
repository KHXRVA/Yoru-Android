// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.Vector;

public class TLGen_messages_BotResults_botResults extends TLGen_messages_BotResults {
    public static final int constructor = 0xe021f2f6;

    @Override
    public String getName() {
        return "messages.botResults";
    }

    @Override
    public void readParams(InputSerializedData stream, boolean exception) {
        flags = stream.readInt32(exception);
        gallery = hasFlag(flags, FLAG_0);
        query_id = stream.readInt64(exception);
        if (hasFlag(flags, FLAG_1)) {
            next_offset = stream.readString(exception);
        }
        if (hasFlag(flags, FLAG_2)) {
            switch_pm = TLGen_InlineBotSwitchPM.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        if (hasFlag(flags, FLAG_3)) {
            switch_webview = TLGen_InlineBotWebView.TLdeserialize(stream, stream.readInt32(exception), exception);
        }
        results = Vector.deserialize(stream, TLGen_BotInlineResult::TLdeserialize, exception);
        cache_time = stream.readInt32(exception);
        users = Vector.deserialize(stream, TLGen_User::TLdeserialize, exception);
    }

    @Override
    public void serializeToStream(OutputSerializedData stream) {
        stream.writeInt32(constructor);
        flags = setFlag(flags, FLAG_0, gallery);
        stream.writeInt32(flags);
        stream.writeInt64(query_id);
        if (hasFlag(flags, FLAG_1)) {
            stream.writeString(next_offset);
        }
        if (hasFlag(flags, FLAG_2)) {
            switch_pm.serializeToStream(stream);
        }
        if (hasFlag(flags, FLAG_3)) {
            switch_webview.serializeToStream(stream);
        }
        Vector.serialize(stream, results);
        stream.writeInt32(cache_time);
        Vector.serialize(stream, users);
    }
}
