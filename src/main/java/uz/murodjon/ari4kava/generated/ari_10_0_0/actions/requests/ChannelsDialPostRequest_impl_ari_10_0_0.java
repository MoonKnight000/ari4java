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

public class ChannelsDialPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsDialPostRequest {
  private String channelId;
  private String caller;
  private Integer timeout;

  public ChannelsDialPostRequest_impl_ari_10_0_0(String channelId) {
    this.channelId = channelId;
  }

  public ChannelsDialPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsDialPostRequest setCaller(String caller) {
    this.caller = caller;
    return this;
  }

  public ChannelsDialPostRequest setTimeout(int timeout) {
    this.timeout = timeout;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/channels/" + encodeUrlPart(channelId) + "/dial", "POST");
    ariRequest.addParamQuery(HttpParam.build("caller", caller));
    ariRequest.addParamQuery(HttpParam.build("timeout", timeout));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel cannot be found."));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Channel cannot be dialed."));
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

