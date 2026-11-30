package uz.murodjon.ari4kava.generated;

// ----------------------------------------------------
//      THIS CLASS WAS GENERATED AUTOMATICALLY
//               PLEASE DO NOT EDIT
//    Generated on: Thu Jan 22 12:46:26 SAST 2026
// ----------------------------------------------------

import uz.murodjon.ari4kava.tools.AriConnectionEvent;
import uz.murodjon.ari4kava.tools.AriWSCallback;
import uz.murodjon.ari4kava.tools.RestException;
import uz.murodjon.ari4kava.generated.models.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AriWSHelper implements AriWSCallback<Message> {

  private Logger logger = LoggerFactory.getLogger(AriWSHelper.class);

  @Override
  public void onSuccess(Message message) {
    if (message instanceof ChannelEnteredBridge) {
      onChannelEnteredBridge((ChannelEnteredBridge) message);
    } else if (message instanceof PlaybackContinuing) {
      onPlaybackContinuing((PlaybackContinuing) message);
    } else if (message instanceof PeerStatusChange) {
      onPeerStatusChange((PeerStatusChange) message);
    } else if (message instanceof ChannelLeftBridge) {
      onChannelLeftBridge((ChannelLeftBridge) message);
    } else if (message instanceof ChannelVarset) {
      onChannelVarset((ChannelVarset) message);
    } else if (message instanceof TextMessageReceived) {
      onTextMessageReceived((TextMessageReceived) message);
    } else if (message instanceof ChannelConnectedLine) {
      onChannelConnectedLine((ChannelConnectedLine) message);
    } else if (message instanceof ChannelUnhold) {
      onChannelUnhold((ChannelUnhold) message);
    } else if (message instanceof EndpointStateChange) {
      onEndpointStateChange((EndpointStateChange) message);
    } else if (message instanceof PlaybackStarted) {
      onPlaybackStarted((PlaybackStarted) message);
    } else if (message instanceof StasisEnd) {
      onStasisEnd((StasisEnd) message);
    } else if (message instanceof ChannelDialplan) {
      onChannelDialplan((ChannelDialplan) message);
    } else if (message instanceof ChannelDtmfReceived) {
      onChannelDtmfReceived((ChannelDtmfReceived) message);
    } else if (message instanceof DeviceStateChanged) {
      onDeviceStateChanged((DeviceStateChanged) message);
    } else if (message instanceof ApplicationReplaced) {
      onApplicationReplaced((ApplicationReplaced) message);
    } else if (message instanceof ContactInfo) {
      onContactInfo((ContactInfo) message);
    } else if (message instanceof ChannelToneDetected) {
      onChannelToneDetected((ChannelToneDetected) message);
    } else if (message instanceof RecordingFailed) {
      onRecordingFailed((RecordingFailed) message);
    } else if (message instanceof ChannelStateChange) {
      onChannelStateChange((ChannelStateChange) message);
    } else if (message instanceof BridgeBlindTransfer) {
      onBridgeBlindTransfer((BridgeBlindTransfer) message);
    } else if (message instanceof BridgeDestroyed) {
      onBridgeDestroyed((BridgeDestroyed) message);
    } else if (message instanceof BridgeMerged) {
      onBridgeMerged((BridgeMerged) message);
    } else if (message instanceof RecordingStarted) {
      onRecordingStarted((RecordingStarted) message);
    } else if (message instanceof Peer) {
      onPeer((Peer) message);
    } else if (message instanceof ApplicationMoveFailed) {
      onApplicationMoveFailed((ApplicationMoveFailed) message);
    } else if (message instanceof MissingParams) {
      onMissingParams((MissingParams) message);
    } else if (message instanceof ChannelCreated) {
      onChannelCreated((ChannelCreated) message);
    } else if (message instanceof RecordingFinished) {
      onRecordingFinished((RecordingFinished) message);
    } else if (message instanceof ChannelHangupRequest) {
      onChannelHangupRequest((ChannelHangupRequest) message);
    } else if (message instanceof StasisStart) {
      onStasisStart((StasisStart) message);
    } else if (message instanceof Dial) {
      onDial((Dial) message);
    } else if (message instanceof ChannelTalkingFinished) {
      onChannelTalkingFinished((ChannelTalkingFinished) message);
    } else if (message instanceof ContactStatusChange) {
      onContactStatusChange((ContactStatusChange) message);
    } else if (message instanceof ChannelTalkingStarted) {
      onChannelTalkingStarted((ChannelTalkingStarted) message);
    } else if (message instanceof PlaybackFinished) {
      onPlaybackFinished((PlaybackFinished) message);
    } else if (message instanceof BridgeCreated) {
      onBridgeCreated((BridgeCreated) message);
    } else if (message instanceof ChannelDestroyed) {
      onChannelDestroyed((ChannelDestroyed) message);
    } else if (message instanceof ChannelHold) {
      onChannelHold((ChannelHold) message);
    } else if (message instanceof ChannelUserevent) {
      onChannelUserevent((ChannelUserevent) message);
    } else if (message instanceof BridgeVideoSourceChanged) {
      onBridgeVideoSourceChanged((BridgeVideoSourceChanged) message);
    } else if (message instanceof BridgeAttendedTransfer) {
      onBridgeAttendedTransfer((BridgeAttendedTransfer) message);
    } else if (message instanceof ChannelCallerId) {
      onChannelCallerId((ChannelCallerId) message);
    } else {
      logger.error("Unknown Event - " + message.getClass());
    }
  }

  @Override
  public void onFailure(RestException e) {
    logger.error("Error: {}", e.getMessage(), e);
  }

  @Override
  public void onConnectionEvent(AriConnectionEvent event) {
    logger.debug(event.name());
  }

  protected void onChannelEnteredBridge(final ChannelEnteredBridge message) {
    logger.warn("Event ChannelEnteredBridge Unhandled");
  }

  protected void onPlaybackContinuing(final PlaybackContinuing message) {
    logger.warn("Event PlaybackContinuing Unhandled");
  }

  protected void onPeerStatusChange(final PeerStatusChange message) {
    logger.warn("Event PeerStatusChange Unhandled");
  }

  protected void onChannelLeftBridge(final ChannelLeftBridge message) {
    logger.warn("Event ChannelLeftBridge Unhandled");
  }

  protected void onChannelVarset(final ChannelVarset message) {
    logger.warn("Event ChannelVarset Unhandled");
  }

  protected void onTextMessageReceived(final TextMessageReceived message) {
    logger.warn("Event TextMessageReceived Unhandled");
  }

  protected void onChannelConnectedLine(final ChannelConnectedLine message) {
    logger.warn("Event ChannelConnectedLine Unhandled");
  }

  protected void onChannelUnhold(final ChannelUnhold message) {
    logger.warn("Event ChannelUnhold Unhandled");
  }

  protected void onEndpointStateChange(final EndpointStateChange message) {
    logger.warn("Event EndpointStateChange Unhandled");
  }

  protected void onPlaybackStarted(final PlaybackStarted message) {
    logger.warn("Event PlaybackStarted Unhandled");
  }

  protected void onStasisEnd(final StasisEnd message) {
    logger.warn("Event StasisEnd Unhandled");
  }

  protected void onChannelDialplan(final ChannelDialplan message) {
    logger.warn("Event ChannelDialplan Unhandled");
  }

  protected void onChannelDtmfReceived(final ChannelDtmfReceived message) {
    logger.warn("Event ChannelDtmfReceived Unhandled");
  }

  protected void onDeviceStateChanged(final DeviceStateChanged message) {
    logger.warn("Event DeviceStateChanged Unhandled");
  }

  protected void onApplicationReplaced(final ApplicationReplaced message) {
    logger.warn("Event ApplicationReplaced Unhandled");
  }

  protected void onContactInfo(final ContactInfo message) {
    logger.warn("Event ContactInfo Unhandled");
  }

  protected void onChannelToneDetected(final ChannelToneDetected message) {
    logger.warn("Event ChannelToneDetected Unhandled");
  }

  protected void onRecordingFailed(final RecordingFailed message) {
    logger.warn("Event RecordingFailed Unhandled");
  }

  protected void onChannelStateChange(final ChannelStateChange message) {
    logger.warn("Event ChannelStateChange Unhandled");
  }

  protected void onBridgeBlindTransfer(final BridgeBlindTransfer message) {
    logger.warn("Event BridgeBlindTransfer Unhandled");
  }

  protected void onBridgeDestroyed(final BridgeDestroyed message) {
    logger.warn("Event BridgeDestroyed Unhandled");
  }

  protected void onBridgeMerged(final BridgeMerged message) {
    logger.warn("Event BridgeMerged Unhandled");
  }

  protected void onRecordingStarted(final RecordingStarted message) {
    logger.warn("Event RecordingStarted Unhandled");
  }

  protected void onPeer(final Peer message) {
    logger.warn("Event Peer Unhandled");
  }

  protected void onApplicationMoveFailed(final ApplicationMoveFailed message) {
    logger.warn("Event ApplicationMoveFailed Unhandled");
  }

  protected void onMissingParams(final MissingParams message) {
    logger.warn("Event MissingParams Unhandled");
  }

  protected void onChannelCreated(final ChannelCreated message) {
    logger.warn("Event ChannelCreated Unhandled");
  }

  protected void onRecordingFinished(final RecordingFinished message) {
    logger.warn("Event RecordingFinished Unhandled");
  }

  protected void onChannelHangupRequest(final ChannelHangupRequest message) {
    logger.warn("Event ChannelHangupRequest Unhandled");
  }

  protected void onStasisStart(final StasisStart message) {
    logger.warn("Event StasisStart Unhandled");
  }

  protected void onDial(final Dial message) {
    logger.warn("Event Dial Unhandled");
  }

  protected void onChannelTalkingFinished(final ChannelTalkingFinished message) {
    logger.warn("Event ChannelTalkingFinished Unhandled");
  }

  protected void onContactStatusChange(final ContactStatusChange message) {
    logger.warn("Event ContactStatusChange Unhandled");
  }

  protected void onChannelTalkingStarted(final ChannelTalkingStarted message) {
    logger.warn("Event ChannelTalkingStarted Unhandled");
  }

  protected void onPlaybackFinished(final PlaybackFinished message) {
    logger.warn("Event PlaybackFinished Unhandled");
  }

  protected void onBridgeCreated(final BridgeCreated message) {
    logger.warn("Event BridgeCreated Unhandled");
  }

  protected void onChannelDestroyed(final ChannelDestroyed message) {
    logger.warn("Event ChannelDestroyed Unhandled");
  }

  protected void onChannelHold(final ChannelHold message) {
    logger.warn("Event ChannelHold Unhandled");
  }

  protected void onChannelUserevent(final ChannelUserevent message) {
    logger.warn("Event ChannelUserevent Unhandled");
  }

  protected void onBridgeVideoSourceChanged(final BridgeVideoSourceChanged message) {
    logger.warn("Event BridgeVideoSourceChanged Unhandled");
  }

  protected void onBridgeAttendedTransfer(final BridgeAttendedTransfer message) {
    logger.warn("Event BridgeAttendedTransfer Unhandled");
  }

  protected void onChannelCallerId(final ChannelCallerId message) {
    logger.warn("Event ChannelCallerId Unhandled");
  }
}

