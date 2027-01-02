// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

public abstract class TLGen_MediaArea extends TLObject {
    public TLGen_MediaAreaCoordinates coordinates;
    public TLRPC.Reaction reaction;
    public boolean dark;
    public boolean flipped;

    public static TLGen_MediaArea TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MediaArea", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MediaArea fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MediaArea_inputMediaAreaChannelPost.constructor:
                return new TLGen_MediaArea_inputMediaAreaChannelPost();
            case TL_stories.TL_mediaAreaWeather2.constructor:
                return new TL_stories.TL_mediaAreaWeather2();
            case TL_stories.TL_mediaAreaWeatherOld.constructor:
                return new TL_stories.TL_mediaAreaWeatherOld();
            case TLGen_MediaArea_inputMediaAreaVenue.constructor:
                return new TLGen_MediaArea_inputMediaAreaVenue();
            case TLGen_MediaArea_mediaAreaChannelPost.constructor:
                return new TLGen_MediaArea_mediaAreaChannelPost();
            case TLGen_MediaArea_mediaAreaGeoPoint.constructor:
                return new TLGen_MediaArea_mediaAreaGeoPoint();
            case TLGen_MediaArea_mediaAreaGeoPoint_layer181.constructor:
                return new TLGen_MediaArea_mediaAreaGeoPoint_layer181();
            case TLGen_MediaArea_mediaAreaStarGift.constructor:
                return new TLGen_MediaArea_mediaAreaStarGift();
            case TLGen_MediaArea_mediaAreaSuggestedReaction.constructor:
                return new TLGen_MediaArea_mediaAreaSuggestedReaction();
            case TLGen_MediaArea_mediaAreaUrl.constructor:
                return new TLGen_MediaArea_mediaAreaUrl();
            case TLGen_MediaArea_mediaAreaVenue.constructor:
                return new TLGen_MediaArea_mediaAreaVenue();
            case TLGen_MediaArea_mediaAreaWeather.constructor:
                return new TLGen_MediaArea_mediaAreaWeather();
        }
        return null;
    }
}
