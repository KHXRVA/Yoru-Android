// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputChannel extends TLObject {
    public long channel_id;
    public long access_hash;

    public static TLGen_InputChannel TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputChannel", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputChannel fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputChannel_inputChannel.constructor:
                return new TLGen_InputChannel_inputChannel();
            case TLGen_InputChannel_inputChannel_layer132.constructor:
                return new TLGen_InputChannel_inputChannel_layer132();
            case TLGen_InputChannel_inputChannelEmpty.constructor:
                return new TLGen_InputChannel_inputChannelEmpty();
            case TLGen_InputChannel_inputChannelFromMessage.constructor:
                return new TLGen_InputChannel_inputChannelFromMessage();
            case TLGen_InputChannel_inputChannelFromMessage_layer132.constructor:
                return new TLGen_InputChannel_inputChannelFromMessage_layer132();
        }
        return null;
    }
}
