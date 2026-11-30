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

public class BridgesRemoveChannelPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements BridgesRemoveChannelPostRequest {
  private String bridgeId;
  private String channel;

  public BridgesRemoveChannelPostRequest_impl_ari_10_0_0(String bridgeId, String channel) {
    this.bridgeId = bridgeId;
    this.channel = channel;
  }

  public BridgesRemoveChannelPostRequest setBridgeId(String bridgeId) {
    this.bridgeId = bridgeId;
    return this;
  }

  public BridgesRemoveChannelPostRequest setChannel(String channel) {
    this.channel = channel;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/bridges/" + encodeUrlPart(bridgeId) + "/removeChannel", "POST");
    ariRequest.addParamQuery(HttpParam.build("channel", channel));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Channel not found"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Bridge not found"));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Bridge not in Stasis application"));
    ariRequest.addErrorResponse(HttpResponse.build(422, "Channel not in this bridge"));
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

