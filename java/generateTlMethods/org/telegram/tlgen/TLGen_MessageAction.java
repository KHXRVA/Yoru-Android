// Generated from the TL scheme by generateTlMethods, do not edit.

package org.telegram.tlgen;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

import java.util.ArrayList;

public abstract class TLGen_MessageAction extends TLObject {
    public String title;
    public String address;
    public TLRPC.DecryptedMessageAction encryptedAction;
    public ArrayList<Long> users = new ArrayList<>();
    public TLGen_InputGroupCall call;
    public long channel_id;
    public TLRPC.Photo photo;
    public long chat_id;
    public long user_id;
    public TLRPC.UserProfilePhoto newUserPhoto;
    public int ttl;
    public int flags;
    public TLGen_PhoneCallDiscardReason reason;
    public int duration;
    public boolean recurring_init;
    public String currency;
    public long amount;
    public long total_amount;
    public int score;
    public boolean video;
    public int days;
    public String cryptoCurrency;
    public long cryptoAmount;
    public TLGen_WallPaper wallpaper;
    public int subscription_until_date;

    public static TLGen_MessageAction TLdeserialize(InputSerializedData stream, int constructor, boolean exception) {
        return TLdeserialize("MessageAction", fromConstructor(constructor), stream, constructor, exception);
    }

