// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

public abstract class TLGen_ChannelAdminLogEventAction extends TLObject {
    public static TLGen_ChannelAdminLogEventAction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("ChannelAdminLogEventAction", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_ChannelAdminLogEventAction fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeAbout.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeAbout();
            case TLRPC.TL_channelAdminLogEventActionChangeTheme.constructor:
                return new TLRPC.TL_channelAdminLogEventActionChangeTheme();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeAvailableReactions.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeAvailableReactions();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStatus.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStatus();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStickerSet.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeEmojiStickerSet();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeHistoryTTL.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeHistoryTTL();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeLinkedChat.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeLinkedChat();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeLocation.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeLocation();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangePeerColor.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangePeerColor();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangePhoto.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangePhoto();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeProfilePeerColor.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeProfilePeerColor();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeStickerSet.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeStickerSet();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeTitle.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeTitle();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsername.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsername();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsernames.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeUsernames();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeWallpaper.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeWallpaper();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionCreateTopic.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionCreateTopic();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDefaultBannedRights.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDefaultBannedRights();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteMessage.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteMessage();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteTopic.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDeleteTopic();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDiscardGroupCall.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionDiscardGroupCall();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditMessage.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditMessage();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditTopic.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionEditTopic();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteDelete.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteDelete();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteEdit.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteEdit();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteRevoke.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionExportedInviteRevoke();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantEditRank.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantEditRank();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantInvite.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantInvite();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoin.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoin();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByInvite.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByInvite();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByRequest.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantJoinByRequest();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantLeave.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantLeave();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantMute.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantMute();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantSubExtend.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantSubExtend();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantToggleAdmin.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantToggleAdmin();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantToggleBan.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantToggleBan();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantUnmute.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantUnmute();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantVolume.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionParticipantVolume();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionPinTopic.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionPinTopic();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionSendMessage.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionSendMessage();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionStartGroupCall.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionStartGroupCall();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionStopPoll.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionStopPoll();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleAntiSpam.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleAntiSpam();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleAutotranslation.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleAutotranslation();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleForum.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleForum();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleGroupCallSetting.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleGroupCallSetting();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleInvites.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleInvites();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleNoForwards.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleNoForwards();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionTogglePreHistoryHidden.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionTogglePreHistoryHidden();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSignatureProfiles.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSignatureProfiles();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSignatures.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSignatures();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSlowMode.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionToggleSlowMode();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionUpdatePinned.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionUpdatePinned();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeBackgroundEmoji_layer167.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeBackgroundEmoji_layer167();
            case TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeColor_layer167.constructor:
                return new TLGen_ChannelAdminLogEventAction_channelAdminLogEventActionChangeColor_layer167();
        }
        return null;
    }
}
