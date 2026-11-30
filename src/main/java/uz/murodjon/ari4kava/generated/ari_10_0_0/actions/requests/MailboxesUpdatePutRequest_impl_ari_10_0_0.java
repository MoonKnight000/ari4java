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

public class MailboxesUpdatePutRequest_impl_ari_10_0_0 extends BaseAriAction
    implements MailboxesUpdatePutRequest {
  private String mailboxName;
  private Integer oldMessages;
  private Integer newMessages;

  public MailboxesUpdatePutRequest_impl_ari_10_0_0(
      String mailboxName, Integer oldMessages, Integer newMessages) {
    this.mailboxName = mailboxName;
    this.oldMessages = oldMessages;
    this.newMessages = newMessages;
  }

  public MailboxesUpdatePutRequest setMailboxName(String mailboxName) {
    this.mailboxName = mailboxName;
    return this;
  }

  public MailboxesUpdatePutRequest setOldMessages(int oldMessages) {
    this.oldMessages = oldMessages;
    return this;
  }

  public MailboxesUpdatePutRequest setNewMessages(int newMessages) {
    this.newMessages = newMessages;
    return this;
  }

  private AriRequest build() {
    AriRequest ariRequest = new AriRequest("/mailboxes/" + encodeUrlPart(mailboxName) + "", "PUT");
    ariRequest.addParamQuery(HttpParam.build("oldMessages", oldMessages));
    ariRequest.addParamQuery(HttpParam.build("newMessages", newMessages));
    ariRequest.addErrorResponse(HttpResponse.build(404, "Mailbox not found"));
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

