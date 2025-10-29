package com.test1;

public class MybatisNonManagedCasaDocs {
	private String mybatisCodeReference;
	private String clobTypeHandler;
	private String resultsetHandler;
	private String blobTypeHendler;
	private String timeToResponse;
	private String respStatus;
	private String propName;
	private String entityState;

	public MybatisNonManagedCasaDocs() {

	}

	public MybatisNonManagedCasaDocs(String mybatisCodeReference, String clobTypeHandler, String resultsetHandler,
			String blobTypeHendler, String timeToResponse, String respStatus, String propName, String entityState) {
		super();
		this.mybatisCodeReference = mybatisCodeReference;
		this.clobTypeHandler = clobTypeHandler;
		this.resultsetHandler = resultsetHandler;
		this.blobTypeHendler = blobTypeHendler;
		this.timeToResponse = timeToResponse;
		this.respStatus = respStatus;
		this.propName = propName;
		this.entityState = entityState;
	}

	public String getMybatisCodeReference() {
		return mybatisCodeReference;
	}

	public void setMybatisCodeReference(String mybatisCodeReference) {
		this.mybatisCodeReference = mybatisCodeReference;
	}

	public String getClobTypeHandler() {
		return clobTypeHandler;
	}

	public void setClobTypeHandler(String clobTypeHandler) {
		this.clobTypeHandler = clobTypeHandler;
	}

	public String getResultsetHandler() {
		return resultsetHandler;
	}

	public void setResultsetHandler(String resultsetHandler) {
		this.resultsetHandler = resultsetHandler;
	}

	public String getBlobTypeHendler() {
		return blobTypeHendler;
	}

	public void setBlobTypeHendler(String blobTypeHendler) {
		this.blobTypeHendler = blobTypeHendler;
	}

	public String getTimeToResponse() {
		return timeToResponse;
	}

	public void setTimeToResponse(String timeToResponse) {
		this.timeToResponse = timeToResponse;
	}

	public String getRespStatus() {
		return respStatus;
	}

	public void setRespStatus(String respStatus) {
		this.respStatus = respStatus;
	}

	public String getPropName() {
		return propName;
	}

	public void setPropName(String propName) {
		this.propName = propName;
	}

	public String getEntityState() {
		return entityState;
	}

	public void setEntityState(String entityState) {
		this.entityState = entityState;
	}

}
