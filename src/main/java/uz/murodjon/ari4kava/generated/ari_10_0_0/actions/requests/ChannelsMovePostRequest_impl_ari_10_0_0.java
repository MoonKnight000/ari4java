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

public class ChannelsMovePostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsMovePostRequest {
  private String channelId;
  private String app;
  private String appArgs;

  public ChannelsMovePostRequest_impl_ari_10_0_0(String channelId, String app) {
    this.channelId = channelId;
    this.app = app;
  }

  public ChannelsMovePostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsMovePostRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public ChannelsMovePostRequest setAppArgs(String appArgs) {
    this.appArgs = appArgs;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/channels/" + encodeUrlPart(channelId) + "/move", "POST");
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.addParamQuery(HttpParam.build("appArgs", appArgs));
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

