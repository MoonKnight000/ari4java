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

public class ChannelsOriginateWithIdPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsOriginateWithIdPostRequest {
  private String channelId;
  private String endpoint;
  private String extension;
  private String context;
  private Long priority;
  private String label;
  private String app;
  private String appArgs;
  private String callerId;
  private Integer timeout;
  private Map<String, String> variables;
  private String otherChannelId;
  private String originator;
  private String formats;

  public ChannelsOriginateWithIdPostRequest_impl_ari_10_0_0(String channelId, String endpoint) {
    this.channelId = channelId;
    this.endpoint = endpoint;
  }

  public ChannelsOriginateWithIdPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setEndpoint(String endpoint) {
    this.endpoint = endpoint;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setExtension(String extension) {
    this.extension = extension;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setContext(String context) {
    this.context = context;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setPriority(long priority) {
    this.priority = priority;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setLabel(String label) {
    this.label = label;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setAppArgs(String appArgs) {
    this.appArgs = appArgs;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setCallerId(String callerId) {
    this.callerId = callerId;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setTimeout(int timeout) {
    this.timeout = timeout;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setVariables(Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest addVariables(String key, String value) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, value);
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setOtherChannelId(String otherChannelId) {
    this.otherChannelId = otherChannelId;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setOriginator(String originator) {
    this.originator = originator;
    return this;
  }

  public ChannelsOriginateWithIdPostRequest setFormats(String formats) {
    this.formats = formats;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/channels/" + encodeUrlPart(channelId) + "", "POST");
    ariRequest.addParamQuery(HttpParam.build("endpoint", endpoint));
    ariRequest.addParamQuery(HttpParam.build("extension", extension));
    ariRequest.addParamQuery(HttpParam.build("context", context));
    ariRequest.addParamQuery(HttpParam.build("priority", priority));
    ariRequest.addParamQuery(HttpParam.build("label", label));
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.addParamQuery(HttpParam.build("appArgs", appArgs));
    ariRequest.addParamQuery(HttpParam.build("callerId", callerId));
    ariRequest.addParamQuery(HttpParam.build("timeout", timeout));
    ariRequest.setBodyField("variables", variables);
    ariRequest.addParamQuery(HttpParam.build("otherChannelId", otherChannelId));
    ariRequest.addParamQuery(HttpParam.build("originator", originator));
    ariRequest.addParamQuery(HttpParam.build("formats", formats));
    ariRequest.addErrorResponse(
        HttpResponse.build(400, "Invalid parameters for originating a channel."));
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

