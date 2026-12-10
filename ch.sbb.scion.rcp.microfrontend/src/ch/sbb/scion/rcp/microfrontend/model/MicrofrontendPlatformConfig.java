package ch.sbb.scion.rcp.microfrontend.model;

import java.util.List;

/**
 * @see <a href=
 *      "https://scion-microfrontend-platform-api.vercel.app/classes/MicrofrontendPlatformConfig.html">MicrofrontendPlatformConfig</a>
 */
public class MicrofrontendPlatformConfig {
  /**
   * Lists the micro applications able to connect to the platform to interact with other micro applications.
   */
  private List<ApplicationConfig> applications;
  /**
   * Configures the interaction of the host application with the platform. As with micro applications, you can provide a manifest for the
   * host, allowing the host to contribute capabilities and declare intentions.
   */
  private HostConfig host;
  /**
   * Controls whether the Activator API is enabled. Activating the Activator API enables micro applications to contribute `activator`
   * microfrontends. Activator microfrontends are loaded at platform startup for the entire lifecycle of the platform. An activator is a
   * startup hook for micro applications to initialize or register message or intent handlers to provide functionality. By default, this API
   * is enabled.
   */
  private Boolean activatorApiDisabled;
  /**
   * Maximum time (in milliseconds) that the platform waits until the manifest of an application is loaded. You can set a different timeout
   * per application via {@link ApplicationConfig#manifestLoadTimeout}. If not set, by default, the browser's HTTP fetch timeout applies.
   * Consider setting this timeout if, for example, a web application firewall delays the responses of unavailable applications.
   */
  private Long manifestLoadTimeout;
  /**
   * Maximum time (in milliseconds) for each application to signal readiness. If specified and activating an application takes longer, the
   * host logs an error and continues startup. Has no effect for applications which provide no activator(s) or are not configured to signal
   * readiness. You can set a different timeout per application via {@link ApplicationConfig#activatorLoadTimeout}. By default, no timeout
   * is set, meaning that if an app fails to signal readiness, e.g., due to an error, that app would block the host startup process
   * indefinitely. It is therefore recommended to specify a timeout accordingly.
   */
  private Long activatorLoadTimeout;
  /**
   * Interval (in seconds) at which connected clients must send a heartbeat to indicate connectivity to the host. By default, if not set, a
   * heartbeat interval of 60s is used.
   */
  private Long heartbeatInterval;
  /**
   * Defines user-defined properties which can be read by micro applications via <code>PlatformPropertyService</code>.
   */
  private Properties properties;

  public static class MicrofrontendPlatformConfigBuilder {
    private List<ApplicationConfig> applications;
    private HostConfig host;
    private Boolean activatorApiDisabled;
    private Long manifestLoadTimeout;
    private Long activatorLoadTimeout;
    private Long heartbeatInterval;
    private Properties properties;

    MicrofrontendPlatformConfigBuilder() {
    }

    /**
     * Lists the micro applications able to connect to the platform to interact with other micro applications.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder applications(List<ApplicationConfig> applications) {
      this.applications = applications;
      return this;
    }

    /**
     * Configures the interaction of the host application with the platform. As with micro applications, you can provide a manifest for the
     * host, allowing the host to contribute capabilities and declare intentions.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder host(HostConfig host) {
      this.host = host;
      return this;
    }

    /**
     * Controls whether the Activator API is enabled. Activating the Activator API enables micro applications to contribute `activator`
     * microfrontends. Activator microfrontends are loaded at platform startup for the entire lifecycle of the platform. An activator is a
     * startup hook for micro applications to initialize or register message or intent handlers to provide functionality. By default, this API
     * is enabled.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder activatorApiDisabled(Boolean activatorApiDisabled) {
      this.activatorApiDisabled = activatorApiDisabled;
      return this;
    }

    /**
     * Maximum time (in milliseconds) that the platform waits until the manifest of an application is loaded. You can set a different timeout
     * per application via {@link ApplicationConfig#manifestLoadTimeout}. If not set, by default, the browser's HTTP fetch timeout applies.
     * Consider setting this timeout if, for example, a web application firewall delays the responses of unavailable applications.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder manifestLoadTimeout(Long manifestLoadTimeout) {
      this.manifestLoadTimeout = manifestLoadTimeout;
      return this;
    }

    /**
     * Maximum time (in milliseconds) for each application to signal readiness. If specified and activating an application takes longer, the
     * host logs an error and continues startup. Has no effect for applications which provide no activator(s) or are not configured to signal
     * readiness. You can set a different timeout per application via {@link ApplicationConfig#activatorLoadTimeout}. By default, no timeout
     * is set, meaning that if an app fails to signal readiness, e.g., due to an error, that app would block the host startup process
     * indefinitely. It is therefore recommended to specify a timeout accordingly.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder activatorLoadTimeout(Long activatorLoadTimeout) {
      this.activatorLoadTimeout = activatorLoadTimeout;
      return this;
    }

    /**
     * Interval (in seconds) at which connected clients must send a heartbeat to indicate connectivity to the host. By default, if not set, a
     * heartbeat interval of 60s is used.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder heartbeatInterval(Long heartbeatInterval) {
      this.heartbeatInterval = heartbeatInterval;
      return this;
    }

    /**
     * Defines user-defined properties which can be read by micro applications via <code>PlatformPropertyService</code>.
     */
    public MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder properties(Properties properties) {
      this.properties = properties;
      return this;
    }

