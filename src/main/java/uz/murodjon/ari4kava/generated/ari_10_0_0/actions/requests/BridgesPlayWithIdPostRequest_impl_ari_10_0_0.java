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

public class BridgesPlayWithIdPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements BridgesPlayWithIdPostRequest {
  private String bridgeId;
  private String playbackId;
  private String media;
  private String lang;
  private Integer offsetms;
  private Integer skipms;

  public BridgesPlayWithIdPostRequest_impl_ari_10_0_0(
      String bridgeId, String playbackId, String media) {
    this.bridgeId = bridgeId;
    this.playbackId = playbackId;
    this.media = media;
  }

  public BridgesPlayWithIdPostRequest setBridgeId(String bridgeId) {
    this.bridgeId = bridgeId;
    return this;
  }

  public BridgesPlayWithIdPostRequest setPlaybackId(String playbackId) {
    this.playbackId = playbackId;
    return this;
  }

  public BridgesPlayWithIdPostRequest setMedia(String media) {
    this.media = media;
    return this;
  }

  public BridgesPlayWithIdPostRequest setLang(String lang) {
    this.lang = lang;
    return this;
  }

  public BridgesPlayWithIdPostRequest setOffsetms(int offsetms) {
    this.offsetms = offsetms;
    return this;
  }

  public BridgesPlayWithIdPostRequest setSkipms(int skipms) {
    this.skipms = skipms;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest(
            "/bridges/" + encodeUrlPart(bridgeId) + "/play/" + encodeUrlPart(playbackId) + "",
            "POST");
    ariRequest.addParamQuery(HttpParam.build("media", media));
    ariRequest.addParamQuery(HttpParam.build("lang", lang));
    ariRequest.addParamQuery(HttpParam.build("offsetms", offsetms));
    ariRequest.addParamQuery(HttpParam.build("skipms", skipms));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Bridge not found"));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Bridge not in a Stasis application"));
    return ariRequest;
  }

  public Playback execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Playback_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Playback> callback) {
    httpActionAsync(build(), callback, Playback_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

