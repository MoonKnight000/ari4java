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

public class ChannelsHangupDeleteRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsHangupDeleteRequest {
  private String channelId;
  private String reason_code;
  private String reason;

  public ChannelsHangupDeleteRequest_impl_ari_10_0_0(String channelId) {
    this.channelId = channelId;
  }

  public ChannelsHangupDeleteRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsHangupDeleteRequest setReason_code(String reason_code) {
    this.reason_code = reason_code;
    return this;
  }

  public ChannelsHangupDeleteRequest setReason(String reason) {
    this.reason = reason;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/channels/" + encodeUrlPart(channelId) + "", "DELETE");
    ariRequest.addParamQuery(HttpParam.build("reason_code", reason_code));
    ariRequest.addParamQuery(HttpParam.build("reason", reason));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Invalid reason for hangup provided"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel not found"));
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

