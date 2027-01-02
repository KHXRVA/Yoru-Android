// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PublicForward extends TLObject {
    public static TLGen_PublicForward TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PublicForward", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PublicForward fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PublicForward_publicForwardMessage.constructor:
                return new TLGen_PublicForward_publicForwardMessage();
            case TLGen_PublicForward_publicForwardStory.constructor:
                return new TLGen_PublicForward_publicForwardStory();
        }
        return null;
    }
}
