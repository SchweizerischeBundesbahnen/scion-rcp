/*
 * Project: RCS - Rail Control System
 *
 * © Copyright by SBB AG, Alle Rechte vorbehalten
 */
package ch.sbb.scion.rcp.microfrontend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Map;

import org.junit.jupiter.api.Test;

import com.google.gson.Gson;
import com.google.gson.JsonParser;

import ch.sbb.scion.rcp.microfrontend.internal.gson.GsonFactory;

/**
 * Pins the JSON representation of model classes as exchanged with the JavaScript side.
 */
class ModelJsonTest {

  private final Gson gson = GsonFactory.create();

  @Test
  void toJson_applicationConfig_shouldContainAllFieldsIncludingNulls() {
    var config = ApplicationConfig.builder().symbolicName("app").manifestUrl("http://localhost/manifest.json").build();

    assertJson("""
        {"symbolicName":"app","manifestUrl":"http://localhost/manifest.json","messageOrigin":null,"manifestLoadTimeout":null,
         "activatorLoadTimeout":null,"exclude":null,"scopeCheckDisabled":null,"intentionCheckDisabled":null,
         "intentionRegisterApiDisabled":null}""", config);
  }

  @Test
  void toJson_capability_shouldRenameIsPrivateToPrivate() {
    var capability = Capability.builder().type("microfrontend").qualifier(new Qualifier().set("entity", "person").set("count", 2))
        .isPrivate(Boolean.TRUE).build();

    assertJson("""
        {"type":"microfrontend","qualifier":{"entity":"person","count":2},"params":null,"private":true,"description":null,
         "properties":null,"metadata":null}""", capability);
  }

  @Test
  void fromJson_capability_shouldReadPrivateAndQualifier() {
    var capability = gson.fromJson("""
        {"type":"microfrontend","qualifier":{"entity":"person","flag":true},"private":false,
         "metadata":{"id":"1","appSymbolicName":"app"}}""", Capability.class);

    assertEquals("microfrontend", capability.type());
    assertEquals(Boolean.FALSE, capability.isPrivate());
    assertEquals(Map.of("entity", "person", "flag", Boolean.TRUE), capability.qualifier().entries());
    assertEquals("1", capability.metadata().id());
    assertEquals("app", capability.metadata().appSymbolicName());
    assertNull(capability.description());
  }

  @Test
  void toJson_publishOptions_shouldRenameIsRetainToRetain() {
    assertJson("{\"headers\":null,\"retain\":true}", new PublishOptions(true));
  }

  @Test
  void fromJson_topicMessage_shouldReadAllFields() {
    var message = gson.<TopicMessage<Object>> fromJson("""
        {"headers":{"k":"v"},"topic":"my/topic","body":"payload","params":{"id":"1"},"retain":true}""", TopicMessage.class);

    assertEquals(Map.of("k", "v"), message.headers());
    assertEquals("my/topic", message.topic());
    assertEquals("payload", message.body());
    assertEquals(Map.of("id", "1"), message.params());
    assertEquals(true, message.retain());
  }

  @Test
  void fromJson_intentMessage_shouldReadAllFields() {
    var message = gson.<IntentMessage<Object>> fromJson("""
        {"headers":{"k":"v"},"intent":{"type":"t","qualifier":{"a":"b"}},"body":"payload","capability":{"type":"t"}}""",
        IntentMessage.class);

    assertEquals(Map.of("k", "v"), message.headers());
    assertEquals("t", message.intent().type());
    assertEquals(Map.of("a", "b"), message.intent().qualifier().entries());
    assertEquals("payload", message.body());
    assertEquals("t", message.capability().type());
  }

  private void assertJson(final String expected, final Object actual) {
    assertEquals(JsonParser.parseString(expected), JsonParser.parseString(gson.toJson(actual)));
  }

}
