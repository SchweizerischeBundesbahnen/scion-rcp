package ch.sbb.scion.rcp.microfrontend.model;

import java.util.Map;

/**
 * @see "https://scion-microfrontend-platform-api.vercel.app/interfaces/NavigationOptions.html"
 */
public class NavigationOptions {
  /**
   * Specifies the routing target. If not specifying an outlet and if navigating in the context of an outlet, that outlet will be used as
   * the navigation target, or the primary outlet otherwise.
   */
  private String outlet;
  /**
   * Specifies the base URL to resolve a relative url. If not specified, the current window location is used to resolve a relative path.<br>
   * <br>
   * Note that this property has no effect if navigating via intent
   */
  private String relativeTo;
  /**
   * Specifies the parameters that, if navigating via URL, are used to substitute named URL parameters or that are passed along with the
   * intent if navigating via intent.
   */
  private Map<String, ?> params;
  /**
   * Instructs the router to push a state to the browser's session history stack, allowing the user to use the back button to navigate back
   * in the outlet. By default, this behavior is disabled.
   */
  private Boolean pushStateToSessionHistoryStack;

  public static class NavigationOptionsBuilder {
    private String outlet;
    private String relativeTo;
    private Map<String, ?> params;
    private Boolean pushStateToSessionHistoryStack;

    NavigationOptionsBuilder() {
    }

    /**
     * Specifies the routing target. If not specifying an outlet and if navigating in the context of an outlet, that outlet will be used as
     * the navigation target, or the primary outlet otherwise.
     */
    public NavigationOptions.NavigationOptionsBuilder outlet(String outlet) {
      this.outlet = outlet;
      return this;
    }

    /**
     * Specifies the base URL to resolve a relative url. If not specified, the current window location is used to resolve a relative path.<br>
     * <br>
     * Note that this property has no effect if navigating via intent
     */
    public NavigationOptions.NavigationOptionsBuilder relativeTo(String relativeTo) {
      this.relativeTo = relativeTo;
      return this;
    }

    /**
     * Specifies the parameters that, if navigating via URL, are used to substitute named URL parameters or that are passed along with the
     * intent if navigating via intent.
     */
    public NavigationOptions.NavigationOptionsBuilder params(Map<String, ?> params) {
      this.params = params;
      return this;
    }

    /**
     * Instructs the router to push a state to the browser's session history stack, allowing the user to use the back button to navigate back
     * in the outlet. By default, this behavior is disabled.
     */
    public NavigationOptions.NavigationOptionsBuilder pushStateToSessionHistoryStack(Boolean pushStateToSessionHistoryStack) {
      this.pushStateToSessionHistoryStack = pushStateToSessionHistoryStack;
      return this;
    }

    public NavigationOptions build() {
      return new NavigationOptions(this.outlet, this.relativeTo, this.params, this.pushStateToSessionHistoryStack);
    }

    @Override
    public String toString() {
      return "NavigationOptions.NavigationOptionsBuilder(outlet=" + this.outlet + ", relativeTo=" + this.relativeTo + ", params=" + this.params + ", pushStateToSessionHistoryStack=" + this.pushStateToSessionHistoryStack + ")";
    }
  }

  public static NavigationOptions.NavigationOptionsBuilder builder() {
    return new NavigationOptions.NavigationOptionsBuilder();
  }

  /**
   * Specifies the routing target. If not specifying an outlet and if navigating in the context of an outlet, that outlet will be used as
   * the navigation target, or the primary outlet otherwise.
   */
  public String outlet() {
    return this.outlet;
  }

  /**
   * Specifies the base URL to resolve a relative url. If not specified, the current window location is used to resolve a relative path.<br>
   * <br>
   * Note that this property has no effect if navigating via intent
   */
  public String relativeTo() {
    return this.relativeTo;
  }

  /**
   * Specifies the parameters that, if navigating via URL, are used to substitute named URL parameters or that are passed along with the
   * intent if navigating via intent.
   */
  public Map<String, ?> params() {
    return this.params;
  }

  /**
   * Instructs the router to push a state to the browser's session history stack, allowing the user to use the back button to navigate back
   * in the outlet. By default, this behavior is disabled.
   */
  public Boolean pushStateToSessionHistoryStack() {
    return this.pushStateToSessionHistoryStack;
  }

  public NavigationOptions() {
  }

  public NavigationOptions(String outlet, String relativeTo, Map<String, ?> params, Boolean pushStateToSessionHistoryStack) {
    this.outlet = outlet;
    this.relativeTo = relativeTo;
    this.params = params;
    this.pushStateToSessionHistoryStack = pushStateToSessionHistoryStack;
  }

  @Override
  public String toString() {
    return "NavigationOptions(outlet=" + this.outlet() + ", relativeTo=" + this.relativeTo() + ", params=" + this.params() + ", pushStateToSessionHistoryStack=" + this.pushStateToSessionHistoryStack() + ")";
  }
}
