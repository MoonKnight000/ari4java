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

public class AsteriskDeleteObjectDeleteRequest_impl_ari_10_0_0 extends BaseAriAction
    implements AsteriskDeleteObjectDeleteRequest {
  private String configClass;
  private String objectType;
  private String id;

  public AsteriskDeleteObjectDeleteRequest_impl_ari_10_0_0(
      String configClass, String objectType, String id) {
    this.configClass = configClass;
    this.objectType = objectType;
    this.id = id;
  }

  public AsteriskDeleteObjectDeleteRequest setConfigClass(String configClass) {
    this.configClass = configClass;
    return this;
  }

  public AsteriskDeleteObjectDeleteRequest setObjectType(String objectType) {
    this.objectType = objectType;
    return this;
  }

  public AsteriskDeleteObjectDeleteRequest setId(String id) {
    this.id = id;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest(
            "/asterisk/config/dynamic/"
                + encodeUrlPart(configClass)
                + "/"
                + encodeUrlPart(objectType)
                + "/"
                + encodeUrlPart(id)
                + "",
            "DELETE");
    ariRequest.addErrorResponse(HttpResponse.build(403, "Could not delete object"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "{configClass|objectType|id} not found"));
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

