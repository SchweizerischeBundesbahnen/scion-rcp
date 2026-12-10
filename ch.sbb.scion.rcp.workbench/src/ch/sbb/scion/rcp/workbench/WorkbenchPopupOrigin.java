package ch.sbb.scion.rcp.workbench;

/**
 * A union of coordinates expressed with respect to the parent shell of the Eclipse dialog that contains the popup.
 */
public class WorkbenchPopupOrigin {
  private Integer x;
  private Integer y;
  private Integer top;
  private Integer right;
  private Integer bottom;
  private Integer left;
  private Integer width;
  private Integer height;

  public static class WorkbenchPopupOriginBuilder {
    private Integer x;
    private Integer y;
    private Integer top;
    private Integer right;
    private Integer bottom;
    private Integer left;
    private Integer width;
    private Integer height;

    WorkbenchPopupOriginBuilder() {
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder x(Integer x) {
      this.x = x;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder y(Integer y) {
      this.y = y;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder top(Integer top) {
      this.top = top;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder right(Integer right) {
      this.right = right;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder bottom(Integer bottom) {
      this.bottom = bottom;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder left(Integer left) {
      this.left = left;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder width(Integer width) {
      this.width = width;
      return this;
    }

    public WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder height(Integer height) {
      this.height = height;
      return this;
    }

    public WorkbenchPopupOrigin build() {
      return new WorkbenchPopupOrigin(this.x, this.y, this.top, this.right, this.bottom, this.left, this.width, this.height);
    }

    @Override
    public String toString() {
      return "WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder(x=" + this.x + ", y=" + this.y + ", top=" + this.top + ", right=" + this.right + ", bottom=" + this.bottom + ", left=" + this.left + ", width=" + this.width + ", height=" + this.height + ")";
    }
  }

  public static WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder builder() {
    return new WorkbenchPopupOrigin.WorkbenchPopupOriginBuilder();
  }

  public Integer x() {
    return this.x;
  }

  public Integer y() {
    return this.y;
  }

  public Integer top() {
    return this.top;
  }

  public Integer right() {
    return this.right;
  }

  public Integer bottom() {
    return this.bottom;
  }

  public Integer left() {
    return this.left;
  }

  public Integer width() {
    return this.width;
  }

  public Integer height() {
    return this.height;
  }

  public WorkbenchPopupOrigin() {
  }

  private WorkbenchPopupOrigin(Integer x, Integer y, Integer top, Integer right, Integer bottom, Integer left, Integer width, Integer height) {
    this.x = x;
    this.y = y;
    this.top = top;
    this.right = right;
    this.bottom = bottom;
    this.left = left;
    this.width = width;
    this.height = height;
  }

  @Override
  public String toString() {
    return "WorkbenchPopupOrigin(x=" + this.x() + ", y=" + this.y() + ", top=" + this.top() + ", right=" + this.right() + ", bottom=" + this.bottom() + ", left=" + this.left() + ", width=" + this.width() + ", height=" + this.height() + ")";
  }
}
