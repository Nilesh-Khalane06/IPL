package repository;

import entity.Team;

public class Teamrepository {
	
	//should return MI team Details
	public  static Team getMITeamDetails() {
		Team team=new Team();
		team.setId(101);
		team.setTeamName("Mumbai Indians");
		team.setCaptainName("Hardik Pandya");
		team.setCoachName("Jaywardhan");
		team.setQualified(false);
		team.setnRR(3.2f);
		team.setShortName("MI");
		return team;
	}
	public  static Team getRCBTeamDetails() {
		Team team=new Team();
		team.setId(1001);
		team.setTeamName("Royal challenger Bengluru");
		team.setCaptainName("Rajat Patidar");
		team.setCoachName("Dinesh Kartik");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("RCB");
		return team;
	}
	public  static Team getRRTeamDetails() {
		Team team=new Team();
		team.setId(301);
		team.setTeamName("Rajastan Royals");
		team.setCaptainName("Sanju Samson");
		team.setCoachName("Rahul Dravid");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("RR");
		return team;
	}
	public  static Team getCSKTeamDetails() {
		Team team=new Team();
		team.setId(401);
		team.setTeamName("Chennai Super Kings");
		team.setCaptainName("Ruturaj Gayakwad");
		team.setCoachName("Stephen Fleming");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("CSK");
		return team;
	}
	public  static Team getDCTeamDetails() {
		Team team=new Team();
		team.setId(501);
		team.setTeamName("Delhi Capitals");
		team.setCaptainName("Axar Patel");
		team.setCoachName("Hemang Badani");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("DC");
		return team;
	}
	public  static Team getLSGTeamDetails() {
		Team team=new Team();
		team.setId(601);
		team.setTeamName("Lucknow SuperGaints");
		team.setCaptainName("Rishabh Pant");
		team.setCoachName("Justin Langer");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("LSG");
		return team;
	}
	public  static Team getGTTeamDetails() {
		Team team=new Team();
		team.setId(701);
		team.setTeamName("Gujarat Titans");
		team.setCaptainName("Shubhman Gill");
		team.setCoachName("Ashish Nehra");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("GT");
		return team;
	}
	public  static Team getKKRTeamDetails() {
		Team team=new Team();
		team.setId(201);
		team.setTeamName("Kolkata Knight Riders");
		team.setCaptainName("Ajinkya Rahane");
		team.setCoachName(" Chandrakant Pandit");
		team.setnRR(4.2f);
		team.setShortName("KKR");
		return team;
	}
	public  static Team getPanjabTeamDetails() {
		Team team=new Team();
		team.setId(801);
		team.setTeamName("Panjabs Kings");
		team.setCaptainName("Shreyas Iyer");
		team.setCoachName("Rickey Ponting");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("PUB");
		return team;
	}
	public  static Team getSRHTeamDetails() {
		Team team=new Team();
		team.setId(901);
		team.setTeamName("Sunrizers Hyderabad");
		team.setCaptainName("Pat cummins");
		team.setCoachName("Daniel Vettori");
		team.setQualified(false);
		team.setnRR(4.2f);
		team.setShortName("SRH");
		return team;
	}
	

}
