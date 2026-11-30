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

public class ChannelsSetChannelVarPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsSetChannelVarPostRequest {
  private String channelId;
  private String variable;
  private String value;

  public ChannelsSetChannelVarPostRequest_impl_ari_10_0_0(String channelId, String variable) {
    this.channelId = channelId;
    this.variable = variable;
  }

  public ChannelsSetChannelVarPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsSetChannelVarPostRequest setVariable(String variable) {
    this.variable = variable;
    return this;
  }

  public ChannelsSetChannelVarPostRequest setValue(String value) {
    this.value = value;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/channels/" + encodeUrlPart(channelId) + "/variable", "POST");
    ariRequest.addParamQuery(HttpParam.build("variable", variable));
    ariRequest.addParamQuery(HttpParam.build("value", value));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Missing variable parameter."));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel not found"));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Channel not in a Stasis application"));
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

