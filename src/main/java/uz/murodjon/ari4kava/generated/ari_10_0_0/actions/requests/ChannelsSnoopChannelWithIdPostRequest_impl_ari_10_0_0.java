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

public class ChannelsSnoopChannelWithIdPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsSnoopChannelWithIdPostRequest {
  private String channelId;
  private String snoopId;
  private String spy;
  private String whisper;
  private String app;
  private String appArgs;

  public ChannelsSnoopChannelWithIdPostRequest_impl_ari_10_0_0(
      String channelId, String snoopId, String app) {
    this.channelId = channelId;
    this.snoopId = snoopId;
    this.app = app;
  }

  public ChannelsSnoopChannelWithIdPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsSnoopChannelWithIdPostRequest setSnoopId(String snoopId) {
    this.snoopId = snoopId;
    return this;
  }

  public ChannelsSnoopChannelWithIdPostRequest setSpy(String spy) {
    this.spy = spy;
    return this;
  }

  public ChannelsSnoopChannelWithIdPostRequest setWhisper(String whisper) {
    this.whisper = whisper;
    return this;
  }

  public ChannelsSnoopChannelWithIdPostRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public ChannelsSnoopChannelWithIdPostRequest setAppArgs(String appArgs) {
    this.appArgs = appArgs;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest(
            "/channels/" + encodeUrlPart(channelId) + "/snoop/" + encodeUrlPart(snoopId) + "",
            "POST");
    ariRequest.addParamQuery(HttpParam.build("spy", spy));
    ariRequest.addParamQuery(HttpParam.build("whisper", whisper));
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.addParamQuery(HttpParam.build("appArgs", appArgs));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Invalid parameters"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel not found"));
    return ariRequest;
  }

  public Channel execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Channel_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Channel> callback) {
    httpActionAsync(build(), callback, Channel_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

