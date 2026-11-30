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
 * Notification that a channel has left a Stasis application. Defined in file: events.json Generated
 * by: Model
 */
public class StasisEnd_impl_ari_10_0_0 extends Event_impl_ari_10_0_0
    implements StasisEnd, java.io.Serializable {
  private static final long serialVersionUID = 1L;
  private Channel channel;

  public Channel getChannel() {
    return channel;
  }

  @JsonDeserialize(as = Channel_impl_ari_10_0_0.class)
  public void setChannel(Channel val) {
    channel = val;
  }

  /* No missing signatures from interface */

}

