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

public class PlaybacksControlPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements PlaybacksControlPostRequest {
  private String playbackId;
  private String operation;

  public PlaybacksControlPostRequest_impl_ari_10_0_0(String playbackId, String operation) {
    this.playbackId = playbackId;
    this.operation = operation;
  }

  public PlaybacksControlPostRequest setPlaybackId(String playbackId) {
    this.playbackId = playbackId;
    return this;
  }

  public PlaybacksControlPostRequest setOperation(String operation) {
    this.operation = operation;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/playbacks/" + encodeUrlPart(playbackId) + "/control", "POST");
    ariRequest.addParamQuery(HttpParam.build("operation", operation));
    ariRequest.addErrorResponse(
        HttpResponse.build(400, "The provided operation parameter was invalid"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "The playback cannot be found"));
    ariRequest.addErrorResponse(
        HttpResponse.build(
            409, "The operation cannot be performed in the playback's current state"));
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

