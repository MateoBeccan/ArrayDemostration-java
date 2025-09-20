package com.lesson.lab;

public class Main {
    public static void main(String[] args){
        // created array object of Student class
        Student[] students = new Student[5];
        // set the values through the constructor
        students[0] = new Student(1,"John", 19);

        students[1] = new Student(2,"Mary", 20);

        students[2] = new Student(3,"Joe", 21);

        students[3] = new Student(4,"Jane", 22);

        students[4] = new Student(5,"Julie", 23);


        int IndexToDelete = 1;
        System.out.println("Remove element at "+ IndexToDelete);
        removeElement(IndexToDelete, students);

        System.out.println("\n Add new student rollNumber :6, Name : shally, Age: 3");
        Student newStudent = new Student(6,"shally", 30);
        AddElement(newStudent, students);

        int IndexToUpdate = 2;
        System.out.println("\n Update an element at index "+IndexToUpdate);
        updateElement(2, students);
    }
    public static void removeElement(int IndexToDelete, Student[] originalArray){

        Student[] newArray = new Student[originalArray.length - 1];

        for(int i =0 ,j = 0;i< originalArray.length; i++){
            if(i!= IndexToDelete){
                newArray[j++] = originalArray[i];
            }
        }
        printArray("Remove",newArray);


    }

    public static void AddElement(Student newStudent,Student[] originalArray){

        Student[] newArray = new Student[originalArray.length + 1];

        for(int i =0; i< newArray.length; i++){
            if (i == (newArray.length-1)){
                newArray[i] = newStudent;
            }else{
                newArray[i] = originalArray[i];
            }
        }
        printArray("Add",newArray);
    }


    public static void updateElement(int indexToUpdate, Student[] originalArray){

        originalArray[indexToUpdate].setName("Juan");
        originalArray[indexToUpdate].setAge(30);
        printArray("Update",originalArray);



    }





    public static void printArray(String message, Student[] students){

        System.out.println("\nOperation:"+message);

        for(int i= 0; i< students.length; i++){
            System.out.println("Student Name : "+students[i].getName());
        }
    }
}
