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

public class RecordingsGetLiveGetRequest_impl_ari_10_0_0 extends BaseAriAction
    implements RecordingsGetLiveGetRequest {
  private String recordingName;

  public RecordingsGetLiveGetRequest_impl_ari_10_0_0(String recordingName) {
    this.recordingName = recordingName;
  }

  public RecordingsGetLiveGetRequest setRecordingName(String recordingName) {
    this.recordingName = recordingName;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/recordings/live/" + encodeUrlPart(recordingName) + "", "GET");
    ariRequest.addErrorResponse(HttpResponse.build(404, "Recording not found"));
    return ariRequest;
  }

  public LiveRecording execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, LiveRecording_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<LiveRecording> callback) {
    httpActionAsync(build(), callback, LiveRecording_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

