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

public class BridgesCreatePostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements BridgesCreatePostRequest {
  private String type;
  private String bridgeId;
  private String name;

  public BridgesCreatePostRequest_impl_ari_10_0_0() {}

  public BridgesCreatePostRequest setType(String type) {
    this.type = type;
    return this;
  }

  public BridgesCreatePostRequest setBridgeId(String bridgeId) {
    this.bridgeId = bridgeId;
    return this;
  }

  public BridgesCreatePostRequest setName(String name) {
    this.name = name;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/bridges", "POST");
    ariRequest.addParamQuery(HttpParam.build("type", type));
    ariRequest.addParamQuery(HttpParam.build("bridgeId", bridgeId));
    ariRequest.addParamQuery(HttpParam.build("name", name));
    return ariRequest;
  }

  public Bridge execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Bridge_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Bridge> callback) {
    httpActionAsync(build(), callback, Bridge_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

