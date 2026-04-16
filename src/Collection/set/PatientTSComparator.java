package Collection.set;

import java.util.Comparator;
import java.util.TreeSet;

public class PatientTSComparator {
	
	String name;
	String disease;
	public PatientTSComparator(String name, String d) {
		// TODO Auto-generated constructor stub
		this.name = name;
		this.disease = d;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return name + " "  + disease;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Disease d = new Disease();
		TreeSet<PatientTSComparator> p= new TreeSet<PatientTSComparator>(d);
		
		p.add(new PatientTSComparator("RAviiii", "Aids"));
		p.add(new PatientTSComparator("Vinod", "Piles"));
		p.add(new PatientTSComparator("Kartik", "Cold"));
		p.add(new PatientTSComparator("Sami", "Fever"));
		p.add(new PatientTSComparator("Riiii", "Pain Leg"));
		p.add(new PatientTSComparator("RAviiii", "AIDS"));
		
		System.out.println(p);
		
	}

}



class Disease implements Comparator<PatientTSComparator>{

	@Override
	public int compare(PatientTSComparator o1, PatientTSComparator o2) {
		// TODO Auto-generated method stub
		return o1.disease.compareTo(o2.disease);
	}
	
}