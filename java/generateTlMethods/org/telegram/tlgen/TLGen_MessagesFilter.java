// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_MessagesFilter extends TLObject {
    public static TLGen_MessagesFilter TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessagesFilter", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessagesFilter fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessagesFilter_inputMessagesFilterChatPhotos.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterChatPhotos();
            case TLRPC.TL_inputMessagesFilterPhotoVideoDocuments.constructor:
                return new TLRPC.TL_inputMessagesFilterPhotoVideoDocuments();
            case TLGen_MessagesFilter_inputMessagesFilterContacts.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterContacts();
            case TLGen_MessagesFilter_inputMessagesFilterDocument.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterDocument();
            case TLGen_MessagesFilter_inputMessagesFilterEmpty.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterEmpty();
            case TLGen_MessagesFilter_inputMessagesFilterGeo.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterGeo();
            case TLGen_MessagesFilter_inputMessagesFilterGif.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterGif();
            case TLGen_MessagesFilter_inputMessagesFilterMusic.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterMusic();
            case TLGen_MessagesFilter_inputMessagesFilterMyMentions.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterMyMentions();
            case TLGen_MessagesFilter_inputMessagesFilterPhoneCalls.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterPhoneCalls();
            case TLGen_MessagesFilter_inputMessagesFilterPhotoVideo.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterPhotoVideo();
            case TLGen_MessagesFilter_inputMessagesFilterPhotos.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterPhotos();
            case TLGen_MessagesFilter_inputMessagesFilterPinned.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterPinned();
            case TLGen_MessagesFilter_inputMessagesFilterPoll.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterPoll();
            case TLGen_MessagesFilter_inputMessagesFilterRoundVideo.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterRoundVideo();
            case TLGen_MessagesFilter_inputMessagesFilterRoundVoice.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterRoundVoice();
            case TLGen_MessagesFilter_inputMessagesFilterUrl.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterUrl();
            case TLGen_MessagesFilter_inputMessagesFilterVideo.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterVideo();
            case TLGen_MessagesFilter_inputMessagesFilterVoice.constructor:
                return new TLGen_MessagesFilter_inputMessagesFilterVoice();
        }
        return null;
    }
}
