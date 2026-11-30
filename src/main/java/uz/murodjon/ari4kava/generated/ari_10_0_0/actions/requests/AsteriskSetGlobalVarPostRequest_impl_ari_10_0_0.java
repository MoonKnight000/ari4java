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

public class AsteriskSetGlobalVarPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements AsteriskSetGlobalVarPostRequest {
  private String variable;
  private String value;

  public AsteriskSetGlobalVarPostRequest_impl_ari_10_0_0(String variable) {
    this.variable = variable;
  }

  public AsteriskSetGlobalVarPostRequest setVariable(String variable) {
    this.variable = variable;
    return this;
  }

  public AsteriskSetGlobalVarPostRequest setValue(String value) {
    this.value = value;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/asterisk/variable", "POST");
    ariRequest.addParamQuery(HttpParam.build("variable", variable));
    ariRequest.addParamQuery(HttpParam.build("value", value));
    ariRequest.addErrorResponse(HttpResponse.build(400, "Missing variable parameter."));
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

