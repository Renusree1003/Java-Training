package hasARelation;

public class Task5 {
	static class principal{
		private String name;
		public void setName(String name) {
			this.name = name;
		}
		public String getName() {
			return name;
		}
		principal(){
			
		}
		principal(String name){
			this.name = name;
		}
	}
	
	static class school{
		private String sname;
		public void setSname(String sname) {
			this.sname = sname;
		}
		public String getSname() {
			return sname;
		}
		
		school(String sname){
			this.sname = sname;
		}
		school(){
			
		}
		
		principal p = new principal();
		public principal getPrincipal() {
			return p;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		school s = new school();
		s.getPrincipal().setName("renu");
		s.setSname("lpu");
		System.out.println(s.getPrincipal().getName());
		System.out.println(s.getSname());

	}

}
