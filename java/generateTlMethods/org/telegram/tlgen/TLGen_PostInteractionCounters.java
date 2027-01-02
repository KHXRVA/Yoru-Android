// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_PostInteractionCounters extends TLObject {
    public static TLGen_PostInteractionCounters TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("PostInteractionCounters", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_PostInteractionCounters fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_PostInteractionCounters_postInteractionCountersMessage.constructor:
                return new TLGen_PostInteractionCounters_postInteractionCountersMessage();
            case TLGen_PostInteractionCounters_postInteractionCountersStory.constructor:
                return new TLGen_PostInteractionCounters_postInteractionCountersStory();
        }
        return null;
    }
}
