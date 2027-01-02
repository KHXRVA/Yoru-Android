// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

public abstract class TLGen_Update extends TLObject {
    public static TLGen_Update TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("Update", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_Update fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_Update_updateAgentSettings.constructor:
                return new TLGen_Update_updateAgentSettings();
            case TLGen_Update_updateAiComposeTones.constructor:
                return new TLGen_Update_updateAiComposeTones();
            case TLGen_Update_updateAttachMenuBots.constructor:
                return new TLGen_Update_updateAttachMenuBots();
            case TLGen_Update_updateBotCommands.constructor:
                return new TLGen_Update_updateBotCommands();
            case TLGen_Update_updateBotMenuButton.constructor:
                return new TLGen_Update_updateBotMenuButton();
            case TLGen_Update_updateBotProfileWidget.constructor:
                return new TLGen_Update_updateBotProfileWidget();
            case TLGen_Update_updateBotProfileWidgetData.constructor:
                return new TLGen_Update_updateBotProfileWidgetData();
            case TLGen_Update_updateBotProfileWidgetQuery.constructor:
                return new TLGen_Update_updateBotProfileWidgetQuery();
            case TLGen_Update_updateBotPurchasedPaidMedia.constructor:
                return new TLGen_Update_updateBotPurchasedPaidMedia();
            case TLGen_Update_updateBotWidgetCopyQuery.constructor:
                return new TLGen_Update_updateBotWidgetCopyQuery();
            case TLGen_Update_updateBotWidgetQuery.constructor:
                return new TLGen_Update_updateBotWidgetQuery();
            case TLGen_Update_updateChannel.constructor:
                return new TLGen_Update_updateChannel();
            case TLGen_Update_updateChannelAvailableMessages.constructor:
                return new TLGen_Update_updateChannelAvailableMessages();
            case TLGen_Update_updateChannelMessageForwards.constructor:
                return new TLGen_Update_updateChannelMessageForwards();
            case TLGen_Update_updateChannelMessageViews.constructor:
                return new TLGen_Update_updateChannelMessageViews();
            case TLGen_Update_updateChannelParticipant.constructor:
                return new TLGen_Update_updateChannelParticipant();
            case TLGen_Update_updateChannelReadMessagesContents.constructor:
                return new TLGen_Update_updateChannelReadMessagesContents();
            case TLGen_Update_updateChannelTooLong.constructor:
                return new TLGen_Update_updateChannelTooLong();
            case TLGen_Update_updateChannelUserTyping.constructor:
                return new TLGen_Update_updateChannelUserTyping();
            case TLGen_Update_updateChannelViewForumAsMessages.constructor:
                return new TLGen_Update_updateChannelViewForumAsMessages();
            case TLGen_Update_updateChannelWebPage.constructor:
                return new TLGen_Update_updateChannelWebPage();
            case TLGen_Update_updateChat.constructor:
                return new TLGen_Update_updateChat();
            case TLGen_Update_updateChatDefaultBannedRights.constructor:
                return new TLGen_Update_updateChatDefaultBannedRights();
            case TLGen_Update_updateChatParticipantAdd.constructor:
                return new TLGen_Update_updateChatParticipantAdd();
            case TLGen_Update_updateChatParticipantAdmin.constructor:
                return new TLGen_Update_updateChatParticipantAdmin();
            case TLGen_Update_updateChatParticipantDelete.constructor:
                return new TLGen_Update_updateChatParticipantDelete();
            case TLGen_Update_updateChatParticipantRank.constructor:
                return new TLGen_Update_updateChatParticipantRank();
            case TLGen_Update_updateChatParticipants.constructor:
                return new TLGen_Update_updateChatParticipants();
            case TLGen_Update_updateChatUserTyping.constructor:
                return new TLGen_Update_updateChatUserTyping();
            case TLGen_Update_updateConfig.constructor:
                return new TLGen_Update_updateConfig();
            case TLGen_Update_updateContactsReset.constructor:
                return new TLGen_Update_updateContactsReset();
            case TLGen_Update_updateDcOptions.constructor:
                return new TLGen_Update_updateDcOptions();
            case TLGen_Update_updateDeleteChannelMessages.constructor:
                return new TLGen_Update_updateDeleteChannelMessages();
            case TLGen_Update_updateDeleteEphemeralMessages.constructor:
                return new TLGen_Update_updateDeleteEphemeralMessages();
            case TLGen_Update_updateDeleteGroupCallMessages.constructor:
                return new TLGen_Update_updateDeleteGroupCallMessages();
            case TLGen_Update_updateDeleteMessages.constructor:
                return new TLGen_Update_updateDeleteMessages();
            case TLGen_Update_updateDeleteMessagesUpTo.constructor:
                return new TLGen_Update_updateDeleteMessagesUpTo();
            case TLGen_Update_updateDeleteQuickReply.constructor:
                return new TLGen_Update_updateDeleteQuickReply();
            case TLGen_Update_updateDeleteQuickReplyMessages.constructor:
                return new TLGen_Update_updateDeleteQuickReplyMessages();
            case TLGen_Update_updateDeleteScheduledMessages.constructor:
                return new TLGen_Update_updateDeleteScheduledMessages();
            case TLGen_Update_updateDialogFilter.constructor:
                return new TLGen_Update_updateDialogFilter();
            case TLGen_Update_updateDialogFilterOrder.constructor:
                return new TLGen_Update_updateDialogFilterOrder();
            case TLGen_Update_updateDialogFilters.constructor:
                return new TLGen_Update_updateDialogFilters();
            case TLGen_Update_updateDialogPinned.constructor:
                return new TLGen_Update_updateDialogPinned();
            case TLGen_Update_updateDialogUnreadMark.constructor:
                return new TLGen_Update_updateDialogUnreadMark();
            case TLGen_Update_updateDraftMessage.constructor:
                return new TLGen_Update_updateDraftMessage();
            case TLGen_Update_updateEditChannelMessage.constructor:
                return new TLGen_Update_updateEditChannelMessage();
            case TLGen_Update_updateEditEphemeralMessage.constructor:
                return new TLGen_Update_updateEditEphemeralMessage();
            case TLGen_Update_updateEditForumTopic.constructor:
                return new TLGen_Update_updateEditForumTopic();
            case TLGen_Update_updateEditMessage.constructor:
                return new TLGen_Update_updateEditMessage();
            case TLGen_Update_updateEmojiGameInfo.constructor:
                return new TLGen_Update_updateEmojiGameInfo();
            case TLGen_Update_updateEncryptedChatTyping.constructor:
                return new TLGen_Update_updateEncryptedChatTyping();
            case TLGen_Update_updateEncryptedMessagesRead.constructor:
                return new TLGen_Update_updateEncryptedMessagesRead();
            case TLGen_Update_updateEncryption.constructor:
                return new TLGen_Update_updateEncryption();
            case TLGen_Update_updateEphemeralBotCallbackQuery.constructor:
                return new TLGen_Update_updateEphemeralBotCallbackQuery();
            case TLGen_Update_updateFavedStickers.constructor:
                return new TLGen_Update_updateFavedStickers();
            case TLGen_Update_updateFolderPeers.constructor:
                return new TLGen_Update_updateFolderPeers();
            case TLGen_Update_updateForYouSettings.constructor:
                return new TLGen_Update_updateForYouSettings();
            case TLGen_Update_updateGeoLiveViewed.constructor:
                return new TLGen_Update_updateGeoLiveViewed();
            case TLGen_Update_updateGroupCall.constructor:
                return new TLGen_Update_updateGroupCall();
            case TLGen_Update_updateGroupCallChainBlocks.constructor:
                return new TLGen_Update_updateGroupCallChainBlocks();
            case TLGen_Update_updateGroupCallConnection.constructor:
                return new TLGen_Update_updateGroupCallConnection();
            case TLGen_Update_updateGroupCallEncryptedMessage.constructor:
                return new TLGen_Update_updateGroupCallEncryptedMessage();
            case TLGen_Update_updateGroupCallMessage.constructor:
                return new TLGen_Update_updateGroupCallMessage();
            case TLGen_Update_updateGroupCallParticipants.constructor:
                return new TLGen_Update_updateGroupCallParticipants();
            case TLGen_Update_updateInlineBotWidgetQuery.constructor:
                return new TLGen_Update_updateInlineBotWidgetQuery();
            case TLGen_Update_updateJoinChatWebViewDecision.constructor:
                return new TLGen_Update_updateJoinChatWebViewDecision();
            case TLGen_Update_updateLangPack.constructor:
                return new TLGen_Update_updateLangPack();
            case TLGen_Update_updateLangPackTooLong.constructor:
                return new TLGen_Update_updateLangPackTooLong();
            case TLGen_Update_updateLoginToken.constructor:
                return new TLGen_Update_updateLoginToken();
            case TLGen_Update_updateManagedBot.constructor:
                return new TLGen_Update_updateManagedBot();
            case TLGen_Update_updateMessageExtendedMedia.constructor:
                return new TLGen_Update_updateMessageExtendedMedia();
            case TLGen_Update_updateMessageID.constructor:
                return new TLGen_Update_updateMessageID();
            case TLGen_Update_updateMessagePoll.constructor:
                return new TLGen_Update_updateMessagePoll();
            case TLGen_Update_updateMessagePollVote.constructor:
                return new TLGen_Update_updateMessagePollVote();
            case TLGen_Update_updateMessageReactions.constructor:
                return new TLGen_Update_updateMessageReactions();
            case TLGen_Update_updateMessageWidgetData.constructor:
                return new TLGen_Update_updateMessageWidgetData();
            case TLGen_Update_updateMonoForumNoPaidException.constructor:
                return new TLGen_Update_updateMonoForumNoPaidException();
            case TLGen_Update_updateMoveStickerSetToTop.constructor:
                return new TLGen_Update_updateMoveStickerSetToTop();
            case TLGen_Update_updateNewAuthorization.constructor:
                return new TLGen_Update_updateNewAuthorization();
            case TLGen_Update_updateNewBotConnection.constructor:
                return new TLGen_Update_updateNewBotConnection();
            case TLGen_Update_updateNewChannelMessage.constructor:
                return new TLGen_Update_updateNewChannelMessage();
            case TLGen_Update_updateNewEncryptedMessage.constructor:
                return new TLGen_Update_updateNewEncryptedMessage();
            case TLGen_Update_updateNewEphemeralMessage.constructor:
                return new TLGen_Update_updateNewEphemeralMessage();
            case TLGen_Update_updateNewMessage.constructor:
                return new TLGen_Update_updateNewMessage();
            case TLGen_Update_updateNewQuickReply.constructor:
                return new TLGen_Update_updateNewQuickReply();
            case TLGen_Update_updateNewScheduledMessage.constructor:
                return new TLGen_Update_updateNewScheduledMessage();
            case TLGen_Update_updateNewStickerSet.constructor:
                return new TLGen_Update_updateNewStickerSet();
            case TLGen_Update_updateNewStoryReaction.constructor:
                return new TLGen_Update_updateNewStoryReaction();
            case TLGen_Update_updateNotifySettings.constructor:
                return new TLGen_Update_updateNotifySettings();
            case TLGen_Update_updatePaidReactionPrivacy.constructor:
                return new TLGen_Update_updatePaidReactionPrivacy();
            case TLGen_Update_updatePeerBlocked.constructor:
                return new TLGen_Update_updatePeerBlocked();
            case TLGen_Update_updatePeerHistoryTTL.constructor:
                return new TLGen_Update_updatePeerHistoryTTL();
            case TLGen_Update_updatePeerLocated.constructor:
                return new TLGen_Update_updatePeerLocated();
            case TLGen_Update_updatePeerSettings.constructor:
                return new TLGen_Update_updatePeerSettings();
            case TLGen_Update_updatePeerWallpaper.constructor:
                return new TLGen_Update_updatePeerWallpaper();
            case TLGen_Update_updatePendingJoinRequests.constructor:
                return new TLGen_Update_updatePendingJoinRequests();
            case TLGen_Update_updatePhoneCall.constructor:
                return new TLGen_Update_updatePhoneCall();
            case TLGen_Update_updatePhoneCallSignalingData.constructor:
                return new TLGen_Update_updatePhoneCallSignalingData();
            case TLGen_Update_updatePinnedChannelMessages.constructor:
                return new TLGen_Update_updatePinnedChannelMessages();
            case TLGen_Update_updatePinnedDialogs.constructor:
                return new TLGen_Update_updatePinnedDialogs();
            case TLGen_Update_updatePinnedForumTopic.constructor:
                return new TLGen_Update_updatePinnedForumTopic();
            case TLGen_Update_updatePinnedForumTopics.constructor:
                return new TLGen_Update_updatePinnedForumTopics();
            case TLGen_Update_updatePinnedMessages.constructor:
                return new TLGen_Update_updatePinnedMessages();
            case TLGen_Update_updatePinnedSavedDialogs.constructor:
                return new TLGen_Update_updatePinnedSavedDialogs();
            case TLGen_Update_updatePrivacy.constructor:
                return new TLGen_Update_updatePrivacy();
            case TLGen_Update_updateQuickReplies.constructor:
                return new TLGen_Update_updateQuickReplies();
            case TLGen_Update_updateQuickReplyMessage.constructor:
                return new TLGen_Update_updateQuickReplyMessage();
            case TLGen_Update_updateReadChannelDiscussionInbox.constructor:
                return new TLGen_Update_updateReadChannelDiscussionInbox();
            case TLGen_Update_updateReadChannelDiscussionOutbox.constructor:
                return new TLGen_Update_updateReadChannelDiscussionOutbox();
            case TLGen_Update_updateReadChannelInbox.constructor:
                return new TLGen_Update_updateReadChannelInbox();
            case TLGen_Update_updateReadChannelOutbox.constructor:
                return new TLGen_Update_updateReadChannelOutbox();
            case TLGen_Update_updateReadFeaturedEmojiStickers.constructor:
                return new TLGen_Update_updateReadFeaturedEmojiStickers();
            case TLGen_Update_updateReadFeaturedStickers.constructor:
                return new TLGen_Update_updateReadFeaturedStickers();
            case TLGen_Update_updateReadFeed.constructor:
                return new TLGen_Update_updateReadFeed();
            case TLGen_Update_updateReadHistoryInbox.constructor:
                return new TLGen_Update_updateReadHistoryInbox();
            case TLGen_Update_updateReadHistoryOutbox.constructor:
                return new TLGen_Update_updateReadHistoryOutbox();
            case TLGen_Update_updateReadMessagesContents.constructor:
                return new TLGen_Update_updateReadMessagesContents();
            case TLGen_Update_updateReadMonoForumInbox.constructor:
                return new TLGen_Update_updateReadMonoForumInbox();
            case TLGen_Update_updateReadMonoForumOutbox.constructor:
                return new TLGen_Update_updateReadMonoForumOutbox();
            case TLGen_Update_updateReadStories.constructor:
                return new TLGen_Update_updateReadStories();
            case TLGen_Update_updateRecentEmojiStatuses.constructor:
                return new TLGen_Update_updateRecentEmojiStatuses();
            case TLGen_Update_updateRecentReactions.constructor:
                return new TLGen_Update_updateRecentReactions();
            case TLGen_Update_updateRecentStickers.constructor:
                return new TLGen_Update_updateRecentStickers();
            case TLGen_Update_updateSavedDialogPinned.constructor:
                return new TLGen_Update_updateSavedDialogPinned();
            case TLGen_Update_updateSavedGifs.constructor:
                return new TLGen_Update_updateSavedGifs();
            case TLGen_Update_updateSavedReactionTags.constructor:
                return new TLGen_Update_updateSavedReactionTags();
            case TLGen_Update_updateSavedRingtones.constructor:
                return new TLGen_Update_updateSavedRingtones();
            case TLGen_Update_updateSentPhoneCode.constructor:
                return new TLGen_Update_updateSentPhoneCode();
            case TLGen_Update_updateSentStoryReaction.constructor:
                return new TLGen_Update_updateSentStoryReaction();
            case TLGen_Update_updateSentWalletTransaction.constructor:
                return new TLGen_Update_updateSentWalletTransaction();
            case TLGen_Update_updateServiceNotification.constructor:
                return new TLGen_Update_updateServiceNotification();
            case TLGen_Update_updateSimBindState.constructor:
                return new TLGen_Update_updateSimBindState();
            case TLGen_Update_updateSmsJob.constructor:
                return new TLGen_Update_updateSmsJob();
            case TLGen_Update_updateStarGiftAuctionState.constructor:
                return new TLGen_Update_updateStarGiftAuctionState();
            case TLGen_Update_updateStarGiftAuctionUserState.constructor:
                return new TLGen_Update_updateStarGiftAuctionUserState();
            case TLGen_Update_updateStarGiftCraftFail.constructor:
                return new TLGen_Update_updateStarGiftCraftFail();
            case TLGen_Update_updateStarsBalance.constructor:
                return new TLGen_Update_updateStarsBalance();
            case TLGen_Update_updateStarsRevenueStatus.constructor:
                return new TLGen_Update_updateStarsRevenueStatus();
            case TLGen_Update_updateStickerSets.constructor:
                return new TLGen_Update_updateStickerSets();
            case TLGen_Update_updateStickerSetsOrder.constructor:
                return new TLGen_Update_updateStickerSetsOrder();
            case TLGen_Update_updateStoriesStealthMode.constructor:
                return new TLGen_Update_updateStoriesStealthMode();
            case TLGen_Update_updateStory.constructor:
                return new TLGen_Update_updateStory();
            case TLGen_Update_updateStoryID.constructor:
                return new TLGen_Update_updateStoryID();
            case TLGen_Update_updateTheme.constructor:
                return new TLGen_Update_updateTheme();
            case TLGen_Update_updateTranscribedAudio.constructor:
                return new TLGen_Update_updateTranscribedAudio();
            case TLGen_Update_updateTranscribedAudioFile.constructor:
                return new TLGen_Update_updateTranscribedAudioFile();
            case TLGen_Update_updateUser.constructor:
                return new TLGen_Update_updateUser();
            case TLGen_Update_updateUserEmojiStatus.constructor:
                return new TLGen_Update_updateUserEmojiStatus();
            case TLGen_Update_updateUserName.constructor:
                return new TLGen_Update_updateUserName();
            case TLGen_Update_updateUserPhone.constructor:
                return new TLGen_Update_updateUserPhone();
            case TLGen_Update_updateUserStatus.constructor:
                return new TLGen_Update_updateUserStatus();
            case TLGen_Update_updateUserTyping.constructor:
                return new TLGen_Update_updateUserTyping();
            case TLGen_Update_updateWalletGaslessInfo.constructor:
                return new TLGen_Update_updateWalletGaslessInfo();
            case TLGen_Update_updateWalletState.constructor:
                return new TLGen_Update_updateWalletState();
            case TLGen_Update_updateWalletTonConnectPendingDisconnect.constructor:
                return new TLGen_Update_updateWalletTonConnectPendingDisconnect();
            case TLGen_Update_updateWalletTonConnectSession.constructor:
                return new TLGen_Update_updateWalletTonConnectSession();
            case TLGen_Update_updateWebBrowserException.constructor:
                return new TLGen_Update_updateWebBrowserException();
            case TLGen_Update_updateWebBrowserSettings.constructor:
                return new TLGen_Update_updateWebBrowserSettings();
            case TLGen_Update_updateWebPage.constructor:
                return new TLGen_Update_updateWebPage();
            case TLGen_Update_updateWebViewResultSent.constructor:
                return new TLGen_Update_updateWebViewResultSent();
        }
        return null;
    }
}
