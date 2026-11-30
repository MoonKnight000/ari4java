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

public class SoundsListGetRequest_impl_ari_10_0_0 extends BaseAriAction
    implements SoundsListGetRequest {
  private String lang;
  private String format;

  public SoundsListGetRequest_impl_ari_10_0_0() {}

  public SoundsListGetRequest setLang(String lang) {
    this.lang = lang;
    return this;
  }

  public SoundsListGetRequest setFormat(String format) {
    this.format = format;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/sounds", "GET");
    ariRequest.addParamQuery(HttpParam.build("lang", lang));
    ariRequest.addParamQuery(HttpParam.build("format", format));
    return ariRequest;
  }

  public List<Sound> execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJsonAsAbstractList(json, new TypeReference<List<Sound_impl_ari_10_0_0>>() {});
  }

  public void execute(AriCallback<List<Sound>> callback) {
    httpActionAsync(build(), callback, new TypeReference<List<Sound_impl_ari_10_0_0>>() {});
  }

  /* No missing signatures from interface */

}

