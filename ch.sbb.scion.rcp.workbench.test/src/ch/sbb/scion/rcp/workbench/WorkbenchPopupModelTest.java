package ch.sbb.scion.rcp.workbench;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Modifier;
import java.util.Map;

import org.junit.jupiter.api.Test;

class WorkbenchPopupModelTest {

  @Test
  void size_builderShouldProvideValuesViaFluentGettersAndToString() {
    var size = WorkbenchPopupSize.builder().width("100px").height("200px").build();

    assertEquals("100px", size.width());
    assertEquals("200px", size.height());
    assertTrue(size.toString().contains("width=100px"));
    assertTrue(size.toString().contains("height=200px"));
  }

  @Test
  void origin_builderShouldProvideValuesViaFluentGettersAndToString() {
    var origin = WorkbenchPopupOrigin.builder().x(1).y(2).top(3).right(4).bottom(5).left(6).width(7).height(8).build();

    assertEquals(1, origin.x());
    assertEquals(2, origin.y());
    assertEquals(3, origin.top());
    assertEquals(4, origin.right());
    assertEquals(5, origin.bottom());
    assertEquals(6, origin.left());
    assertEquals(7, origin.width());
    assertEquals(8, origin.height());
    assertTrue(origin.toString().contains("right=4"));
    assertTrue(origin.toString().contains("height=8"));
  }

  @Test
  void config_builderShouldProvideValuesViaFluentGettersAndToString() {
    var anchor = WorkbenchPopupOrigin.builder().x(1).build();
    var config = WorkbenchPopupConfig.builder().anchor(anchor).params(Map.of("key", "value")).closeOnEscape(Boolean.TRUE)
        .closeOnFocusLost(Boolean.FALSE).viewId("view-1").build();

    assertEquals(anchor, config.anchor());
    assertEquals(Map.of("key", "value"), config.params());
    assertEquals(Boolean.TRUE, config.closeOnEscape());
    assertEquals(Boolean.FALSE, config.closeOnFocusLost());
    assertEquals("view-1", config.viewId());
    assertTrue(config.toString().contains("viewId=view-1"));
  }

  @Test
  void models_shouldHavePublicNoArgsConstructorWithNullFields() throws Exception {
    assertNull(WorkbenchPopupSize.class.getConstructor().newInstance().width());
    assertNull(WorkbenchPopupOrigin.class.getConstructor().newInstance().x());
    assertNull(WorkbenchPopupConfig.class.getConstructor().newInstance().viewId());
  }

  @Test
  void models_shouldHavePublicBuilderFactory() throws Exception {
    for (var type : new Class<?>[] { WorkbenchPopupSize.class, WorkbenchPopupOrigin.class, WorkbenchPopupConfig.class }) {
      var method = type.getMethod("builder");
      assertTrue(Modifier.isStatic(method.getModifiers()));
      assertNotNull(method.invoke(null));
    }
  }

}
