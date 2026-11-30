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

public class EventsUserEventPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements EventsUserEventPostRequest {
  private String eventName;
  private String application;
  private String source;
  private Map<String, String> variables;

  public EventsUserEventPostRequest_impl_ari_10_0_0(String eventName, String application) {
    this.eventName = eventName;
    this.application = application;
  }

  public EventsUserEventPostRequest setEventName(String eventName) {
    this.eventName = eventName;
    return this;
  }

  public EventsUserEventPostRequest setApplication(String application) {
    this.application = application;
    return this;
  }

  public EventsUserEventPostRequest setSource(String source) {
    this.source = source;
    return this;
  }

  public EventsUserEventPostRequest setVariables(Map<String, String> variables) {
    this.variables = variables;
    return this;
  }

  public EventsUserEventPostRequest addVariables(String key, String value) {
    if (this.variables == null) {
      this.variables = new HashMap<>();
    }
    this.variables.put(key, value);
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/events/user/" + encodeUrlPart(eventName) + "", "POST");
    ariRequest.addParamQuery(HttpParam.build("application", application));
    ariRequest.addParamQuery(HttpParam.build("source", source));
    ariRequest.setBodyField("variables", variables);
    ariRequest.addErrorResponse(HttpResponse.build(404, "Application does not exist."));
    ariRequest.addErrorResponse(HttpResponse.build(422, "Event source not found."));
    ariRequest.addErrorResponse(
        HttpResponse.build(400, "Invalid even tsource URI or userevent data."));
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

