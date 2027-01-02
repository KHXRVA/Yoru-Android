// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_SendMessageAction extends TLObject {
    public static TLGen_SendMessageAction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("SendMessageAction", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_SendMessageAction fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_SendMessageAction_sendMessageCancelAction.constructor:
                return new TLGen_SendMessageAction_sendMessageCancelAction();
            case TLGen_SendMessageAction_sendMessageChooseContactAction.constructor:
                return new TLGen_SendMessageAction_sendMessageChooseContactAction();
            case TLGen_SendMessageAction_sendMessageChooseStickerAction.constructor:
                return new TLGen_SendMessageAction_sendMessageChooseStickerAction();
            case TLGen_SendMessageAction_sendMessageEmojiInteraction.constructor:
                return new TLGen_SendMessageAction_sendMessageEmojiInteraction();
            case TLGen_SendMessageAction_sendMessageEmojiInteractionSeen.constructor:
                return new TLGen_SendMessageAction_sendMessageEmojiInteractionSeen();
            case TLGen_SendMessageAction_sendMessageGamePlayAction.constructor:
                return new TLGen_SendMessageAction_sendMessageGamePlayAction();
            case TLGen_SendMessageAction_sendMessageGeoLocationAction.constructor:
                return new TLGen_SendMessageAction_sendMessageGeoLocationAction();
            case TLGen_SendMessageAction_sendMessageHistoryImportAction.constructor:
                return new TLGen_SendMessageAction_sendMessageHistoryImportAction();
            case TLGen_SendMessageAction_sendMessageRecordAudioAction.constructor:
                return new TLGen_SendMessageAction_sendMessageRecordAudioAction();
            case TLGen_SendMessageAction_sendMessageRecordRoundAction.constructor:
                return new TLGen_SendMessageAction_sendMessageRecordRoundAction();
            case TLGen_SendMessageAction_sendMessageRecordVideoAction.constructor:
                return new TLGen_SendMessageAction_sendMessageRecordVideoAction();
            case TLGen_SendMessageAction_sendMessageRichMessageDraftAction.constructor:
                return new TLGen_SendMessageAction_sendMessageRichMessageDraftAction();
            case TLGen_SendMessageAction_sendMessageStopDraftAction.constructor:
                return new TLGen_SendMessageAction_sendMessageStopDraftAction();
            case TLGen_SendMessageAction_sendMessageTextDraftAction.constructor:
                return new TLGen_SendMessageAction_sendMessageTextDraftAction();
            case TLGen_SendMessageAction_sendMessageTypingAction.constructor:
                return new TLGen_SendMessageAction_sendMessageTypingAction();
            case TLGen_SendMessageAction_sendMessageUploadAudioAction.constructor:
                return new TLGen_SendMessageAction_sendMessageUploadAudioAction();
            case TLRPC.TL_sendMessageUploadAudioAction_old.constructor:
                return new TLRPC.TL_sendMessageUploadAudioAction_old();
            case TLGen_SendMessageAction_sendMessageUploadDocumentAction.constructor:
                return new TLGen_SendMessageAction_sendMessageUploadDocumentAction();
            case TLRPC.TL_sendMessageUploadDocumentAction_old.constructor:
                return new TLRPC.TL_sendMessageUploadDocumentAction_old();
            case TLGen_SendMessageAction_sendMessageUploadPhotoAction.constructor:
                return new TLGen_SendMessageAction_sendMessageUploadPhotoAction();
            case TLRPC.TL_sendMessageUploadPhotoAction_old.constructor:
                return new TLRPC.TL_sendMessageUploadPhotoAction_old();
            case TLGen_SendMessageAction_sendMessageUploadRoundAction.constructor:
                return new TLGen_SendMessageAction_sendMessageUploadRoundAction();
            case TLRPC.TL_sendMessageUploadRoundAction_layer66.constructor:
                return new TLRPC.TL_sendMessageUploadRoundAction_layer66();
            case TLGen_SendMessageAction_sendMessageUploadVideoAction.constructor:
                return new TLGen_SendMessageAction_sendMessageUploadVideoAction();
            case TLRPC.TL_sendMessageUploadVideoAction_old.constructor:
                return new TLRPC.TL_sendMessageUploadVideoAction_old();
            case TLGen_SendMessageAction_speakingInGroupCallAction.constructor:
                return new TLGen_SendMessageAction_speakingInGroupCallAction();
        }
        return null;
    }
}
