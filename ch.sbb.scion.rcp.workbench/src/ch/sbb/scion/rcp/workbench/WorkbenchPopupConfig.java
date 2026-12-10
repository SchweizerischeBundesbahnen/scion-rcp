package ch.sbb.scion.rcp.workbench;

import java.util.Map;

/**
 * Configures the popup to display a microfrontend in an Eclipse dialog using the {@link IWorkbenchPopupService}
 */
public class WorkbenchPopupConfig {
  /**
   * Controls the initial location of the popup. Currently only a top left anchor is supported; i.e., the top and left fields of the anchor
   * specify the location of the top left corner of the Eclipse dialog in parent shell coordinates. The parent shell is the shell of the
   * view that the popup belongs to.
   */
  private WorkbenchPopupOrigin anchor;
  /**
   * Allows passing data to the popup microfrontend. The popup provider can declare mandatory and optional parameters. No additional
   * parameters may be included. Refer to the documentation of the capability for more information.
   */
  private Map<String, Object> params;
  /**
   * Indicates whether the popup should close if the escape key is pressed.
   */
  private Boolean closeOnEscape;
  /**
   * Indicates whether the popup should close if it loses focus.
   */
  private Boolean closeOnFocusLost;
  /**
   * Specifies the view the popup belongs to.
   */
  private String viewId;

  public static class WorkbenchPopupConfigBuilder {
    private WorkbenchPopupOrigin anchor;
    private Map<String, Object> params;
    private Boolean closeOnEscape;
    private Boolean closeOnFocusLost;
    private String viewId;

    WorkbenchPopupConfigBuilder() {
    }

    /**
     * Controls the initial location of the popup. Currently only a top left anchor is supported; i.e., the top and left fields of the anchor
     * specify the location of the top left corner of the Eclipse dialog in parent shell coordinates. The parent shell is the shell of the
     * view that the popup belongs to.
     */
    public WorkbenchPopupConfig.WorkbenchPopupConfigBuilder anchor(WorkbenchPopupOrigin anchor) {
      this.anchor = anchor;
      return this;
    }

    /**
     * Allows passing data to the popup microfrontend. The popup provider can declare mandatory and optional parameters. No additional
     * parameters may be included. Refer to the documentation of the capability for more information.
     */
    public WorkbenchPopupConfig.WorkbenchPopupConfigBuilder params(Map<String, Object> params) {
      this.params = params;
      return this;
    }

    /**
     * Indicates whether the popup should close if the escape key is pressed.
     */
    public WorkbenchPopupConfig.WorkbenchPopupConfigBuilder closeOnEscape(Boolean closeOnEscape) {
      this.closeOnEscape = closeOnEscape;
      return this;
    }

    /**
     * Indicates whether the popup should close if it loses focus.
     */
    public WorkbenchPopupConfig.WorkbenchPopupConfigBuilder closeOnFocusLost(Boolean closeOnFocusLost) {
      this.closeOnFocusLost = closeOnFocusLost;
      return this;
    }

    /**
     * Specifies the view the popup belongs to.
     */
    public WorkbenchPopupConfig.WorkbenchPopupConfigBuilder viewId(String viewId) {
      this.viewId = viewId;
      return this;
    }

    public WorkbenchPopupConfig build() {
      return new WorkbenchPopupConfig(this.anchor, this.params, this.closeOnEscape, this.closeOnFocusLost, this.viewId);
    }

    @Override
    public String toString() {
      return "WorkbenchPopupConfig.WorkbenchPopupConfigBuilder(anchor=" + this.anchor + ", params=" + this.params + ", closeOnEscape=" + this.closeOnEscape + ", closeOnFocusLost=" + this.closeOnFocusLost + ", viewId=" + this.viewId + ")";
    }
  }

  public static WorkbenchPopupConfig.WorkbenchPopupConfigBuilder builder() {
    return new WorkbenchPopupConfig.WorkbenchPopupConfigBuilder();
  }

  /**
   * Controls the initial location of the popup. Currently only a top left anchor is supported; i.e., the top and left fields of the anchor
   * specify the location of the top left corner of the Eclipse dialog in parent shell coordinates. The parent shell is the shell of the
   * view that the popup belongs to.
   */
  public WorkbenchPopupOrigin anchor() {
    return this.anchor;
  }

  /**
   * Allows passing data to the popup microfrontend. The popup provider can declare mandatory and optional parameters. No additional
   * parameters may be included. Refer to the documentation of the capability for more information.
   */
  public Map<String, Object> params() {
    return this.params;
  }

  /**
   * Indicates whether the popup should close if the escape key is pressed.
   */
  public Boolean closeOnEscape() {
    return this.closeOnEscape;
  }

  /**
   * Indicates whether the popup should close if it loses focus.
   */
  public Boolean closeOnFocusLost() {
    return this.closeOnFocusLost;
  }

  /**
   * Specifies the view the popup belongs to.
   */
  public String viewId() {
    return this.viewId;
  }

  public WorkbenchPopupConfig() {
  }

  private WorkbenchPopupConfig(WorkbenchPopupOrigin anchor, Map<String, Object> params, Boolean closeOnEscape, Boolean closeOnFocusLost, String viewId) {
    this.anchor = anchor;
    this.params = params;
    this.closeOnEscape = closeOnEscape;
    this.closeOnFocusLost = closeOnFocusLost;
    this.viewId = viewId;
  }

  @Override
  public String toString() {
    return "WorkbenchPopupConfig(anchor=" + this.anchor() + ", params=" + this.params() + ", closeOnEscape=" + this.closeOnEscape() + ", closeOnFocusLost=" + this.closeOnFocusLost() + ", viewId=" + this.viewId() + ")";
  }
}
