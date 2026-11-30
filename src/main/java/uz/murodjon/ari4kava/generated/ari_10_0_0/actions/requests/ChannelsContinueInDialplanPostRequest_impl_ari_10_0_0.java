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

public class ChannelsContinueInDialplanPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsContinueInDialplanPostRequest {
  private String channelId;
  private String context;
  private String extension;
  private Integer priority;
  private String label;

  public ChannelsContinueInDialplanPostRequest_impl_ari_10_0_0(String channelId) {
    this.channelId = channelId;
  }

  public ChannelsContinueInDialplanPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsContinueInDialplanPostRequest setContext(String context) {
    this.context = context;
    return this;
  }

  public ChannelsContinueInDialplanPostRequest setExtension(String extension) {
    this.extension = extension;
    return this;
  }

  public ChannelsContinueInDialplanPostRequest setPriority(int priority) {
    this.priority = priority;
    return this;
  }

  public ChannelsContinueInDialplanPostRequest setLabel(String label) {
    this.label = label;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/channels/" + encodeUrlPart(channelId) + "/continue", "POST");
    ariRequest.addParamQuery(HttpParam.build("context", context));
    ariRequest.addParamQuery(HttpParam.build("extension", extension));
    ariRequest.addParamQuery(HttpParam.build("priority", priority));
    ariRequest.addParamQuery(HttpParam.build("label", label));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel not found"));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Channel not in a Stasis application"));
    ariRequest.addErrorResponse(HttpResponse.build(412, "Channel in invalid state"));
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

