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

public class EventsEventWebsocketGetRequest_impl_ari_10_0_0 extends BaseAriAction
    implements EventsEventWebsocketGetRequest {
  private String app;
  private Boolean subscribeAll;

  public EventsEventWebsocketGetRequest_impl_ari_10_0_0(String app) {
    this.app = app;
  }

  public EventsEventWebsocketGetRequest setApp(String app) {
    this.app = app;
    return this;
  }

  public EventsEventWebsocketGetRequest setSubscribeAll(boolean subscribeAll) {
    this.subscribeAll = subscribeAll;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/events", "GET");
    ariRequest.addParamQuery(HttpParam.build("app", app));
    ariRequest.addParamQuery(HttpParam.build("subscribeAll", subscribeAll));
    ariRequest.setWsUpgrade(true);
    return ariRequest;
  }

  public Message execute() throws RestException {
    throw new RestException("No synchronous operation on WebSocket");
  }

  public void execute(AriCallback<Message> callback) {
    httpActionAsync(build(), callback, Message_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

