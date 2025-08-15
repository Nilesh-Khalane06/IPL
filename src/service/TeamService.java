package service;

import java.util.Scanner;

import entity.Team;
import repository.Teamrepository;

public class TeamService {

	public void selectoptions() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to IPL Portal");
		System.out.println("Please select followings options");
		System.out.println("1.get All Teams Details");
		System.out.println("2.get team details by Shortname");

		int input = sc.nextInt();
		System.err.println("You have Selected option:" + input);
		switch (input) {
		case 1: {
			System.err.println("In case 1:");
			System.out.println(Teamrepository.getMITeamDetails());
			System.out.println(Teamrepository.getCSKTeamDetails());
			System.out.println(Teamrepository.getDCTeamDetails());
			System.out.println(Teamrepository.getGTTeamDetails());
			System.out.println(Teamrepository.getKKRTeamDetails());
			System.out.println(Teamrepository.getLSGTeamDetails());
			System.out.println(Teamrepository.getPanjabTeamDetails());
			System.out.println(Teamrepository.getRCBTeamDetails());
			System.out.println(Teamrepository.getRRTeamDetails());
			System.out.println(Teamrepository.getSRHTeamDetails());

			break;
		}
		case 2: {
			System.err.println("IN case 2");
			System.out.println("please enter your team fav team's Short name");
			String teamShortName = sc.nextLine().toUpperCase();
			System.err.println("Entered Shot name is:" + teamShortName);
			getTeamByShortName(teamShortName);
			break;

		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + input);
		}

	}

	private void getTeamByShortName(String ShortName) {
		//here we will write a code logic to get team details by short name
		switch (ShortName) {
		case "MI": {
			System.err.println("MI team Executed");
			System.out.println(Teamrepository.getMITeamDetails());
			break;
		}
		case "RCB": {
			System.err.println("RCB team Executed");
			System.out.println(Teamrepository.getRCBTeamDetails());
			break;
		}
		case "LSG": {
			System.err.println("LSG team Executed");
			System.out.println(Teamrepository.getLSGTeamDetails());
			break;
		}
		case "GT": {
			System.err.println("GT team Executed");
			System.out.println(Teamrepository.getGTTeamDetails());
			break;
		}
		case "CSK": {
			System.err.println("CSK team Executed");
			System.out.println(Teamrepository.getCSKTeamDetails());
			break;
		}
		case "DC": {
			System.err.println("DC team Executed");
			System.out.println(Teamrepository.getDCTeamDetails());
			break;
		}
		case "SRH": {
			System.err.println("SRH team Executed");
			System.out.println(Teamrepository.getSRHTeamDetails());
			break;
		}
		case "KKR": {
			System.err.println("KKR team Executed");
			System.out.println(Teamrepository.getKKRTeamDetails());
			break;
		}
		case "PUB": {
			System.err.println("PUB team Executed");
			System.out.println(Teamrepository.getPanjabTeamDetails());
			break;
		}
		case "RR": {
			System.err.println("RR team Executed");
			System.out.println(Teamrepository.getRRTeamDetails());
			break;
		}
		default:
			throw new IllegalArgumentException("Unexpected value: " + ShortName);
		}
		
		
	}
}