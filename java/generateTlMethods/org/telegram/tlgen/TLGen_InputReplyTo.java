// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

import java.util.ArrayList;

public abstract class TLGen_InputReplyTo extends TLObject {
    public int flags;
    public int reply_to_msg_id;
    public TLGen_InputPeer reply_to_peer_id;
    public String quote_text;
    public ArrayList<TLRPC.MessageEntity> quote_entities = new ArrayList<>();
    public int quote_offset;
    public TLGen_InputPeer peer;
    public TLGen_InputPeer monoforum_peer_id;
    public int story_id;
    public ArrayList<TL_iv.RichText> quote_rich;

    public static TLGen_InputReplyTo TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputReplyTo", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputReplyTo fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputReplyTo_inputReplyToEphemeralMessage.constructor:
                return new TLGen_InputReplyTo_inputReplyToEphemeralMessage();
            case TLGen_InputReplyTo_inputReplyToMessage.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage();
            case TLGen_InputReplyTo_inputReplyToMessage_layer231.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage_layer231();
            case TLGen_InputReplyTo_inputReplyToMessage_layer223.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage_layer223();
            case TLGen_InputReplyTo_inputReplyToMessage_layer207.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage_layer207();
            case TLGen_InputReplyTo_inputReplyToMessage_layer203.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage_layer203();
            case TLGen_InputReplyTo_inputReplyToMessage_layer166.constructor:
                return new TLGen_InputReplyTo_inputReplyToMessage_layer166();
            case TLGen_InputReplyTo_inputReplyToMonoForum.constructor:
                return new TLGen_InputReplyTo_inputReplyToMonoForum();
            case TLGen_InputReplyTo_inputReplyToStory.constructor:
                return new TLGen_InputReplyTo_inputReplyToStory();
            case TLRPC.TL_inputReplyToStory_layer173.constructor:
                return new TLRPC.TL_inputReplyToStory_layer173();
        }
        return null;
    }
}
