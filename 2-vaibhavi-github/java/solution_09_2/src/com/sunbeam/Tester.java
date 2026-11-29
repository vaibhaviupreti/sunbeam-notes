package com.sunbeam;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

import com.utils.Project;

//Dummy Data
class SortById implements Comparator<Project> {
	@Override
	public int compare(Project p1, Project p2) {
		return p1.getId() - p2.getId(); // +ve -ve 0
	}
}

class SortByName implements Comparator<Project> {
	@Override
	public int compare(Project p1, Project p2) {
		return p1.getTitle().compareTo(p2.getTitle());
	}
}

class SortByIdDesc implements Comparator<Project> {
	@Override
	public int compare(Project p1, Project p2) {
		return -p1.getId() - p2.getId(); // +ve -ve 0
	}
}

class SortByNameDesc implements Comparator<Project> {
	@Override
	public int compare(Project p1, Project p2) {
		return -p1.getTitle().compareTo(p2.getTitle());
	}
}

public class Tester {

//created hashset
//	hashset
	static Set<Project> set = new HashSet<>();

	private static Scanner sc = new Scanner(System.in);

	public static int menu() {
		System.out.println("1. Add dummy data of projects.");
		System.out.println("2. Add your data of projects.");
		System.out.println("3. Display all projects.");
		System.out.println("4. Delete a project by ID.(Set)");
		System.out.println("5. Copy all projects from set to arraylist.");
		System.out.println("6. Display all projects from list.");
		System.out.println("7. Sort all projects.(list)");
		System.out.println("8. Project with max team size.(list)");
		return sc.nextInt();
	}

	public static void addDummyData() {
		set.add(new Project(1, "Train Reservation System", 2, 5000000, "Java"));
		set.add(new Project(2, "Airline Reservation System", 3, 6000000, ".NET"));
		set.add(new Project(4, "Online Grocery Shop", 6, 3000000, "Java"));
		set.add(new Project(5, "Online Book Shop", 2, 3000000, ".NET"));
		set.add(new Project(3, "Online Jewelry Shop", 4, 4000000, "Java"));
		set.add(new Project(2, "Bus Reservation System", 3, 3500000, "JS"));
		// print data which is added...
//		printAllData();
	}

	public static void getDataFromUser() {
		System.out.println("Enter id: ");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter title: ");
		String title = sc.nextLine();
		System.out.println("Team Size: ");
		int teamSize = sc.nextInt();
		System.out.println("Enter project cost: ");
		double projectCost = sc.nextDouble();
		System.out.println("Enter technology: ");
		sc.nextLine();
		String technology = sc.nextLine();

		set.add(new Project(id, title, teamSize, projectCost, technology));
	}

	public static void printAllData() {
		for (Project p : set) {
			System.out.println(p);
		}
	}

	public static boolean deleteProjectById(Project pId) {
		set.remove(pId);
		for (Project p : set) {
			if (pId.equals(p.getId())) {
				System.out.println("ID found");
				return true;
			}
		}
		return false;
	}

	public static class SortByTeamSize implements Comparator<Project> {
		@Override
		public int compare(Project p1, Project p2) {
			return Integer.compare(p1.getTeamSize(), p2.getTeamSize());
		}
	}

//	main method...
	public static void main(String[] args) {

		int choice;
//		mylist
		List<Project> list = null;

		while ((choice = menu()) != 0) {
			switch (choice) {
			case 1: {
				addDummyData();
				System.out.println("list size : " + set.size());
				break;
			}
			case 2: {
				getDataFromUser();
				System.out.println("list size : " + set.size());
				break;
			}
			case 3: { // display data
				printAllData();
				break;
			}
			case 4: { // Delete a project by ID.//from set
				System.out.print("Enter an ID: ");
				int pId = sc.nextInt();
				Project p1 = new Project();
				p1.setId(pId);

				System.out.println("project with only id: " + p1);

				boolean status = deleteProjectById(p1);
				if (status)
					System.out.println("Not deleted");
				else
					System.out.println("Project deleted successfully");
				break;
			}
			case 5: {// Copy all projects from set to array list.
				list = new ArrayList<>(set);
				System.out.println("printing converted.. ");
				break;
			}
			case 6: {// Display all projects from list.
				for (int i = 0; i < list.size(); i++) {
//					System.out.println("data size: "+list.size());
					System.out.println("data : " + list.get(i));
				}
				break;
			}
			case 7: {// Sort all projects.
				if (list == null || list.isEmpty()) {
					System.out.println("The list is empty. Please run option 5 first to copy projects.");
					break;
				} else {
					System.out.println("1. SortById, 2. SortByIdDesc, 3. SortByName, 4. SortByNameDesc");
					int ch = sc.nextInt();
					switch (ch) {
					case 1: {
						list.sort(new SortById());
					}
						break;
					case 2: {
						list.sort(new SortByIdDesc());
					}
						break;
					case 3: {
						list.sort(new SortByName());
					}
						break;
					case 4: {
						list.sort(new SortByNameDesc());
					}
						break;
					default:
						System.out.println("wrong choice !");

					}
				}
			}
			case 8: { // Project with max team size
				if (list == null || list.isEmpty()) {
					System.out.println("The list is empty. Please run option 5 first to copy projects.");
					break;
				}
				Project maxTeam = Collections.max(list, new SortByTeamSize());
				System.out.println("Project with max team size: " + maxTeam);
				break;
			}

			default:
				System.out.println("wrong input !");
//				throw new IllegalArgumentException("Unexpected value: " + Choice);
			}
		}
	}

}
