package hasARelation;

public class Task8 {
	static class Sim{
		private String company;
		public void setCompany(String company) {
			this.company = company;
		}
		public String getCompany() {
			return company;
		}
		Sim(String company){
			this.company = company;
		}
		Sim(){
			
		}
	}
	static class Phone{
		Sim s = new Sim() ;
			public void addSim(Sim s1) {
			if(s1 == null) {
				this.s = s;
			}
		}
			public Sim getSim() {
				return s;
			}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Phone p = new Phone();
		p.getSim().setCompany("jio");
		System.out.println(p.getSim().getCompany());

	}

}
