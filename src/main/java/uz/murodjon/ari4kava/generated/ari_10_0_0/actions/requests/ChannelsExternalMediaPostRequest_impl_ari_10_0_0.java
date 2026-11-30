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

public class ChannelsExternalMediaPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsExternalMediaPostRequest {
  private String channelId;
  private String app;
  private Map<String, String> variables;
  private String external_host;
  private String encapsulation;
  private String transport;
  private String connection_type;
  private String format;
  private String direction;
  private String data;

  public ChannelsExternalMediaPostRequest_impl_ari_10_0_0(
      String app, String external_host, String format) {
    this.app = app;
    this.external_host = external_host;
    this.format = format;
  }

  public ChannelsExternalMediaPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsExternalMediaPostRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public ChannelsExternalMediaPostRequest setVariables(Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public ChannelsExternalMediaPostRequest addVariables(String key, String value) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, value);
    return this;
  }

  public ChannelsExternalMediaPostRequest setExternal_host(String external_host) {
    this.external_host = external_host;
    return this;
  }

  public ChannelsExternalMediaPostRequest setEncapsulation(String encapsulation) {
    this.encapsulation = encapsulation;
    return this;
  }

  public ChannelsExternalMediaPostRequest setTransport(String transport) {
    this.transport = transport;
    return this;
  }

  public ChannelsExternalMediaPostRequest setConnection_type(String connection_type) {
    this.connection_type = connection_type;
    return this;
  }

  public ChannelsExternalMediaPostRequest setFormat(String format) {
    this.format = format;
    return this;
  }

  public ChannelsExternalMediaPostRequest setDirection(String direction) {
    this.direction = direction;
    return this;
  }

  public ChannelsExternalMediaPostRequest setData(String data) {
    this.data = data;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/channels/externalMedia", "POST");
    ariRequest.addParamQuery(HttpParam.build("channelId", channelId));
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.setBodyField("variables", variables);
    ariRequest.addParamQuery(HttpParam.build("external_host", external_host));
    ariRequest.addParamQuery(HttpParam.build("encapsulation", encapsulation));
    ariRequest.addParamQuery(HttpParam.build("transport", transport));
    ariRequest.addParamQuery(HttpParam.build("connection_type", connection_type));
    ariRequest.addParamQuery(HttpParam.build("format", format));
    ariRequest.addParamQuery(HttpParam.build("direction", direction));
    ariRequest.addParamQuery(HttpParam.build("data", data));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Invalid parameters"));
    ariRequest.addErrorResponse(
        HttpResponse.build(
            409, "Channel is not in a Stasis application; Channel is already bridged"));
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