    private static TLGen_MessageAction fromConstructor(int constructor) {
        switch (constructor) {
            case TLGen_MessageAction_messageActionBoostApply.constructor:
                return new TLGen_MessageAction_messageActionBoostApply();
            case TLGen_MessageAction_messageActionBotAllowed.constructor:
                return new TLGen_MessageAction_messageActionBotAllowed();
            case TLRPC.TL_messageActionBotAllowed_layer153.constructor:
                return new TLRPC.TL_messageActionBotAllowed_layer153();
            case TLGen_MessageAction_messageActionBotInvite.constructor:
                return new TLGen_MessageAction_messageActionBotInvite();
            case TLGen_MessageAction_messageActionChangeCommunity.constructor:
                return new TLGen_MessageAction_messageActionChangeCommunity();
            case TLGen_MessageAction_messageActionChangeCreator.constructor:
                return new TLGen_MessageAction_messageActionChangeCreator();
            case TLGen_MessageAction_messageActionChannelCreate.constructor:
                return new TLGen_MessageAction_messageActionChannelCreate();
            case TLGen_MessageAction_messageActionChannelMigrateFrom.constructor:
                return new TLGen_MessageAction_messageActionChannelMigrateFrom();
            case TLGen_MessageAction_messageActionChannelMigrateFrom_layer132.constructor:
                return new TLGen_MessageAction_messageActionChannelMigrateFrom_layer132();
            case TLGen_MessageAction_messageActionChatAddUser.constructor:
                return new TLGen_MessageAction_messageActionChatAddUser();
            case TLGen_MessageAction_messageActionChatAddUser_layer132.constructor:
                return new TLGen_MessageAction_messageActionChatAddUser_layer132();
            case TLRPC.TL_messageActionChatAddUser_old.constructor:
                return new TLRPC.TL_messageActionChatAddUser_old();
            case TLGen_MessageAction_messageActionChatCreate.constructor:
                return new TLGen_MessageAction_messageActionChatCreate();
            case TLGen_MessageAction_messageActionChatCreate_layer132.constructor:
                return new TLGen_MessageAction_messageActionChatCreate_layer132();
            case TLGen_MessageAction_messageActionChatDeletePhoto.constructor:
                return new TLGen_MessageAction_messageActionChatDeletePhoto();
            case TLGen_MessageAction_messageActionChatDeleteUser.constructor:
                return new TLGen_MessageAction_messageActionChatDeleteUser();
            case TLGen_MessageAction_messageActionChatDeleteUser_layer132.constructor:
                return new TLGen_MessageAction_messageActionChatDeleteUser_layer132();
            case TLGen_MessageAction_messageActionChatEditPhoto.constructor:
                return new TLGen_MessageAction_messageActionChatEditPhoto();
            case TLGen_MessageAction_messageActionChatEditTitle.constructor:
                return new TLGen_MessageAction_messageActionChatEditTitle();
            case TLGen_MessageAction_messageActionChatJoinedByLink.constructor:
                return new TLGen_MessageAction_messageActionChatJoinedByLink();
            case TLGen_MessageAction_messageActionChatJoinedByLink_layer132.constructor:
                return new TLGen_MessageAction_messageActionChatJoinedByLink_layer132();
            case TLGen_MessageAction_messageActionChatJoinedByRequest.constructor:
                return new TLGen_MessageAction_messageActionChatJoinedByRequest();
            case TLGen_MessageAction_messageActionChatJoinedViaCommunity.constructor:
                return new TLGen_MessageAction_messageActionChatJoinedViaCommunity();
            case TLGen_MessageAction_messageActionChatMigrateTo.constructor:
                return new TLGen_MessageAction_messageActionChatMigrateTo();
            case TLGen_MessageAction_messageActionChatMigrateTo_layer132.constructor:
                return new TLGen_MessageAction_messageActionChatMigrateTo_layer132();
            case TLGen_MessageAction_messageActionConferenceCall.constructor:
                return new TLGen_MessageAction_messageActionConferenceCall();
            case TLGen_MessageAction_messageActionContactSignUp.constructor:
                return new TLGen_MessageAction_messageActionContactSignUp();
            case TLGen_MessageAction_messageActionCustomAction.constructor:
                return new TLGen_MessageAction_messageActionCustomAction();
            case TLGen_MessageAction_messageActionEmpty.constructor:
                return new TLGen_MessageAction_messageActionEmpty();
            case TLRPC.TL_messageActionLoginUnknownLocation.constructor:
                return new TLRPC.TL_messageActionLoginUnknownLocation();
            case TLRPC.TL_messageEncryptedAction.constructor:
                return new TLRPC.TL_messageEncryptedAction();
            case TLRPC.TL_messageActionPhoneNumberRequest.constructor:
                return new TLRPC.TL_messageActionPhoneNumberRequest();
            case TLRPC.TL_messageActionCreatedBroadcastList.constructor:
                return new TLRPC.TL_messageActionCreatedBroadcastList();
            case TLRPC.TL_messageActionUserJoined.constructor:
                return new TLRPC.TL_messageActionUserJoined();
            case TLRPC.TL_messageActionUserUpdatedPhoto.constructor:
                return new TLRPC.TL_messageActionUserUpdatedPhoto();
            case TLRPC.TL_messageActionTTLChange.constructor:
                return new TLRPC.TL_messageActionTTLChange();
            case TLRPC.TL_messageActionSetSameChatWallPaper.constructor:
                return new TLRPC.TL_messageActionSetSameChatWallPaper();
            case TLRPC.TL_messageActionAttachMenuBotAllowed.constructor:
                return new TLRPC.TL_messageActionAttachMenuBotAllowed();
            case TLGen_MessageAction_messageActionGameScore.constructor:
                return new TLGen_MessageAction_messageActionGameScore();
            case TLGen_MessageAction_messageActionGeoProximityReached.constructor:
                return new TLGen_MessageAction_messageActionGeoProximityReached();
            case TLGen_MessageAction_messageActionGiftCode.constructor:
                return new TLGen_MessageAction_messageActionGiftCode();
            case TLRPC.TL_messageActionGiftCode_layer216.constructor:
                return new TLRPC.TL_messageActionGiftCode_layer216();
            case TLRPC.TL_messageActionGiftCode_layer189.constructor:
                return new TLRPC.TL_messageActionGiftCode_layer189();
            case TLRPC.TL_messageActionGiftCode_layer167.constructor:
                return new TLRPC.TL_messageActionGiftCode_layer167();
            case TLGen_MessageAction_messageActionGiftPremium.constructor:
                return new TLGen_MessageAction_messageActionGiftPremium();
            case TLRPC.TL_messageActionGiftPremium_layer216.constructor:
                return new TLRPC.TL_messageActionGiftPremium_layer216();
            case TLRPC.TL_messageActionGiftPremium_layer189.constructor:
                return new TLRPC.TL_messageActionGiftPremium_layer189();
            case TLGen_MessageAction_messageActionGiftStars.constructor:
                return new TLGen_MessageAction_messageActionGiftStars();
            case TLGen_MessageAction_messageActionGiftTon.constructor:
                return new TLGen_MessageAction_messageActionGiftTon();
            case TLGen_MessageAction_messageActionGiveawayLaunch.constructor:
                return new TLGen_MessageAction_messageActionGiveawayLaunch();
            case TLGen_MessageAction_messageActionGiveawayLaunch_layer186.constructor:
                return new TLGen_MessageAction_messageActionGiveawayLaunch_layer186();
            case TLGen_MessageAction_messageActionGiveawayResults.constructor:
                return new TLGen_MessageAction_messageActionGiveawayResults();
            case TLGen_MessageAction_messageActionGiveawayResults_layer186.constructor:
                return new TLGen_MessageAction_messageActionGiveawayResults_layer186();
            case TLGen_MessageAction_messageActionGramTransfer.constructor:
                return new TLGen_MessageAction_messageActionGramTransfer();
            case TLGen_MessageAction_messageActionGramTransfer_layer233.constructor:
                return new TLGen_MessageAction_messageActionGramTransfer_layer233();
            case TLGen_MessageAction_messageActionGroupCall.constructor:
                return new TLGen_MessageAction_messageActionGroupCall();
            case TLGen_MessageAction_messageActionGroupCallScheduled.constructor:
                return new TLGen_MessageAction_messageActionGroupCallScheduled();
            case TLGen_MessageAction_messageActionHistoryClear.constructor:
                return new TLGen_MessageAction_messageActionHistoryClear();
            case TLGen_MessageAction_messageActionInviteToGroupCall.constructor:
                return new TLGen_MessageAction_messageActionInviteToGroupCall();
            case TLGen_MessageAction_messageActionInviteToGroupCall_layer132.constructor:
                return new TLGen_MessageAction_messageActionInviteToGroupCall_layer132();
            case TLGen_MessageAction_messageActionManagedBotCreated.constructor:
                return new TLGen_MessageAction_messageActionManagedBotCreated();
            case TLGen_MessageAction_messageActionNewCreatorPending.constructor:
                return new TLGen_MessageAction_messageActionNewCreatorPending();
            case TLGen_MessageAction_messageActionNoForwardsRequest.constructor:
                return new TLGen_MessageAction_messageActionNoForwardsRequest();
            case TLGen_MessageAction_messageActionNoForwardsToggle.constructor:
                return new TLGen_MessageAction_messageActionNoForwardsToggle();
            case TLGen_MessageAction_messageActionNoPaidMessagesTokenUsed.constructor:
                return new TLGen_MessageAction_messageActionNoPaidMessagesTokenUsed();
            case TLGen_MessageAction_messageActionPaidMessagesPrice.constructor:
                return new TLGen_MessageAction_messageActionPaidMessagesPrice();
            case TLGen_MessageAction_messageActionPaidMessagesPrice_layer203.constructor:
                return new TLGen_MessageAction_messageActionPaidMessagesPrice_layer203();
            case TLGen_MessageAction_messageActionPaidMessagesRefunded.constructor:
                return new TLGen_MessageAction_messageActionPaidMessagesRefunded();
            case TLGen_MessageAction_messageActionPaymentRefunded.constructor:
                return new TLGen_MessageAction_messageActionPaymentRefunded();
            case TLGen_MessageAction_messageActionPaymentSent.constructor:
                return new TLGen_MessageAction_messageActionPaymentSent();
            case TLGen_MessageAction_messageActionPaymentSent_layer193.constructor:
                return new TLGen_MessageAction_messageActionPaymentSent_layer193();
            case TLGen_MessageAction_messageActionPaymentSent_layer142.constructor:
                return new TLGen_MessageAction_messageActionPaymentSent_layer142();
            case TLGen_MessageAction_messageActionPaymentSentMe.constructor:
                return new TLGen_MessageAction_messageActionPaymentSentMe();
            case TLGen_MessageAction_messageActionPaymentSentMe_layer193.constructor:
                return new TLGen_MessageAction_messageActionPaymentSentMe_layer193();
            case TLGen_MessageAction_messageActionPhoneCall.constructor:
                return new TLGen_MessageAction_messageActionPhoneCall();
            case TLGen_MessageAction_messageActionPinMessage.constructor:
                return new TLGen_MessageAction_messageActionPinMessage();
            case TLGen_MessageAction_messageActionPollAppendAnswer.constructor:
                return new TLGen_MessageAction_messageActionPollAppendAnswer();
            case TLGen_MessageAction_messageActionPollDeleteAnswer.constructor:
                return new TLGen_MessageAction_messageActionPollDeleteAnswer();
            case TLGen_MessageAction_messageActionPrizeStars.constructor:
                return new TLGen_MessageAction_messageActionPrizeStars();
            case TLGen_MessageAction_messageActionRequestedPeer.constructor:
                return new TLGen_MessageAction_messageActionRequestedPeer();
            case TLRPC.TL_messageActionRequestedPeer_layer168.constructor:
                return new TLRPC.TL_messageActionRequestedPeer_layer168();
            case TLGen_MessageAction_messageActionScreenshotTaken.constructor:
                return new TLGen_MessageAction_messageActionScreenshotTaken();
            case TLGen_MessageAction_messageActionSecureValuesSent.constructor:
                return new TLGen_MessageAction_messageActionSecureValuesSent();
            case TLGen_MessageAction_messageActionSetChatTheme.constructor:
                return new TLGen_MessageAction_messageActionSetChatTheme();
            case TLGen_MessageAction_messageActionSetChatTheme_layer213.constructor:
                return new TLGen_MessageAction_messageActionSetChatTheme_layer213();
            case TLGen_MessageAction_messageActionSetChatWallPaper.constructor:
                return new TLGen_MessageAction_messageActionSetChatWallPaper();
            case TLGen_MessageAction_messageActionSetChatWallPaper_layer166.constructor:
                return new TLGen_MessageAction_messageActionSetChatWallPaper_layer166();
            case TLGen_MessageAction_messageActionSetMessagesTTL.constructor:
                return new TLGen_MessageAction_messageActionSetMessagesTTL();
            case TLGen_MessageAction_messageActionSetMessagesTTL_layer149.constructor:
                return new TLGen_MessageAction_messageActionSetMessagesTTL_layer149();
            case TLGen_MessageAction_messageActionStarGift.constructor:
                return new TLGen_MessageAction_messageActionStarGift();
            case TLGen_MessageAction_messageActionStarGift_layer219.constructor:
                return new TLGen_MessageAction_messageActionStarGift_layer219();
            case TLGen_MessageAction_messageActionStarGift_layer217.constructor:
                return new TLGen_MessageAction_messageActionStarGift_layer217();
            case TLGen_MessageAction_messageActionStarGift_layer197.constructor:
                return new TLGen_MessageAction_messageActionStarGift_layer197();
            case TLGen_MessageAction_messageActionStarGift_layer195.constructor:
                return new TLGen_MessageAction_messageActionStarGift_layer195();
            case TLGen_MessageAction_messageActionStarGift_layer192.constructor:
                return new TLGen_MessageAction_messageActionStarGift_layer192();
            case TLRPC.TL_messageActionStarGift_layer211.constructor:
                return new TLRPC.TL_messageActionStarGift_layer211();
            case TLGen_MessageAction_messageActionStarGiftOnchainOffer.constructor:
                return new TLGen_MessageAction_messageActionStarGiftOnchainOffer();
            case TLGen_MessageAction_messageActionStarGiftPurchaseOffer.constructor:
                return new TLGen_MessageAction_messageActionStarGiftPurchaseOffer();
            case TLGen_MessageAction_messageActionStarGiftPurchaseOfferDeclined.constructor:
                return new TLGen_MessageAction_messageActionStarGiftPurchaseOfferDeclined();
            case TLGen_MessageAction_messageActionStarGiftUnique.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique();
            case TLGen_MessageAction_messageActionStarGiftUnique_layer228.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique_layer228();
            case TLGen_MessageAction_messageActionStarGiftUnique_layer221.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique_layer221();
            case TLGen_MessageAction_messageActionStarGiftUnique_layer214.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique_layer214();
            case TLGen_MessageAction_messageActionStarGiftUnique_layer202.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique_layer202();
            case TLGen_MessageAction_messageActionStarGiftUnique_layer197.constructor:
                return new TLGen_MessageAction_messageActionStarGiftUnique_layer197();
            case TLRPC.TL_messageActionStarGiftUnique_layer210.constructor:
                return new TLRPC.TL_messageActionStarGiftUnique_layer210();
            case TLGen_MessageAction_messageActionSuggestBirthday.constructor:
                return new TLGen_MessageAction_messageActionSuggestBirthday();
            case TLGen_MessageAction_messageActionSuggestProfilePhoto.constructor:
                return new TLGen_MessageAction_messageActionSuggestProfilePhoto();
            case TLGen_MessageAction_messageActionSuggestedPostApproval.constructor:
                return new TLGen_MessageAction_messageActionSuggestedPostApproval();
            case TLGen_MessageAction_messageActionSuggestedPostRefund.constructor:
                return new TLGen_MessageAction_messageActionSuggestedPostRefund();
            case TLGen_MessageAction_messageActionSuggestedPostSuccess.constructor:
                return new TLGen_MessageAction_messageActionSuggestedPostSuccess();
            case TLGen_MessageAction_messageActionTodoAppendTasks.constructor:
                return new TLGen_MessageAction_messageActionTodoAppendTasks();
            case TLGen_MessageAction_messageActionTodoCompletions.constructor:
                return new TLGen_MessageAction_messageActionTodoCompletions();
            case TLGen_MessageAction_messageActionTopicCreate.constructor:
                return new TLGen_MessageAction_messageActionTopicCreate();
            case TLGen_MessageAction_messageActionTopicEdit.constructor:
                return new TLGen_MessageAction_messageActionTopicEdit();
            case TLGen_MessageAction_messageActionTopicEdit_layer149.constructor:
                return new TLGen_MessageAction_messageActionTopicEdit_layer149();
            case TLGen_MessageAction_messageActionWalletTonConnectRequest.constructor:
                return new TLGen_MessageAction_messageActionWalletTonConnectRequest();
            case TLGen_MessageAction_messageActionWebViewDataSent.constructor:
                return new TLGen_MessageAction_messageActionWebViewDataSent();
            case TLGen_MessageAction_messageActionWebViewDataSentMe.constructor:
                return new TLGen_MessageAction_messageActionWebViewDataSentMe();
        }
        return null;
    }
}
