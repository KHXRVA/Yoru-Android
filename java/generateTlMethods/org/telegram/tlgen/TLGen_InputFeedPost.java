// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_InputFeedPost extends TLObject {
    public static TLGen_InputFeedPost TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("InputFeedPost", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_InputFeedPost fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_InputFeedPost_inputFeedPost.constructor:
                return new TLGen_InputFeedPost_inputFeedPost();
            case TLGen_InputFeedPost_inputFeedPostText.constructor:
                return new TLGen_InputFeedPost_inputFeedPostText();
        }
        return null;
    }
}
