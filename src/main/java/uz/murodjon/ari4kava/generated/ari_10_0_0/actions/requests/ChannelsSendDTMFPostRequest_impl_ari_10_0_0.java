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

public class ChannelsSendDTMFPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsSendDTMFPostRequest {
  private String channelId;
  private String dtmf;
  private Integer before;
  private Integer between;
  private Integer duration;
  private Integer after;

  public ChannelsSendDTMFPostRequest_impl_ari_10_0_0(String channelId) {
    this.channelId = channelId;
  }

  public ChannelsSendDTMFPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsSendDTMFPostRequest setDtmf(String dtmf) {
    this.dtmf = dtmf;
    return this;
  }

  public ChannelsSendDTMFPostRequest setBefore(int before) {
    this.before = before;
    return this;
  }

  public ChannelsSendDTMFPostRequest setBetween(int between) {
    this.between = between;
    return this;
  }

  public ChannelsSendDTMFPostRequest setDuration(int duration) {
    this.duration = duration;
    return this;
  }

  public ChannelsSendDTMFPostRequest setAfter(int after) {
    this.after = after;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/channels/" + encodeUrlPart(channelId) + "/dtmf", "POST");
    ariRequest.addParamQuery(HttpParam.build("dtmf", dtmf));
    ariRequest.addParamQuery(HttpParam.build("before", before));
    ariRequest.addParamQuery(HttpParam.build("between", between));
    ariRequest.addParamQuery(HttpParam.build("duration", duration));
    ariRequest.addParamQuery(HttpParam.build("after", after));
    ariRequest.addErrorResponse(HttpResponse.build(400, "DTMF is required"));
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

