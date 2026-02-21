package beans;

import java.util.Objects;

public class Register {
  private int regId;
  private String name;
  private String email;
  private String pass;
  private long mobile;
  private String address;
  private String roleName;
public Register() {
	super();
	// TODO Auto-generated constructor stub
}
public Register(int regId, String name, String email, String pass, long mobile, String address, String roleName) {
	super();
	this.regId = regId;
	this.name = name;
	this.email = email;
	this.pass = pass;
	this.mobile = mobile;
	this.address = address;
	this.roleName = roleName;
}
@Override
public int hashCode() {
	return Objects.hash(address, email, mobile, name, pass, regId, roleName);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Register other = (Register) obj;
	return Objects.equals(address, other.address) && Objects.equals(email, other.email) && mobile == other.mobile
			&& Objects.equals(name, other.name) && Objects.equals(pass, other.pass) && regId == other.regId
			&& Objects.equals(roleName, other.roleName);
}
@Override
public String toString() {
	return "Register [regId=" + regId + ", name=" + name + ", email=" + email + ", pass=" + pass + ", mobile=" + mobile
			+ ", address=" + address + ", roleName=" + roleName + "]";
}
public int getRegId() {
	return regId;
}
public void setRegId(int regId) {
	this.regId = regId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getPass() {
	return pass;
}
public void setPass(String pass) {
	this.pass = pass;
}
public long getMobile() {
	return mobile;
}
public void setMobile(long mobile) {
	this.mobile = mobile;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getRoleName() {
	return roleName;
}
public void setRoleName(String roleName) {
	this.roleName = roleName;
}
} 
