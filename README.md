# ari4java

Java 21 client for the Asterisk REST Interface. The Java namespace is `uz.murodjon.ari4kava`.

Version detection accepts Asterisk 20, 22 and 24 LTS. The client uses the 22 bindings for the shared API operations on 24. Live call compatibility has yet to be verified against all three releases.

Build with `./gradlew build` on Linux or `gradlew.bat build` on Windows.

This project derives from [ari4java 0.18.0](https://github.com/ari4java/ari4java). See LICENSE for the upstream licensing terms.

## Additions over upstream
- `uz.murodjon.ari4kava.ami.AmiClient`: minimal AMI client (`reload(module)`, `executeCommand(cmd)`), no Spring.
- `CallControl`: bridge helpers plus hangup with reason, ring, DTMF, REFER, SIP header reads, endpoint presence, snoop,
  originate into Stasis and jitter buffer.
- Event and model fields the generated models do not declare are skipped silently.
