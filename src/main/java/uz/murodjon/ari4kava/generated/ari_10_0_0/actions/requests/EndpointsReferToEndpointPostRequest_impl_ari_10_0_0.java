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

public class EndpointsReferToEndpointPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements EndpointsReferToEndpointPostRequest {
  private String tech;
  private String resource;
  private String from;
  private String refer_to;
  private Boolean to_self;
  private Map<String, String> variables;

  public EndpointsReferToEndpointPostRequest_impl_ari_10_0_0(String from, String refer_to) {
    this.from = from;
    this.refer_to = refer_to;
  }

  public EndpointsReferToEndpointPostRequest setTech(String tech) {
    this.tech = tech;
    return this;
  }

  public EndpointsReferToEndpointPostRequest setResource(String resource) {
    this.resource = resource;
    return this;
  }

  public EndpointsReferToEndpointPostRequest setFrom(String from) {
    this.from = from;
    return this;
  }

  public EndpointsReferToEndpointPostRequest setRefer_to(String refer_to) {
    this.refer_to = refer_to;
    return this;
  }

  public EndpointsReferToEndpointPostRequest setTo_self(boolean to_self) {
    this.to_self = to_self;
    return this;
  }

  public EndpointsReferToEndpointPostRequest setVariables(Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public EndpointsReferToEndpointPostRequest addVariables(String key, String value) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, value);
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest(
            "/endpoints/" + encodeUrlPart(tech) + "/" + encodeUrlPart(resource) + "/refer", "POST");
    ariRequest.addParamQuery(HttpParam.build("from", from));
    ariRequest.addParamQuery(HttpParam.build("refer_to", refer_to));
    ariRequest.addParamQuery(HttpParam.build("to_self", to_self));
    ariRequest.setBodyField("variables", variables);
    ariRequest.addErrorResponse(HttpResponse.build(400, "Invalid parameters for referring."));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Endpoint not found"));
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

