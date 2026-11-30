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

public class AsteriskUnloadModuleDeleteRequest_impl_ari_10_0_0 extends BaseAriAction
    implements AsteriskUnloadModuleDeleteRequest {
  private String moduleName;

  public AsteriskUnloadModuleDeleteRequest_impl_ari_10_0_0(String moduleName) {
    this.moduleName = moduleName;
  }

  public AsteriskUnloadModuleDeleteRequest setModuleName(String moduleName) {
    this.moduleName = moduleName;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/asterisk/modules/" + encodeUrlPart(moduleName) + "", "DELETE");
    ariRequest.addErrorResponse(HttpResponse.build(404, "Module not found in running modules."));
    ariRequest.addErrorResponse(HttpResponse.build(409, "Module could not be unloaded."));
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

