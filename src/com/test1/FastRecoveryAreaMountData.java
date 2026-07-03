package com.test1;

public class FastRecoveryAreaMountData {
	private String fraStorageMountCode;
	private String fraStorageMountName;
	private String localMethodology;
	private String tradeMethodology;
	private String shortDescription;
	private String multiFastRecoveryAreaMountOption;
	private String fraStorageMountConditions;
	private Integer uploadVersion;
	private String launchMethodology;
	private String status;

	public FastRecoveryAreaMountData() {

	}

	public FastRecoveryAreaMountData(String fraStorageMountCode, String fraStorageMountName, String localMethodology,
			String tradeMethodology, String shortDescription, String multiFastRecoveryAreaMountOption,
			String fraStorageMountConditions, Integer uploadVersion, String launchMethodology, String status) {
		super();
		this.fraStorageMountCode = fraStorageMountCode;
		this.fraStorageMountName = fraStorageMountName;
		this.localMethodology = localMethodology;
		this.tradeMethodology = tradeMethodology;
		this.shortDescription = shortDescription;
		this.multiFastRecoveryAreaMountOption = multiFastRecoveryAreaMountOption;
		this.fraStorageMountConditions = fraStorageMountConditions;
		this.uploadVersion = uploadVersion;
		this.launchMethodology = launchMethodology;
		this.status = status;
	}

	public String getFraStorageMountCode() {
		return fraStorageMountCode;
	}

	public void setFraStorageMountCode(String fraStorageMountCode) {
		this.fraStorageMountCode = fraStorageMountCode;
	}

	public String getFraStorageMountName() {
		return fraStorageMountName;
	}

	public void setFraStorageMountName(String fraStorageMountName) {
		this.fraStorageMountName = fraStorageMountName;
	}

	public String getLocalMethodology() {
		return localMethodology;
	}

	public void setLocalMethodology(String localMethodology) {
		this.localMethodology = localMethodology;
	}

	public String getTradeMethodology() {
		return tradeMethodology;
	}

	public void setTradeMethodology(String tradeMethodology) {
		this.tradeMethodology = tradeMethodology;
	}

	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
	}

	public String getMultiFastRecoveryAreaMountOption() {
		return multiFastRecoveryAreaMountOption;
	}

	public void setMultiFastRecoveryAreaMountOption(String multiFastRecoveryAreaMountOption) {
		this.multiFastRecoveryAreaMountOption = multiFastRecoveryAreaMountOption;
	}

	public String getFraStorageMountConditions() {
		return fraStorageMountConditions;
	}

	public void setFraStorageMountConditions(String fraStorageMountConditions) {
		this.fraStorageMountConditions = fraStorageMountConditions;
	}

	public Integer getUploadVersion() {
		return uploadVersion;
	}

	public void setUploadVersion(Integer uploadVersion) {
		this.uploadVersion = uploadVersion;
	}

	public String getLaunchMethodology() {
		return launchMethodology;
	}

	public void setLaunchMethodology(String launchMethodology) {
		this.launchMethodology = launchMethodology;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}
