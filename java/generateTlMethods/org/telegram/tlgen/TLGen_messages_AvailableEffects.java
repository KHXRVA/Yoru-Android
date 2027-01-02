// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_messages_AvailableEffects extends TLObject {
    public ArrayList<TLGen_AvailableEffect> effects = new ArrayList<>();
    public ArrayList<TLRPC.Document> documents = new ArrayList<>();

    public static TLGen_messages_AvailableEffects TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("messages.AvailableEffects", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_messages_AvailableEffects fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_messages_AvailableEffects_availableEffects.constructor:
                return new TLGen_messages_AvailableEffects_availableEffects();
            case TLGen_messages_AvailableEffects_availableEffectsNotModified.constructor:
                return new TLGen_messages_AvailableEffects_availableEffectsNotModified();
        }
        return null;
    }
}
