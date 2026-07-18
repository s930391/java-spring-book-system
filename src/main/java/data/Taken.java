package data;

import lombok.Data;

@Data
public class Taken {

	private String sid;
	private String cid;

	public Taken(String studentId, String c) {
		// TODO Auto-generated constructor stub
		this.sid = studentId;
		this.cid = c;
	}

	public Taken() {
		// TODO Auto-generated constructor stub
	}

	public String getSid() {
		return sid;
	}

	public void setSid(String sid) {
		this.sid = sid;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

}
