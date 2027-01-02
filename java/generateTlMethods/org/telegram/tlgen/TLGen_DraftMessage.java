// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_DraftMessage extends TLObject {
    public int flags;
    public boolean no_webpage;
    public TLGen_InputReplyTo reply_to;
    public String message;
    public ArrayList<TLRPC.MessageEntity> entities = new ArrayList<>();
    public TLGen_SuggestedPost suggested_post;
    public int date;
    public long effect;
    public TLGen_RichMessage rich_message;
    public TLGen_InputAiComposeStyle ai_style;

    public static TLGen_DraftMessage TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("DraftMessage", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_DraftMessage fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_DraftMessage_draftMessage.constructor:
                return new TLGen_DraftMessage_draftMessage();
            case TLGen_DraftMessage_draftMessage_layer233.constructor:
                return new TLGen_DraftMessage_draftMessage_layer233();
            case TLGen_DraftMessage_draftMessage_layer226.constructor:
                return new TLGen_DraftMessage_draftMessage_layer226();
            case TLGen_DraftMessage_draftMessage_layer205.constructor:
                return new TLGen_DraftMessage_draftMessage_layer205();
            case TLGen_DraftMessage_draftMessage_layer181.constructor:
                return new TLGen_DraftMessage_draftMessage_layer181();
            case TLRPC.TL_draftMessage_layer165.constructor:
                return new TLRPC.TL_draftMessage_layer165();
            case TLGen_DraftMessage_draftMessageEmpty.constructor:
                return new TLGen_DraftMessage_draftMessageEmpty();
            case TLGen_DraftMessage_draftMessageEmpty_layer233.constructor:
                return new TLGen_DraftMessage_draftMessageEmpty_layer233();
            case TLGen_DraftMessage_draftMessageEmpty_layer81.constructor:
                return new TLGen_DraftMessage_draftMessageEmpty_layer81();
        }
        return null;
    }
}
