package com.test1;

public class EntityNonManagedCasaDocs {
	private Integer casaDocIdentifier;
	private String entNonManagedAccountRefName;
	private String keyStoreOnBoarding;
	private String entNonManagedAccountTableName;
	private String unixLocAccount;
	private String db2LocAccount;
	private String entityState;

	public EntityNonManagedCasaDocs() {

	}

	public EntityNonManagedCasaDocs(Integer casaDocIdentifier, String entNonManagedAccountRefName,
			String keyStoreOnBoarding, String entNonManagedAccountTableName, String unixLocAccount,
			String db2LocAccount, String entityState) {
		super();
		this.casaDocIdentifier = casaDocIdentifier;
		this.entNonManagedAccountRefName = entNonManagedAccountRefName;
		this.keyStoreOnBoarding = keyStoreOnBoarding;
		this.entNonManagedAccountTableName = entNonManagedAccountTableName;
		this.unixLocAccount = unixLocAccount;
		this.db2LocAccount = db2LocAccount;
		this.entityState = entityState;
	}

	public Integer getCasaDocIdentifier() {
		return casaDocIdentifier;
	}

	public void setCasaDocIdentifier(Integer casaDocIdentifier) {
		this.casaDocIdentifier = casaDocIdentifier;
	}

	public String getEntNonManagedAccountRefName() {
		return entNonManagedAccountRefName;
	}

	public void setEntNonManagedAccountRefName(String entNonManagedAccountRefName) {
		this.entNonManagedAccountRefName = entNonManagedAccountRefName;
	}

	public String getKeyStoreOnBoarding() {
		return keyStoreOnBoarding;
	}

	public void setKeyStoreOnBoarding(String keyStoreOnBoarding) {
		this.keyStoreOnBoarding = keyStoreOnBoarding;
	}

	public String getEntNonManagedAccountTableName() {
		return entNonManagedAccountTableName;
	}

	public void setEntNonManagedAccountTableName(String entNonManagedAccountTableName) {
		this.entNonManagedAccountTableName = entNonManagedAccountTableName;
	}

	public String getUnixLocAccount() {
		return unixLocAccount;
	}

	public void setUnixLocAccount(String unixLocAccount) {
		this.unixLocAccount = unixLocAccount;
	}

	public String getDb2LocAccount() {
		return db2LocAccount;
	}

	public void setDb2LocAccount(String db2LocAccount) {
		this.db2LocAccount = db2LocAccount;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
