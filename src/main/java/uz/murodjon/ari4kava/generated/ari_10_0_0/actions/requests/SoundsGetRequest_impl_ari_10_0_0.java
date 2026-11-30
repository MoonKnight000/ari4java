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

public class SoundsGetRequest_impl_ari_10_0_0 extends BaseAriAction implements SoundsGetRequest {
  private String soundId;

  public SoundsGetRequest_impl_ari_10_0_0(String soundId) {
    this.soundId = soundId;
  }

  public SoundsGetRequest setSoundId(String soundId) {
    this.soundId = soundId;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/sounds/" + encodeUrlPart(soundId) + "", "GET");
    return ariRequest;
  }

  public Sound execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, Sound_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<Sound> callback) {
    httpActionAsync(build(), callback, Sound_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

