// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_BotInlineResult extends TLObject {
    public String id;
    public String type;
    public TLRPC.Photo photo;
    public TLRPC.Document document;
    public String title;
    public String description;
    public String url;
    public TLGen_WebDocument thumb;
    public TLGen_WebDocument content;
    public TLGen_BotInlineMessage send_message;
    public long query_id;
    public boolean transcribed;
    public ArrayList<TLGen_TranscriptionTimestamp> transcription_timestamps;

    public static TLGen_BotInlineResult TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("BotInlineResult", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_BotInlineResult fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_BotInlineResult_botInlineMediaResult.constructor:
                return new TLGen_BotInlineResult_botInlineMediaResult();
            case TLGen_BotInlineResult_botInlineMediaResult_layer238.constructor:
                return new TLGen_BotInlineResult_botInlineMediaResult_layer238();
            case TLGen_BotInlineResult_botInlineResult.constructor:
                return new TLGen_BotInlineResult_botInlineResult();
        }
        return null;
    }
}
