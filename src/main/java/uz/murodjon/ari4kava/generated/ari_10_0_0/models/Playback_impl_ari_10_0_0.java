package uz.murodjon.ari4kava.generated.ari_10_0_0.models;

// ----------------------------------------------------
//      THIS CLASS WAS GENERATED AUTOMATICALLY
//               PLEASE DO NOT EDIT
//    Generated on: Thu Jan 22 12:46:20 SAST 2026
// ----------------------------------------------------

import uz.murodjon.ari4kava.generated.models.*;
import uz.murodjon.ari4kava.generated.models.Module;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * Object representing the playback of media to a channel Defined in file: playbacks.json Generated
 * by: Model
 */
public class Playback_impl_ari_10_0_0 implements Playback, java.io.Serializable {
  private static final long serialVersionUID = 1L;
  private String id;

  public String getId() {
    return id;
  }

  @JsonDeserialize(as = String.class)
  public void setId(String val) {
    id = val;
  }

  private String language;

  public String getLanguage() {
    return language;
  }

  @JsonDeserialize(as = String.class)
  public void setLanguage(String val) {
    language = val;
  }

  private String media_uri;

  public String getMedia_uri() {
    return media_uri;
  }

  @JsonDeserialize(as = String.class)
  public void setMedia_uri(String val) {
    media_uri = val;
  }

  private String next_media_uri;

  public String getNext_media_uri() {
    return next_media_uri;
  }

  @JsonDeserialize(as = String.class)
  public void setNext_media_uri(String val) {
    next_media_uri = val;
  }

  private String state;

  public String getState() {
    return state;
  }

  @JsonDeserialize(as = String.class)
  public void setState(String val) {
    state = val;
  }

  private String target_uri;

  public String getTarget_uri() {
    return target_uri;
  }

  @JsonDeserialize(as = String.class)
  public void setTarget_uri(String val) {
    target_uri = val;
  }

  /* No missing signatures from interface */

  public String toString() {
    return "Playback[id=" + id + "]";
  }
}

