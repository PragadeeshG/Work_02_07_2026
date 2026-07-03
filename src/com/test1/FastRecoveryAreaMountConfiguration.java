package com.test1;

public class FastRecoveryAreaMountConfiguration {
	private Integer fraConfigurationId;
	private String configurationOwner;
	private boolean activeFastRecoveryAreaMount;
	private Integer configurationTypeId;
	private String configurationType;
	private String configurationStatus;
	private Integer configurationDescription;
	private Integer relativeDependencies;
	private String parentMethodology;
	private Integer flushInterval;
	private String buildConditions;
	private String status;
	private String obsoleteConfigRemoval;

	public FastRecoveryAreaMountConfiguration() {

	}

	public FastRecoveryAreaMountConfiguration(Integer fraConfigurationId, String configurationOwner,
			boolean activeFastRecoveryAreaMount, Integer configurationTypeId, String configurationType,
			String configurationStatus, Integer configurationDescription, Integer relativeDependencies,
			String parentMethodology, Integer flushInterval, String buildConditions, String status,
			String obsoleteConfigRemoval) {
		super();
		this.fraConfigurationId = fraConfigurationId;
		this.configurationOwner = configurationOwner;
		this.activeFastRecoveryAreaMount = activeFastRecoveryAreaMount;
		this.configurationTypeId = configurationTypeId;
		this.configurationType = configurationType;
		this.configurationStatus = configurationStatus;
		this.configurationDescription = configurationDescription;
		this.relativeDependencies = relativeDependencies;
		this.parentMethodology = parentMethodology;
		this.flushInterval = flushInterval;
		this.buildConditions = buildConditions;
		this.status = status;
		this.obsoleteConfigRemoval = obsoleteConfigRemoval;
	}

	public Integer getFraConfigurationId() {
		return fraConfigurationId;
	}

	public void setFraConfigurationId(Integer fraConfigurationId) {
		this.fraConfigurationId = fraConfigurationId;
	}

	public String getConfigurationOwner() {
		return configurationOwner;
	}

	public void setConfigurationOwner(String configurationOwner) {
		this.configurationOwner = configurationOwner;
	}

	public boolean isActiveFastRecoveryAreaMount() {
		return activeFastRecoveryAreaMount;
	}

	public void setActiveFastRecoveryAreaMount(boolean activeFastRecoveryAreaMount) {
		this.activeFastRecoveryAreaMount = activeFastRecoveryAreaMount;
	}

	public Integer getConfigurationTypeId() {
		return configurationTypeId;
	}

	public void setConfigurationTypeId(Integer configurationTypeId) {
		this.configurationTypeId = configurationTypeId;
	}

	public String getConfigurationType() {
		return configurationType;
	}

	public void setConfigurationType(String configurationType) {
		this.configurationType = configurationType;
	}

	public String getConfigurationStatus() {
		return configurationStatus;
	}

	public void setConfigurationStatus(String configurationStatus) {
		this.configurationStatus = configurationStatus;
	}

	public Integer getConfigurationDescription() {
		return configurationDescription;
	}

	public void setConfigurationDescription(Integer configurationDescription) {
		this.configurationDescription = configurationDescription;
	}

	public Integer getRelativeDependencies() {
		return relativeDependencies;
	}

	public void setRelativeDependencies(Integer relativeDependencies) {
		this.relativeDependencies = relativeDependencies;
	}

	public String getParentMethodology() {
		return parentMethodology;
	}

	public void setParentMethodology(String parentMethodology) {
		this.parentMethodology = parentMethodology;
	}

	public Integer getFlushInterval() {
		return flushInterval;
	}

	public void setFlushInterval(Integer flushInterval) {
		this.flushInterval = flushInterval;
	}

	public String getBuildConditions() {
		return buildConditions;
	}

	public void setBuildConditions(String buildConditions) {
		this.buildConditions = buildConditions;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getObsoleteConfigRemoval() {
		return obsoleteConfigRemoval;
	}

	public void setObsoleteConfigRemoval(String obsoleteConfigRemoval) {
		this.obsoleteConfigRemoval = obsoleteConfigRemoval;
	}

}
