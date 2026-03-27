package main;

//this is used to make the print all function generic
public interface Assessable {
	public boolean isWithinCoverageLimit();
	
	public void printSummary();
}
