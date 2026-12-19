import java.util.Scanner;
public class GradingSystemLanojan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] id = new int[10];
        String[] name = new String[10];
        double[] prelim = new double[10];
        double[] midterm = new double[10];
        double[] semifinal = new double[10];
        double[] finals = new double[10];
        double[] average = new double[10];
        String[] standing = new String[10];

        int count = 0;
        int choice;
        boolean running = true;

        do {
            System.out.println("\n========================================");
            System.out.println(" STUDENT PERFORMANCE MONITORING SYSTEM");
            System.out.println("========================================");
            System.out.println("[1] Add Student Records");
            System.out.println("[2] Display All Student Records");
            System.out.println("[3] Search Student Record");
            System.out.println("[4] Generate Class Performance Report");
            System.out.println("[5] Display Failing Students");
            System.out.println("[0] Exit");
            System.out.println("========================================");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                input.next();
                System.out.print("Enter your choice: ");
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    if (count == 10) {
                        System.out.println("Maximum student capacity reached!");
                    } else {
                        System.out.print("\nHow many students do you want to add? ");

                        while (!input.hasNextInt()) {
                            System.out.println("Invalid input!");
                            input.next();
                            System.out.print("Enter number of students: ");
                        }

                        int add = input.nextInt();

                        if (add <= 0) {
                            System.out.println("Please enter a positive number.");
                        } else if (add > 10 - count) {
                            System.out.println("Not enough storage capacity!");
                        } else {

                            for (int i = 0; i < add; i++) {
                                System.out.println("\nSTUDENT NO. " + (count + 1));

                                boolean duplicate;

                                do {
                                    duplicate = false;
                                    System.out.print("Enter Student ID: ");

                                    while (!input.hasNextInt()) {
                                        System.out.println("Invalid ID!");
                                        input.next();
                                        System.out.print("Enter Student ID: ");
                                    }

                                    id[count] = input.nextInt();

                                    if (id[count] <= 0) {
                                        System.out.println("ID must be positive!");
                                        duplicate = true;
                                    } else {
                                        for (int j = 0; j < count; j++) {
                                            if (id[count] == id[j]) {
                                                System.out.println("Duplicate Student ID!");
                                                duplicate = true;
                                                break;
                                            }
                                        }
                                    }
                                } while (duplicate);

                                input.nextLine();

                                System.out.print("Enter Student Name: ");
                                name[count] = input.nextLine();

                                System.out.print("Enter Prelim Grade: ");
                                while (!input.hasNextDouble()) {
                                    System.out.println("Invalid grade!");
                                    input.next();
                                    System.out.print("Enter Prelim Grade: ");
                                }
                                prelim[count] = input.nextDouble();

                                while (prelim[count] < 0 || prelim[count] > 100) {
                                    System.out.println("Invalid grade! Please enter a grade from 0 to 100.");
                                    prelim[count] = input.nextDouble();
                                }

                                System.out.print("Enter Midterm Grade: ");
                                while (!input.hasNextDouble()) {
                                    System.out.println("Invalid grade!");
                                    input.next();
                                    System.out.print("Enter Midterm Grade: ");
                                }
                                midterm[count] = input.nextDouble();

                                while (midterm[count] < 0 || midterm[count] > 100) {
                                    System.out.println("Invalid grade! Please enter a grade from 0 to 100.");
                                    midterm[count] = input.nextDouble();
                                }

                                System.out.print("Enter Semi-final Grade: ");
                                while (!input.hasNextDouble()) {
                                    System.out.println("Invalid grade!");
                                    input.next();
                                    System.out.print("Enter Semi-final Grade: ");
                                }
                                semifinal[count] = input.nextDouble();

                                while (semifinal[count] < 0 || semifinal[count] > 100) {
                                    System.out.println("Invalid grade! Please enter a grade from 0 to 100.");
                                    semifinal[count] = input.nextDouble();
                                }

                                System.out.print("Enter Final Grade: ");
                                while (!input.hasNextDouble()) {
                                    System.out.println("Invalid grade!");
                                    input.next();
                                    System.out.print("Enter Final Grade: ");
                                }
                                finals[count] = input.nextDouble();

                                while (finals[count] < 0 || finals[count] > 100) {
                                    System.out.println("Invalid grade! Please enter a grade from 0 to 100.");
                                    finals[count] = input.nextDouble();
                                }

                                average[count] = (prelim[count] + midterm[count]
                                        + semifinal[count] + finals[count]) / 4;

                                if (average[count] >= 95) {
                                    standing[count] = "Outstanding";
                                } else if (average[count] >= 90) {
                                    standing[count] = "Excellent";
                                } else if (average[count] >= 85) {
                                    standing[count] = "Very Good";
                                } else if (average[count] >= 80) {
                                    standing[count] = "Good";
                                } else if (average[count] >= 75) {
                                    standing[count] = "Satisfactory";
                                } else {
                                    standing[count] = "Failed";
                                }

                                System.out.printf("\nGeneral Average: %.2f\n", average[count]);
                                System.out.println("Academic Standing: " + standing[count]);
                                System.out.println("\nStudent successfully added!");

                                count++;
                            }
                        }
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No student records available!");
                    } else {
                        System.out.println("\n================ STUDENT RECORDS =================");
                        System.out.printf("%-8s %-20s %5s %5s %5s %5s %10s\n",
                                "ID", "Name", "P", "M", "S", "F", "Average");

                        for (int i = 0; i < count; i++) {
                            System.out.printf("%-8d %-20s %5.0f %5.0f %5.0f %5.0f %10.2f\n",
                                    id[i], name[i], prelim[i], midterm[i],
                                    semifinal[i], finals[i], average[i]);
                        }

                        System.out.println("\nID       Academic Standing");

                        for (int i = 0; i < count; i++) {
                            System.out.println(id[i] + "     " + standing[i]);
                        }

                        System.out.println("\nTotal Student Records: " + count);
                        System.out.println("==================================================");
                    }
                    break;

                case 3:
                    if (count == 0) {
                        System.out.println("No student records available!");
                    } else {
                        System.out.print("\nEnter Student ID to search: ");

                        while (!input.hasNextInt()) {
                            System.out.println("Invalid ID!");
                            input.next();
                            System.out.print("Enter Student ID to search: ");
                        }

                        int searchID = input.nextInt();
                        boolean found = false;

                        for (int i = 0; i < count; i++) {
                            if (id[i] == searchID) {
                                System.out.println("\nSTUDENT FOUND!");
                                System.out.println("================================");
                                System.out.println("Student ID       : " + id[i]);
                                System.out.println("Student Name     : " + name[i]);
                                System.out.printf("Prelim Grade     : %.0f\n", prelim[i]);
                                System.out.printf("Midterm Grade    : %.0f\n", midterm[i]);
                                System.out.printf("Semi-final Grade : %.0f\n", semifinal[i]);
                                System.out.printf("Final Grade      : %.0f\n", finals[i]);
                                System.out.printf("General Average  : %.2f\n", average[i]);
                                System.out.println("Academic Standing: " + standing[i]);
                                System.out.println("================================");

                                found = true;
                                break;
                            }
                        }

                        if (!found) {
                            System.out.println("\nStudent record not found!");
                        }
                    }
                    break;

                case 4:
                    if (count == 0) {
                        System.out.println("No student records available!");
                    } else {
                        int passing = 0;
                        int failing = 0;

                        double total = 0;
                        double highest = average[0];
                        double lowest = average[0];

                        int highIndex = 0;
                        int lowIndex = 0;

                        int outstanding = 0;
                        int excellent = 0;
                        int veryGood = 0;
                        int good = 0;
                        int satisfactory = 0;
                        int failed = 0;

                        for (int i = 0; i < count; i++) {
                            total += average[i];

                            if (average[i] >= 75) {
                                passing++;
                            } else {
                                failing++;
                            }

                            if (average[i] > highest) {
                                highest = average[i];
                                highIndex = i;
                            }

                            if (average[i] < lowest) {
                                lowest = average[i];
                                lowIndex = i;
                            }

                            if (standing[i].equals("Outstanding")) {
                                outstanding++;
                            } else if (standing[i].equals("Excellent")) {
                                excellent++;
                            } else if (standing[i].equals("Very Good")) {
                                veryGood++;
                            } else if (standing[i].equals("Good")) {
                                good++;
                            } else if (standing[i].equals("Satisfactory")) {
                                satisfactory++;
                            } else {
                                failed++;
                            }
                        }

                        System.out.println("\n========================================");
                        System.out.println("       CLASS PERFORMANCE REPORT");
                        System.out.println("========================================");

                        System.out.println("Total Students     : " + count);
                        System.out.println("Passing Students   : " + passing);
                        System.out.println("Failing Students   : " + failing);

                        System.out.printf("Passing Percentage : %.2f%%\n",
                                (passing * 100.0) / count);

                        System.out.printf("Failing Percentage : %.2f%%\n",
                                (failing * 100.0) / count);

                        System.out.printf("Class Average      : %.2f\n",
                                total / count);

                        System.out.println("\nHIGHEST PERFORMING STUDENT");
                        System.out.println("Name   : " + name[highIndex]);
                        System.out.printf("Average: %.2f\n", highest);

                        System.out.println("\nLOWEST PERFORMING STUDENT");
                        System.out.println("Name   : " + name[lowIndex]);
                        System.out.printf("Average: %.2f\n", lowest);

                        System.out.println("\nACADEMIC STANDING DISTRIBUTION");
                        System.out.println("----------------------------------------");
                        System.out.println("Outstanding  : " + outstanding);
                        System.out.println("Excellent    : " + excellent);
                        System.out.println("Very Good    : " + veryGood);
                        System.out.println("Good         : " + good);
                        System.out.println("Satisfactory : " + satisfactory);
                        System.out.println("Failed       : " + failed);
                        System.out.println("========================================");
                    }
                    break;

                case 5:
                    if (count == 0) {
                        System.out.println("\nNo student records available!");
                    } else {
                        int totalFailing = 0;  
                        
                        for (int i = 0; i < count; i++) {
                            if (average[i] >= 75) {
                                continue;
                            } 
                            totalFailing++;
                        }

                        System.out.println("\n============================================");

                        if (totalFailing == 0) {
                            System.out.println("Congratulations! All students passed!");
                        } else {
                            System.out.println();
                            System.out.println("============= FAILING STUDENTS =============");
                            System.out.println();
                            System.out.printf("%-8s %-20s %-10s %-10s\n",
                                    "ID", "Name", "Average", "Deficiency");

                            for (int i = 0; i < count; i++) {
                                if (average[i] >= 75) {
                                    continue;
                                }

                                System.out.printf("%-8d %-20s %-10.2f %-10.2f\n",
                                        id[i], name[i], average[i], 75 - average[i]);
                            
                            }
                        }

                        System.out.println();
                        System.out.println("\nTotal Failing Students: " + totalFailing);
                        System.out.println("============================================");
                    }
                    break;          

                case 0:
                    String confirm;

                    do {
                        System.out.print("Are you sure you want to exit? [Y/N]: ");
                        confirm = input.next();

                        if (confirm.equalsIgnoreCase("Y")) {
                            System.out.println("\nThank you for using the Student");
                            System.out.println("Performance Monitoring System!");
                            System.out.println("\nProgram terminated.");
                            running = false;
                        } else if (confirm.equalsIgnoreCase("N")) {
                            System.out.println("Returning to main menu...");
                        } else {
                            System.out.println("Invalid confirmation! Enter Y or N.");
                        }

                    } while (!confirm.equalsIgnoreCase("Y")
                            && !confirm.equalsIgnoreCase("N"));
                    break;

                default:
                    System.out.println("Invalid menu choice! Please try again.");
            }

        } while (running);

        input.close();
    }
}
