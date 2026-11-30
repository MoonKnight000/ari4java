package uz.murodjon.ari4kava;

// ----------------------------------------------------
//      THIS CLASS WAS GENERATED AUTOMATICALLY
//               PLEASE DO NOT EDIT
//    Generated on: Thu Jan 22 12:46:26 SAST 2026
// ----------------------------------------------------

import uz.murodjon.ari4kava.tools.ARIException;
import uz.murodjon.ari4kava.generated.AriBuilder;
import uz.murodjon.ari4kava.generated.ari_8_0_0.AriBuilder_impl_ari_8_0_0;
import uz.murodjon.ari4kava.generated.ari_10_0_0.AriBuilder_impl_ari_10_0_0;

public enum AriVersion {
  ARI_8_0_0("8.0.0", new AriBuilder_impl_ari_8_0_0()),
  ARI_10_0_0("10.0.0", new AriBuilder_impl_ari_10_0_0()),
  // Asterisk 24 keeps the ARI routes used by Robot Call. Reuse the 22 bindings for those operations.
  ARI_12_0_0("12.0.0", new AriBuilder_impl_ari_10_0_0()),
  IM_FEELING_LUCKY(null, null);

  final String versionString;
  final AriBuilder builder;

  AriVersion(String versionString, AriBuilder builder) {
    this.versionString = versionString;
    this.builder = builder;
  }

  public AriBuilder builder() {
    if (builder == null) {
      throw new IllegalArgumentException(
          "This version has no builder. Library error for " + this.name());
    } else {
      return builder;
    }
  }

  public String version() {
    return versionString;
  }

  public static AriVersion fromVersionString(String version) throws ARIException {
    for (AriVersion av : AriVersion.values()) {
      if (av.builder != null) {
        if (av.versionString.equalsIgnoreCase(version)) {
          return av;
        }
      }
    }
    throw new ARIException("Unsupported ARI version (expected Asterisk 20, 22 or 24 LTS): " + version);
  }
}

