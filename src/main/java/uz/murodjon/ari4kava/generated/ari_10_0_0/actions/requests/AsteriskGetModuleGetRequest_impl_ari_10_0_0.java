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

public class AsteriskGetModuleGetRequest_impl_ari_10_0_0 extends BaseAriAction
    implements AsteriskGetModuleGetRequest {
  private String moduleName;

  public AsteriskGetModuleGetRequest_impl_ari_10_0_0(String moduleName) {
    this.moduleName = moduleName;
  }

  public AsteriskGetModuleGetRequest setModuleName(String moduleName) {
    this.moduleName = moduleName;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/asterisk/modules/" + encodeUrlPart(moduleName) + "", "GET");
    ariRequest.addErrorResponse(
        HttpResponse.build(404, "Module could not be found in running modules."));
    ariRequest.addErrorResponse(
        HttpResponse.build(409, "Module information could not be retrieved."));
    return ariRequest;
  }

  public Module execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Module_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Module> callback) {
    httpActionAsync(build(), callback, Module_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

