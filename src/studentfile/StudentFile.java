package studentfile;
 import java.io.*;

    import java.util.*;

public class StudentFile {

        void createFile() {

            try {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter File Name : ");

                String ch = sc.nextLine();

                File obj = new File("Z:\\" + ch);

                boolean rs = obj.createNewFile();

                if (rs) {

                    System.out.println("File Created Successfully");

                } else {

                    System.out.println("Not Created !!");

                }

            } catch (IOException e) {

                System.out.println("Exception Occured");

                e.printStackTrace();

            }

            menu();

        }

        void getInformation() {

            try {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter File Name : ");

                String ch = sc.nextLine();

                File obj = new File(ch);

                if (obj.exists()) {

                    System.out.println("File Name "+obj.getName());

System.out.println("Absolute Path"+obj.getAbsolutePath());

System.out.println("Writeable"+obj.canWrite());

System.out.println("Readable"+obj.canRead());

System.out.println("Size of File " + obj.length());

                } else {

                    System.out.println("Not Exist");

                }

            } catch (Exception e) {

                System.out.println("Exception Occured");

                e.printStackTrace();

            }

            menu();

        }

        void writeFile() {

            try {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter File Name : ");

                String ch = sc.nextLine();

                FileWriter obj = new FileWriter("Z:\\" + ch);

                System.out.print("Enter Student Name : ");

                String name = sc.nextLine();

                System.out.print("Enter Class : ");

                String cls = sc.nextLine();

                System.out.print("Enter City : ");

                String city = sc.nextLine();

                System.out.print("Enter Roll No : ");

                int rno = sc.nextInt();

                obj.write("Student Name : " + name + "\nClass :"+cls+"\nCity: "+city+" \nRoll No : "+rno);

obj.close();

                System.out.println("Written Successfully !!");

            } catch (Exception e) {

                System.out.println("Exception occured");

                e.printStackTrace();

            }

            menu();

        }

        void readFile() {

            try {

                Scanner sc = new Scanner(System.in);

                System.out.print("Enter File Name : ");

                String ch = sc.nextLine();

                File obj = new File("Z:\\" + ch);

                Scanner read = new Scanner(obj);

                while (read.hasNextLine()) {

                    String data = read.nextLine();

                    System.out.println(data);

                }

                read.close();

            } catch (Exception e) {

                System.out.println("Exception Occured ");

                e.printStackTrace();

            }

            menu();

        }

        public void menu() {

            Scanner sc = new Scanner(System.in);

            System.out.println("1. Create a File");

            System.out.println("2. Get File Information");

            System.out.println("3. Write Into a File");

            System.out.println("4. Read From a File");

            System.out.println("5. Exit");

            System.out.print("Enter Your Choice : ");

            int p = sc.nextInt();

            switch (p) {

                case 1:

                    createFile();

                    break;

                case 2:

                    getInformation();

                    break;

                case 3:

                    writeFile();

                    break;

                case 4:

                    readFile();

                    break;

                case 5:

                    System.out.println("You are exited from the program!!");

                    break;

                default:

                    System.out.println("Please Enter Valid Choice!!");

                    menu();

            }

        }

        public static void main(String[] args) {
            StudentFile fh = new StudentFile();
            fh.menu();
        }

    }
