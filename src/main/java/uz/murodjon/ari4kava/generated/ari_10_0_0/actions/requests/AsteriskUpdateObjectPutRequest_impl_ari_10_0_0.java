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

public class AsteriskUpdateObjectPutRequest_impl_ari_10_0_0 extends BaseAriAction
    implements AsteriskUpdateObjectPutRequest {
  private String configClass;
  private String objectType;
  private String id;
  private Map<String, String> fields;

  public AsteriskUpdateObjectPutRequest_impl_ari_10_0_0(
      String configClass, String objectType, String id) {
    this.configClass = configClass;
    this.objectType = objectType;
    this.id = id;
  }

  public AsteriskUpdateObjectPutRequest setConfigClass(String configClass) {
    this.configClass = configClass;
    return this;
  }

  public AsteriskUpdateObjectPutRequest setObjectType(String objectType) {
    this.objectType = objectType;
    return this;
  }

  public AsteriskUpdateObjectPutRequest setId(String id) {
    this.id = id;
    return this;
  }

  public AsteriskUpdateObjectPutRequest setFields(Map<String, String> fields) {
    this.fields = fields;
    return this;
  }

  public AsteriskUpdateObjectPutRequest addFields(String key, String value) {
    if (this.fields == null) {
      this.fields = new HashMap<>();
    }
    this.fields.put(key, value);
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
            "PUT");
    if (fields != null) {
      ariRequest.setBodyField(
          "fields",
          fields.entrySet().stream()
              .map(field -> Map.of("attribute", field.getKey(), "value", field.getValue()))
              .toList());
    }
    ariRequest.addErrorResponse(HttpResponse.build(400, "Bad request body"));
    ariRequest.addErrorResponse(HttpResponse.build(403, "Could not create or update object"));
    ariRequest.addErrorResponse(HttpResponse.build(404, "{configClass|objectType} not found"));
    return ariRequest;
  }

  public List<ConfigTuple> execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJsonAsAbstractList(
        json, new TypeReference<List<ConfigTuple_impl_ari_10_0_0>>() {});
  }

  public void execute(AriCallback<List<ConfigTuple>> callback) {
    httpActionAsync(build(), callback, new TypeReference<List<ConfigTuple_impl_ari_10_0_0>>() {});
  }

  /* No missing signatures from interface */

}