    public MicrofrontendPlatformConfig build() {
      return new MicrofrontendPlatformConfig(this.applications, this.host, this.activatorApiDisabled, this.manifestLoadTimeout, this.activatorLoadTimeout, this.heartbeatInterval, this.properties);
    }

    @Override
    public String toString() {
      return "MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder(applications=" + this.applications + ", host=" + this.host + ", activatorApiDisabled=" + this.activatorApiDisabled + ", manifestLoadTimeout=" + this.manifestLoadTimeout + ", activatorLoadTimeout=" + this.activatorLoadTimeout + ", heartbeatInterval=" + this.heartbeatInterval + ", properties=" + this.properties + ")";
    }
  }

  public static MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder builder() {
    return new MicrofrontendPlatformConfig.MicrofrontendPlatformConfigBuilder();
  }

  /**
   * Lists the micro applications able to connect to the platform to interact with other micro applications.
   */
  public List<ApplicationConfig> applications() {
    return this.applications;
  }

  /**
   * Configures the interaction of the host application with the platform. As with micro applications, you can provide a manifest for the
   * host, allowing the host to contribute capabilities and declare intentions.
   */
  public HostConfig host() {
    return this.host;
  }

  /**
   * Controls whether the Activator API is enabled. Activating the Activator API enables micro applications to contribute `activator`
   * microfrontends. Activator microfrontends are loaded at platform startup for the entire lifecycle of the platform. An activator is a
   * startup hook for micro applications to initialize or register message or intent handlers to provide functionality. By default, this API
   * is enabled.
   */
  public Boolean activatorApiDisabled() {
    return this.activatorApiDisabled;
  }

  /**
   * Maximum time (in milliseconds) that the platform waits until the manifest of an application is loaded. You can set a different timeout
   * per application via {@link ApplicationConfig#manifestLoadTimeout}. If not set, by default, the browser's HTTP fetch timeout applies.
   * Consider setting this timeout if, for example, a web application firewall delays the responses of unavailable applications.
   */
  public Long manifestLoadTimeout() {
    return this.manifestLoadTimeout;
  }

  /**
   * Maximum time (in milliseconds) for each application to signal readiness. If specified and activating an application takes longer, the
   * host logs an error and continues startup. Has no effect for applications which provide no activator(s) or are not configured to signal
   * readiness. You can set a different timeout per application via {@link ApplicationConfig#activatorLoadTimeout}. By default, no timeout
   * is set, meaning that if an app fails to signal readiness, e.g., due to an error, that app would block the host startup process
   * indefinitely. It is therefore recommended to specify a timeout accordingly.
   */
  public Long activatorLoadTimeout() {
    return this.activatorLoadTimeout;
  }

  /**
   * Interval (in seconds) at which connected clients must send a heartbeat to indicate connectivity to the host. By default, if not set, a
   * heartbeat interval of 60s is used.
   */
  public Long heartbeatInterval() {
    return this.heartbeatInterval;
  }

  /**
   * Defines user-defined properties which can be read by micro applications via <code>PlatformPropertyService</code>.
   */
  public Properties properties() {
    return this.properties;
  }

  public MicrofrontendPlatformConfig() {
  }

  public MicrofrontendPlatformConfig(List<ApplicationConfig> applications, HostConfig host, Boolean activatorApiDisabled, Long manifestLoadTimeout, Long activatorLoadTimeout, Long heartbeatInterval, Properties properties) {
    this.applications = applications;
    this.host = host;
    this.activatorApiDisabled = activatorApiDisabled;
    this.manifestLoadTimeout = manifestLoadTimeout;
    this.activatorLoadTimeout = activatorLoadTimeout;
    this.heartbeatInterval = heartbeatInterval;
    this.properties = properties;
  }

  @Override
  public String toString() {
    return "MicrofrontendPlatformConfig(applications=" + this.applications() + ", host=" + this.host() + ", activatorApiDisabled=" + this.activatorApiDisabled() + ", manifestLoadTimeout=" + this.manifestLoadTimeout() + ", activatorLoadTimeout=" + this.activatorLoadTimeout() + ", heartbeatInterval=" + this.heartbeatInterval() + ", properties=" + this.properties() + ")";
  }
}
