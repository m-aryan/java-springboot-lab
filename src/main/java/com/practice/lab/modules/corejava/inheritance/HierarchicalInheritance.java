package com.practice.lab.modules.corejava.inheritance;

/*
    |====================================================================|
    |                       Employee (Parent Class)                      |
    |                               ||                                   |
    |      -------------------------------------------------------       |
    |      ||                       ||                          ||       |
    |  Developer                  Manager                    Designer    |
    |  (Child 1)                 (Child 2)                   (Child 3)   |
    |====================================================================|
*/

// Parent Class (Employee Class)
class HierarchicalInheritance {
    private String name;
    private double salary;

    public HierarchicalInheritance(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public void displayDetails() {
        System.out.println("Employee's Name: " + name);
        System.out.println(name + "'s Salary: " + salary);
    }
}

// Child 1 Class
class Developer extends HierarchicalInheritance {

    private String programmingLanguage;

    public Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }

    public void displayDevelopersDetails() {
        displayDetails();
        System.out.println("Programming Language: " + programmingLanguage + "\n");
    }
}

// Child 2 Class
class Manager extends HierarchicalInheritance {
    private int teamSize;

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    public void displayManagersDetails() {
        displayDetails();
        System.out.println("Team Size: " + teamSize + "\n");
    }
}


// Child 3 Class
class Designer extends HierarchicalInheritance {
    private String designTool;

    public Designer(String name, double salary, String designTool) {
        super(name, salary);
        this.designTool = designTool;
    }

    public void displayDesignersDetails() {
        displayDetails();
        System.out.println("Tool Used: " + designTool + "\n");
    }
}