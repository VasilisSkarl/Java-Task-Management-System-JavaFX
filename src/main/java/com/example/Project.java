package com.example;

public class Project {
    private String name; // Όνομα έργου
    private String description; // Περιγραφή έργου
    private String startDate; // Ημερομηνία έναρξης έργου
    private String endDate; // Ημερομηνία λήξης έργου

    // Κατασκευαστής χωρίς παραμέτρους
    public Project() {
    }

    // Κατασκευαστής με παραμέτρους
    public Project(String name, String description, String startDate, String endDate) {
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Επιστρέφει το όνομα του έργου
    public String getName() {
        return name;
    }

    // Θέτει το όνομα του έργου
    public void setName(String name) {
        this.name = name;
    }

    // Επιστρέφει την περιγραφή του έργου
    public String getDescription() {
        return description;
    }

    // Θέτει την περιγραφή του έργου
    public void setDescription(String description) {
        this.description = description;
    }

    // Επιστρέφει την ημερομηνία έναρξης του έργου
    public String getStartDate() {
        return startDate;
    }

    // Θέτει την ημερομηνία έναρξης του έργου
    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    // Επιστρέφει την ημερομηνία λήξης του έργου
    public String getEndDate() {
        return endDate;
    }

    // Θέτει την ημερομηνία λήξης του έργου
    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }
}