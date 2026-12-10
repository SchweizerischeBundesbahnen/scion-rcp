/*
 * Project: RCS - Rail Control System
 *
 * © Copyright by SBB AG, Alle Rechte vorbehalten
 */
package ch.sbb.scion.rcp.microfrontend.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import com.google.gson.Gson;

import ch.sbb.scion.rcp.microfrontend.internal.gson.GsonFactory;

/**
 * Characterizes the public API of the model classes (builder, fluent getters, toString, no-args constructor, Gson mapping) in a generic
 * way, so that it stays the same when the classes are modified (e.g. when Lombok is removed).
 */
class ModelClassesTest {

  private static final List<Class<?>> BUILDER_CLASSES = List.of(Application.class, ApplicationConfig.class, Capability.class,
      Capability.Metadata.class, Capability.ParamDefinition.class, HostConfig.class, Intent.class, Intention.class,
      Intention.Metadata.class, IntentMessage.class, IntentSelector.class, Manifest.class, ManifestObjectFilter.class,
      MicrofrontendPlatformConfig.class, NavigationOptions.class, TopicMessage.class);

  private static final List<Class<?>> NO_ARGS_CLASSES = Stream
      .concat(BUILDER_CLASSES.stream(), Stream.of(PublishOptions.class, RequestOptions.class)).toList();

  private final Gson gson = GsonFactory.create();

  @TestFactory
  Stream<DynamicTest> builder_shouldProvideValuesViaFluentGettersAndToString() {
    return BUILDER_CLASSES.stream().map(type -> DynamicTest.dynamicTest(type.getName(), () -> {
      var builder = type.getMethod("builder").invoke(null);
      var builderMethods = builderMethods(builder);
      assertTrue(!builderMethods.isEmpty(), "no builder methods found");

      var samples = new HashMap<String, Object>();
      for (var method : builderMethods) {
        var sample = createSample(method.getGenericParameterTypes()[0], method.getName());
        method.invoke(builder, sample);
        samples.put(method.getName(), sample);
      }
      var instance = builder.getClass().getMethod("build").invoke(builder);

      assertNotNull(instance);
      assertTrue(type.isInstance(instance));
      var text = instance.toString();
      for (var entry : samples.entrySet()) {
        assertEquals(entry.getValue(), type.getMethod(entry.getKey()).invoke(instance), entry.getKey());
        if (entry.getValue() instanceof String) {
          assertTrue(text.contains(entry.getKey() + "=" + entry.getValue()), entry.getKey() + " missing in " + text);
        }
      }
    }));
  }

  @TestFactory
  Stream<DynamicTest> noArgsConstructor_shouldExist() {
    return NO_ARGS_CLASSES.stream().map(type -> DynamicTest.dynamicTest(type.getName(), () -> {
      var constructor = type.getDeclaredConstructor();
      assertTrue(Modifier.isPublic(constructor.getModifiers()), "no-args constructor must be public");
    }));
  }

  @TestFactory
  Stream<DynamicTest> gson_shouldRoundTrip() {
    return BUILDER_CLASSES.stream().map(type -> DynamicTest.dynamicTest(type.getName(), () -> {
      var instance = createSample(type, "sample");

      var json = gson.toJson(instance);
      var copy = gson.fromJson(json, type);

      assertNotNull(copy);
      assertEquals(json, gson.toJson(copy));
    }));
  }

  private static List<Method> builderMethods(final Object builder) {
    var builderType = builder.getClass();
    return Stream.of(builderType.getDeclaredMethods())
        .filter(m -> Modifier.isPublic(m.getModifiers()) && !Modifier.isStatic(m.getModifiers()) && m.getParameterCount() == 1
            && m.getReturnType() == builderType)
        .peek(m -> m.setAccessible(true)).toList();
  }

  private static Object createSample(final Type type, final String hint) throws ReflectiveOperationException {
    if (type instanceof ParameterizedType parameterized) {
      var raw = (Class<?>) parameterized.getRawType();
      var args = parameterized.getActualTypeArguments();
      if (List.class.isAssignableFrom(raw)) {
        return new ArrayList<>(List.of(createSample(args[0], hint)));
      }
      if (Set.class.isAssignableFrom(raw)) {
        return new HashSet<>(Set.of(createSample(args[0], hint)));
      }
      return createSample(raw, hint);
    }
    if (type instanceof WildcardType wildcard) {
      return createSample(wildcard.getUpperBounds()[0], hint);
    }
    if (!(type instanceof Class<?> clazz)) {
      return "sample-" + hint; // type variable
    }

    if (clazz == String.class || clazz == Object.class) {
      return "sample-" + hint;
    }
    if (clazz == Boolean.class || clazz == boolean.class) {
      return Boolean.TRUE;
    }
    if (clazz == Long.class || clazz == long.class) {
      return Long.valueOf(42);
    }
    if (clazz == Integer.class || clazz == int.class) {
      return Integer.valueOf(42);
    }
    if (Map.class.isAssignableFrom(clazz)) {
      return new HashMap<>(Map.of("key-" + hint, "value-" + hint));
    }
    if (List.class.isAssignableFrom(clazz)) {
      return new ArrayList<>(List.of("sample-" + hint));
    }
    if (Set.class.isAssignableFrom(clazz)) {
      return new HashSet<>(Set.of("sample-" + hint));
    }
    if (clazz == Qualifier.class) {
      return new Qualifier().set("key-" + hint, "value-" + hint);
    }
    if (clazz == Properties.class) {
      return new Properties().set("key-" + hint, "value-" + hint);
    }
    if (clazz.isEnum()) {
      return clazz.getEnumConstants()[0];
    }

    return createModel(clazz);
  }

  private static Object createModel(final Class<?> clazz) throws ReflectiveOperationException {
    try {
      var builderFactory = clazz.getMethod("builder");
      var builder = builderFactory.invoke(null);
      for (var method : builderMethods(builder)) {
        method.invoke(builder, createSample(method.getGenericParameterTypes()[0], method.getName()));
      }
      return builder.getClass().getMethod("build").invoke(builder);
    }
    catch (NoSuchMethodException e) {
      var constructor = clazz.getDeclaredConstructor();
      constructor.setAccessible(true);
      return constructor.newInstance();
    }
    catch (InvocationTargetException e) {
      throw new IllegalStateException("Cannot create sample of " + clazz, e);
    }
  }

}
