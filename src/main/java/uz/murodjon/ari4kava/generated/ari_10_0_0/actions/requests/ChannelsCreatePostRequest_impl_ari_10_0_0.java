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

public class ChannelsCreatePostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsCreatePostRequest {
  private String endpoint;
  private String app;
  private String appArgs;
  private String channelId;
  private String otherChannelId;
  private String originator;
  private String formats;
  private Map<String, String> variables;

  public ChannelsCreatePostRequest_impl_ari_10_0_0(String endpoint, String app) {
    this.endpoint = endpoint;
    this.app = app;
  }

  public ChannelsCreatePostRequest setEndpoint(String endpoint) {
    this.endpoint = endpoint;
    return this;
  }

  public ChannelsCreatePostRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public ChannelsCreatePostRequest setAppArgs(String appArgs) {
    this.appArgs = appArgs;
    return this;
  }

  public ChannelsCreatePostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsCreatePostRequest setOtherChannelId(String otherChannelId) {
    this.otherChannelId = otherChannelId;
    return this;
  }

  public ChannelsCreatePostRequest setOriginator(String originator) {
    this.originator = originator;
    return this;
  }

  public ChannelsCreatePostRequest setFormats(String formats) {
    this.formats = formats;
    return this;
  }

  public ChannelsCreatePostRequest setVariables(Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public ChannelsCreatePostRequest addVariables(String key, String value) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, value);
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/channels/create", "POST");
    ariRequest.addParamQuery(HttpParam.build("endpoint", endpoint));
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.addParamQuery(HttpParam.build("appArgs", appArgs));
    ariRequest.addParamQuery(HttpParam.build("channelId", channelId));
    ariRequest.addParamQuery(HttpParam.build("otherChannelId", otherChannelId));
    ariRequest.addParamQuery(HttpParam.build("originator", originator));
    ariRequest.addParamQuery(HttpParam.build("formats", formats));
    ariRequest.setBodyField("variables", variables);
    ariRequest.addErrorResponse(
        HttpResponse.build(409, "Channel with given unique ID already exists."));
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

