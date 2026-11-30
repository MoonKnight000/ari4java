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

public class RecordingsCopyStoredPostRequest_impl_ari_10_0_0 extends BaseAriAction
    implements RecordingsCopyStoredPostRequest {
  private String recordingName;
  private String destinationRecordingName;

  public RecordingsCopyStoredPostRequest_impl_ari_10_0_0(
      String recordingName, String destinationRecordingName) {
    this.recordingName = recordingName;
    this.destinationRecordingName = destinationRecordingName;
  }

  public RecordingsCopyStoredPostRequest setRecordingName(String recordingName) {
    this.recordingName = recordingName;
    return this;
  }

  public RecordingsCopyStoredPostRequest setDestinationRecordingName(
      String destinationRecordingName) {
    this.destinationRecordingName = destinationRecordingName;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest =
        new AriRequest("/recordings/stored/" + encodeUrlPart(recordingName) + "/copy", "POST");
    ariRequest.addParamQuery(HttpParam.build("destinationRecordingName", destinationRecordingName));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Recording not found"));
    ariRequest.addErrorResponse(
        HttpResponse.build(409, "A recording with the same name already exists on the system"));
    return ariRequest;
  }

  public StoredRecording execute() throws RestException {
    String json = httpActionSync(build());
    return deserializeJson(json, StoredRecording_impl_ari_10_0_0.class);
  }

  public void execute(AriCallback<StoredRecording> callback) {
    httpActionAsync(build(), callback, StoredRecording_impl_ari_10_0_0.class);
  }

  /* No missing signatures from interface */

}

