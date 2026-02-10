package com.codegnan.controller;

import com.codegnan.dao.NoticeDao;
import com.codegnan.dao.NoticeDaoImpl;
import com.codegnan.exception.NoticeNotFoundException;
import com.codegnan.model.Notice;

import java.util.List;
import java.util.Scanner;

public class NoticeController {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NoticeDao noticeDao = new NoticeDaoImpl();

        while (true) {
            System.out.println("\n--- Digital Notice Management System ---");
            System.out.println("1. Add Notice");
            System.out.println("2. View All Notices");
            System.out.println("3. Update Notice");
            System.out.println("4. Delete Notice");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Message: ");
                        String message = sc.nextLine();

                        Notice notice = new Notice(id, title, category, message);
                        int rowsAdded = noticeDao.addNotice(notice);
                        System.out.println("Rows inserted: " + rowsAdded);
                        break;

                    case 2:
                        List<Notice> allNotices = noticeDao.getAllNotices();
                        System.out.println("\n--- All Notices ---");
                        for (Notice n : allNotices) {
                            System.out.println("ID: " + n.getId() +
                                    ", Title: " + n.getTitle() +
                                    ", Category: " + n.getCategory() +
                                    ", Message: " + n.getMessage());
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID of notice to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new Title: ");
                        String newTitle = sc.nextLine();

                        System.out.print("Enter new Category: ");
                        String newCategory = sc.nextLine();

                        System.out.print("Enter new Message: ");
                        String newMessage = sc.nextLine();

                        Notice updateNotice = new Notice(updateId, newTitle, newCategory, newMessage);
                        int rowsUpdated = noticeDao.updateNotice(updateNotice);
                        System.out.println("Rows updated: " + rowsUpdated);
                        break;

                    case 4:
                        System.out.print("Enter ID of notice to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();

                        int rowsDeleted = noticeDao.deleteNotice(deleteId);
                        System.out.println("Rows deleted: " + rowsDeleted);
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } catch (NoticeNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
