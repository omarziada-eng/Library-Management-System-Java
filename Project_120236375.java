

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] bookNames = new String[50];
        bookNames[0] = "java";
        bookNames[1] = "python";
        bookNames[2] = "C++";
        bookNames[3] = "html";


        String[] bookStatus = new String[50];
        bookStatus[0] = "متاح";
        bookStatus[1] = "معار";
        bookStatus[2] = "معار";
        bookStatus[3] = "معار";


        int bookCount = 4; // متغير لمتابعة عدد الكتب المضافة فعلياً
        int choice;

        do {
            System.out.println("1. عرض الكتب");
            System.out.println("=======================");
            System.out.println("2. البحث عن كتاب");
            System.out.println("=======================");
            System.out.println("3. استعارة كتاب");
            System.out.println("=======================");
            System.out.println("4. إرجاع كتاب");
            System.out.println("=======================");
            System.out.println("5. إضافة كتاب");
            System.out.println("=======================");
            System.out.println("6. خروج");
            System.out.println("=======================");

            choice = input.nextInt();
            if (choice == 1) {
                System.out.println("-----------------------");
                for (int i = 0; i < bookCount; i++) {
                    System.out.println(bookNames[i] + " - " + bookStatus[i]);
                    System.out.println("-----------------------");

                }
            } else if (choice == 2) {
                searchBook(bookNames, bookStatus, bookCount, input);


            } else if (choice == 3) {
                borrowBook(bookNames, bookStatus, bookCount, input);

            } else if (choice == 4) {
                returnBook(bookNames, bookStatus, bookCount, input);

            } else if (choice == 5) {
                bookCount = addBook(bookNames, bookStatus, bookCount, input);

            }
        }
        while (choice != 6); {
            System.out.println("نظام المكتبة: تم تسجيل الخروج بنجاح. مع السلامة!");

        }


    }

    public static void searchBook(String[] names, String[] status, int count, Scanner input) {
        input.nextLine(); // هاي استخدمتها عشان افرغ الذاكرة المؤقتة مباشره بعد قراءة رقم الاختيار
        System.out.println("أدخل اسم الكتاب الذي تبحث عنه :");
        String searchName = input.nextLine();
        boolean found = false;
        System.out.println("---------------------------------------");
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(searchName)) {
                System.out.println("تم العثور على الكتاب " + names[i] + "حالته:  " + status[i]);
                found = true;
                System.out.println("---------------------------------------");
                break;

            }

        }
        if (!found) {
            System.out.println("نأسف , الكتاب غير موجود في المكتبة");
        }

    }

    public static void borrowBook(String[] names, String[] status, int count, Scanner input) {
        input.nextLine();
        System.out.println("أدخل اسم الكتاب الذي تريد استعارته: ");
        String bookToBorrow = input.nextLine();
        boolean found = false;
        System.out.println("----------------------------");
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(bookToBorrow)) {
                found = true;
                if (status[i].equals("متاح")) {
                    status[i] = "معار";
                    System.out.println(" تمت عملية الاستعارة بنجاح!");
                } else {
                    System.out.println(" عذراً، الكتاب معار حالياً.");
                }
                System.out.println("----------------------------");

                break;


            }
        }
        if (!found) {
            System.out.println(" الكتاب غير موجود في النظام.");

        }

    }

    public static void returnBook(String[] names, String[] status, int count, Scanner input) {
        input.nextLine(); // هاي استخدمتها عشان افرغ الذاكرة المؤقتة مباشره بعد قراءة رقم الاختيار
        System.out.println("أدخل اسم الكتاب الذي تريد اراجعه");
        String bookToReturn = input.nextLine();
        boolean found = false;
        System.out.println("----------------------------");
        for (int i = 0; i < count; i++) {
            if (names[i].equalsIgnoreCase(bookToReturn)) {
                found = true;
                if (status[i].equals("معار")) {
                    status[i] = "متاح";
                    System.out.println(" تم إرجاع الكتاب بنجاح. شكراً لك!");

                } else {
                    System.out.println(" هذا الكتاب موجود بالفعل في المكتبة (غير معار).");
                }
                System.out.println("----------------------------");
                break;

            }

        }
        if (!found) {
            System.out.println(" خطأ: هذا الكتاب لا ينتمي لمكتبتنا.");

        }
    }
    public static int addBook(String[] names, String[] status, int count, Scanner input) {
        input.nextLine();
        if (count < names.length) {
            System.out.println("أدخل اسم الكتاب الجديد");
            String newName = input.nextLine();

            // 2. وضع الكتاب في المصفوفة عند الفهرس الحالي (count)
            names[count] = newName;
            status[count] = "متاح" ; // اي كتاب جديد يكون متاح تلقائي

            count++;
            System.out.println(" تم إضافة الكتاب بنجاح! أصبح لدينا " + count + " كتب.");
        } else {
            System.out.println(" عذراً، المكتبة ممتلئة ولا يمكن إضافة المزيد.");

        }

        return count; // نرجع الرقم الجديد للـ main

    }

}
