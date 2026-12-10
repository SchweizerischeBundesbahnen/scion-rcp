package ch.sbb.scion.rcp.microfrontend.model;

/**
 * @see <a href="https://scion-microfrontend-platform-api.vercel.app/classes/HostConfig.html">HostConfig</a>
 */
public class HostConfig {
  /**
   * Symbolic name of the host. If not set, 'host' is used as the symbolic name of the host. The symbolic name must be unique and contain
   * only lowercase alphanumeric characters and hyphens.
   */
  private String symbolicName;
  /**
   * The manifest of the host. The manifest can be passed either as an {@link Manifest object literal} or specified as a URL to be loaded
   * over the network. Providing a manifest lets the host contribute capabilities or declare intentions.
   */
  private Object manifest;
  /**
   * Controls whether the host can interact with private capabilities of other micro applications. By default, scope check is enabled.
   * Disabling scope check is strongly discouraged.
   */
  private Boolean scopeCheckDisabled;
  /**
   * Controls whether the host can interact with the capabilities of other apps without having to declare respective intentions. By default,
   * intention check is enabled. Disabling intention check is strongly discouraged.
   */
  private Boolean intentionCheckDisabled;
  /**
   * Controls whether the host can register and unregister intentions dynamically at runtime. By default, this API is disabled. Enabling
   * this API is strongly discouraged.
   */
  private Boolean intentionRegisterApiDisabled;
  /**
   * Maximum time (in milliseconds) that the platform waits to receive dispatch confirmation for messages sent by the host until rejecting
   * the publishing Promise. By default, a timeout of 10s is used.
   */
  private Long messageDeliveryTimeout;

  public static class HostConfigBuilder {
    private String symbolicName;
    private Object manifest;
    private Boolean scopeCheckDisabled;
    private Boolean intentionCheckDisabled;
    private Boolean intentionRegisterApiDisabled;
    private Long messageDeliveryTimeout;

    HostConfigBuilder() {
    }

    /**
     * Symbolic name of the host. If not set, 'host' is used as the symbolic name of the host. The symbolic name must be unique and contain
     * only lowercase alphanumeric characters and hyphens.
     */
    public HostConfig.HostConfigBuilder symbolicName(String symbolicName) {
      this.symbolicName = symbolicName;
      return this;
    }

    /**
     * The manifest of the host. The manifest can be passed either as an {@link Manifest object literal} or specified as a URL to be loaded
     * over the network. Providing a manifest lets the host contribute capabilities or declare intentions.
     */
    public HostConfig.HostConfigBuilder manifest(Object manifest) {
      this.manifest = manifest;
      return this;
    }

    /**
     * Controls whether the host can interact with private capabilities of other micro applications. By default, scope check is enabled.
     * Disabling scope check is strongly discouraged.
     */
    public HostConfig.HostConfigBuilder scopeCheckDisabled(Boolean scopeCheckDisabled) {
      this.scopeCheckDisabled = scopeCheckDisabled;
      return this;
    }

    /**
     * Controls whether the host can interact with the capabilities of other apps without having to declare respective intentions. By default,
     * intention check is enabled. Disabling intention check is strongly discouraged.
     */
    public HostConfig.HostConfigBuilder intentionCheckDisabled(Boolean intentionCheckDisabled) {
      this.intentionCheckDisabled = intentionCheckDisabled;
      return this;
    }

    /**
     * Controls whether the host can register and unregister intentions dynamically at runtime. By default, this API is disabled. Enabling
     * this API is strongly discouraged.
     */
    public HostConfig.HostConfigBuilder intentionRegisterApiDisabled(Boolean intentionRegisterApiDisabled) {
      this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
      return this;
    }

    /**
     * Maximum time (in milliseconds) that the platform waits to receive dispatch confirmation for messages sent by the host until rejecting
     * the publishing Promise. By default, a timeout of 10s is used.
     */
    public HostConfig.HostConfigBuilder messageDeliveryTimeout(Long messageDeliveryTimeout) {
      this.messageDeliveryTimeout = messageDeliveryTimeout;
      return this;
    }

    public HostConfig build() {
      return new HostConfig(this.symbolicName, this.manifest, this.scopeCheckDisabled, this.intentionCheckDisabled, this.intentionRegisterApiDisabled, this.messageDeliveryTimeout);
    }

    @Override
    public String toString() {
      return "HostConfig.HostConfigBuilder(symbolicName=" + this.symbolicName + ", manifest=" + this.manifest + ", scopeCheckDisabled=" + this.scopeCheckDisabled + ", intentionCheckDisabled=" + this.intentionCheckDisabled + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled + ", messageDeliveryTimeout=" + this.messageDeliveryTimeout + ")";
    }
  }

  public static HostConfig.HostConfigBuilder builder() {
    return new HostConfig.HostConfigBuilder();
  }

  /**
   * Symbolic name of the host. If not set, 'host' is used as the symbolic name of the host. The symbolic name must be unique and contain
   * only lowercase alphanumeric characters and hyphens.
   */
  public String symbolicName() {
    return this.symbolicName;
  }

  /**
   * The manifest of the host. The manifest can be passed either as an {@link Manifest object literal} or specified as a URL to be loaded
   * over the network. Providing a manifest lets the host contribute capabilities or declare intentions.
   */
  public Object manifest() {
    return this.manifest;
  }

  /**
   * Controls whether the host can interact with private capabilities of other micro applications. By default, scope check is enabled.
   * Disabling scope check is strongly discouraged.
   */
  public Boolean scopeCheckDisabled() {
    return this.scopeCheckDisabled;
  }

  /**
   * Controls whether the host can interact with the capabilities of other apps without having to declare respective intentions. By default,
   * intention check is enabled. Disabling intention check is strongly discouraged.
   */
  public Boolean intentionCheckDisabled() {
    return this.intentionCheckDisabled;
  }

  /**
   * Controls whether the host can register and unregister intentions dynamically at runtime. By default, this API is disabled. Enabling
   * this API is strongly discouraged.
   */
  public Boolean intentionRegisterApiDisabled() {
    return this.intentionRegisterApiDisabled;
  }

  /**
   * Maximum time (in milliseconds) that the platform waits to receive dispatch confirmation for messages sent by the host until rejecting
   * the publishing Promise. By default, a timeout of 10s is used.
   */
  public Long messageDeliveryTimeout() {
    return this.messageDeliveryTimeout;
  }

  public HostConfig() {
  }

  public HostConfig(String symbolicName, Object manifest, Boolean scopeCheckDisabled, Boolean intentionCheckDisabled, Boolean intentionRegisterApiDisabled, Long messageDeliveryTimeout) {
    this.symbolicName = symbolicName;
    this.manifest = manifest;
    this.scopeCheckDisabled = scopeCheckDisabled;
    this.intentionCheckDisabled = intentionCheckDisabled;
    this.intentionRegisterApiDisabled = intentionRegisterApiDisabled;
    this.messageDeliveryTimeout = messageDeliveryTimeout;
  }

  @Override
  public String toString() {
    return "HostConfig(symbolicName=" + this.symbolicName() + ", manifest=" + this.manifest() + ", scopeCheckDisabled=" + this.scopeCheckDisabled() + ", intentionCheckDisabled=" + this.intentionCheckDisabled() + ", intentionRegisterApiDisabled=" + this.intentionRegisterApiDisabled() + ", messageDeliveryTimeout=" + this.messageDeliveryTimeout() + ")";
  }
}
