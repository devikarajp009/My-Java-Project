package oopsmethod;
class School{
	private int studentid;
	private int studentmark;
	private int studentgrade;
	
	public int getStudentid() {
		return studentid;
	}
	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}
	public int getStudentmark() {
		return studentmark;
	}
	public void setStudentmark(int studentmark) {
		this.studentmark = studentmark;
	}
	public int getStudentgrade() {
		return studentgrade;
	}
	public void setStudentgrade(int studentgrade) {
		this.studentgrade = studentgrade;
	}
	
}
public class Encapsulationpg {

	public static void main(String[] args) {
		//Encapsulation
		School ob=new School();
		ob.setStudentid(001);
		ob.getStudentid();
		System.out.println("Studentid :"+ob.getStudentid());
       
	}	
}
