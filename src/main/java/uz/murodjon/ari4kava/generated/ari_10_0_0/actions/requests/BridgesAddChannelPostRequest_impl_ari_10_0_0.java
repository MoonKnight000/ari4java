package uz.murodjon.ari4kava.generated.ari_10_0_0.actions.requests;

// ----------------------------------------------------
//      THIS CLASS WAS GENERATED AUTOMATICALLY
//               PLEASE DO NOT EDIT
//    Generated on: Thu Jan 22 12:46:26 SAST 2026
// ----------------------------------------------------

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.net.URLEncoder;
import com.fasterxml.jackson.core.type.TypeReference;
import uz.murodjon.ari4kava.ARI;
import uz.murodjon.ari4kava.tools.*;
import uz.murodjon.ari4kava.generated.*;
import uz.murodjon.ari4kava.generated.actions.*;
import uz.murodjon.ari4kava.generated.actions.requests.*;
import uz.murodjon.ari4kava.generated.models.Module;
import uz.murodjon.ari4kava.generated.models.*;
import uz.murodjon.ari4kava.generated.ari_10_0_0.actions.*;
import uz.murodjon.ari4kava.generated.ari_10_0_0.actions.requests.*;
import uz.murodjon.ari4kava.generated.ari_10_0_0.models.*;

public class BridgesAddChannelPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements BridgesAddChannelPostRequest {
  private String bridgeId;
  private String channel;
  private String role;
  private Boolean absorbDTMF;
  private Boolean mute;
  private Boolean inhibitConnectedLineUpdates;

  public BridgesAddChannelPostRequest_impl_ari_10_0_0(String bridgeId, String channel) {
    this.bridgeId = bridgeId;
    this.channel = channel;
  }

  public BridgesAddChannelPostRequest setBridgeId(String bridgeId) {
    this.bridgeId = bridgeId;
    return this;
  }

  public BridgesAddChannelPostRequest setChannel(String channel) {
    this.channel = channel;
    return this;
  }

  public BridgesAddChannelPostRequest setRole(String role) {
    this.role = role;
    return this;
  }

  public BridgesAddChannelPostRequest setAbsorbDTMF(boolean absorbDTMF) {
    this.absorbDTMF = absorbDTMF;
    return this;
  }

  public BridgesAddChannelPostRequest setMute(boolean mute) {
    this.mute = mute;
    return this;
  }

  public BridgesAddChannelPostRequest setInhibitConnectedLineUpdates(
      boolean inhibitConnectedLineUpdates) {
    this.inhibitConnectedLineUpdates = inhibitConnectedLineUpdates;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/bridges/" + encodeUrlPart(bridgeId) + "/addChannel", "POST");
    ariRequest.addParamQuery(HttpParam.build("channel", channel));
    ariRequest.addParamQuery(HttpParam.build("role", role));
    ariRequest.addParamQuery(HttpParam.build("absorbDTMF", absorbDTMF));
    ariRequest.addParamQuery(HttpParam.build("mute", mute));
    ariRequest.addParamQuery(
        HttpParam.build("inhibitConnectedLineUpdates", inhibitConnectedLineUpdates));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Channel not found"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Bridge not found"));
    ariRequest.addErrorResponse(
        HttpResponse.build(409, "Bridge not in Stasis application; Channel currently recording"));
    ariRequest.addErrorResponse(HttpResponse.build(422, "Channel not in Stasis application"));
    return ariRequest;
  }

  public void execute() throws RestException {
    httpActionSync(build());
  }

  public void execute(AriCallback<Void> callback) {
    httpActionAsync(build(), callback);
  }

  /* No missing signatures from interface */

}

