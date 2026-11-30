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

public class ChannelsPlayWithIdPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ChannelsPlayWithIdPostRequest {
  private String channelId;
  private String playbackId;
  private String media;
  private String lang;
  private Integer offsetms;
  private Integer skipms;

  public ChannelsPlayWithIdPostRequest_impl_ari_10_0_0(
      String channelId, String playbackId, String media) {
    this.channelId = channelId;
    this.playbackId = playbackId;
    this.media = media;
  }

  public ChannelsPlayWithIdPostRequest setChannelId(String channelId) {
    this.channelId = channelId;
    return this;
  }

  public ChannelsPlayWithIdPostRequest setPlaybackId(String playbackId) {
    this.playbackId = playbackId;
    return this;
  }

  public ChannelsPlayWithIdPostRequest setMedia(String media) {
    this.media = media;
    return this;
  }

  public ChannelsPlayWithIdPostRequest setLang(String lang) {
    this.lang = lang;
    return this;
  }

  public ChannelsPlayWithIdPostRequest setOffsetms(int offsetms) {
    this.offsetms = offsetms;
    return this;
  }

  public ChannelsPlayWithIdPostRequest setSkipms(int skipms) {
    this.skipms = skipms;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest(
            "/channels/" + encodeUrlPart(channelId) + "/play/" + encodeUrlPart(playbackId) + "",
            "POST");
    ariRequest.addParamQuery(HttpParam.build("media", media));
    ariRequest.addParamQuery(HttpParam.build("lang", lang));
    ariRequest.addParamQuery(HttpParam.build("offsetms", offsetms));
    ariRequest.addParamQuery(HttpParam.build("skipms", skipms));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Channel not found"));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Channel not in a Stasis application"));
    ariRequest.addErrorResponse(HttpResponse.build(412, "Channel in invalid state"));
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

