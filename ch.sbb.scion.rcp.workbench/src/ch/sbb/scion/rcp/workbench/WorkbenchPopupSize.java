package ch.sbb.scion.rcp.workbench;

/**
 * Represents the fixed size of a popup window. Currently, only width and height values are supported.
 */
public class WorkbenchPopupSize {
  /**
   * The fixed width of the popup window. Currently, only pixels are supported, e.g., 500px
   */
  private String width;
  /**
   * The fixed height of the popup window. Currently, only pixels are supported, e.g., 500px
   */
  private String height;

  public static class WorkbenchPopupSizeBuilder {
    private String width;
    private String height;

    WorkbenchPopupSizeBuilder() {
    }

    /**
     * The fixed width of the popup window. Currently, only pixels are supported, e.g., 500px
     */
    public WorkbenchPopupSize.WorkbenchPopupSizeBuilder width(String width) {
      this.width = width;
      return this;
    }

    /**
     * The fixed height of the popup window. Currently, only pixels are supported, e.g., 500px
     */
    public WorkbenchPopupSize.WorkbenchPopupSizeBuilder height(String height) {
      this.height = height;
      return this;
    }

    public WorkbenchPopupSize build() {
      return new WorkbenchPopupSize(this.width, this.height);
    }

    @Override
    public String toString() {
      return "WorkbenchPopupSize.WorkbenchPopupSizeBuilder(width=" + this.width + ", height=" + this.height + ")";
    }
  }

  public static WorkbenchPopupSize.WorkbenchPopupSizeBuilder builder() {
    return new WorkbenchPopupSize.WorkbenchPopupSizeBuilder();
  }

  /**
   * The fixed width of the popup window. Currently, only pixels are supported, e.g., 500px
   */
  public String width() {
    return this.width;
  }

  /**
   * The fixed height of the popup window. Currently, only pixels are supported, e.g., 500px
   */
  public String height() {
    return this.height;
  }

  public WorkbenchPopupSize() {
  }

  private WorkbenchPopupSize(String width, String height) {
    this.width = width;
    this.height = height;
  }

  @Override
  public String toString() {
    return "WorkbenchPopupSize(width=" + this.width() + ", height=" + this.height() + ")";
  }
}
