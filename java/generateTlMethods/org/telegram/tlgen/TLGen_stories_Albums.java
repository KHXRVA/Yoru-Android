// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_stories_Albums extends TLObject {
    public static TLGen_stories_Albums TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("stories.Albums", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_stories_Albums fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_stories_Albums_albums.constructor:
                return new TLGen_stories_Albums_albums();
            case TLGen_stories_Albums_albumsNotModified.constructor:
                return new TLGen_stories_Albums_albumsNotModified();
        }
        return null;
    }
}
