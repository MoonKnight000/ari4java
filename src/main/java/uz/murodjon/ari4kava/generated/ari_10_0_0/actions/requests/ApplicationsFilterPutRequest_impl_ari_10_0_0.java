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

public class ApplicationsFilterPutRequest_impl_ari_10_0_0 extends BaseAriAction
    implements ApplicationsFilterPutRequest {
  private String applicationName;
  private Object filter;

  public ApplicationsFilterPutRequest_impl_ari_10_0_0(String applicationName) {
    this.applicationName = applicationName;
  }

  public ApplicationsFilterPutRequest setApplicationName(String applicationName) {
    this.applicationName = applicationName;
    return this;
  }

  public ApplicationsFilterPutRequest setFilter(Object filter) {
    this.filter = filter;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/applications/" + encodeUrlPart(applicationName) + "/eventFilter", "PUT");
    ariRequest.setBodyField("filter", filter);
    ariRequest.addErrorResponse(HttpResponse.build(400, "Bad request."));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Application does not exist."));
    return ariRequest;
  }

  public Application execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Application_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Application> callback) {
    httpActionAsync(build(), callback, Application_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

