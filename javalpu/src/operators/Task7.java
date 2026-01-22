package operators;

public class Task7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int qua = 13;
		boolean fast = true;
		boolean disc = false;
		
		boolean re = (qua > 10 || fast) && !disc;
		
		 qua = re ? qua + 5 : qua; 
		 System.out.println(qua);
		
	}

}
