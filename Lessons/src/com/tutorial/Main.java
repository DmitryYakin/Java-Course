package com.tutorial;

// ООП

public class Main {

    public static void main(String[] args) {
        final float pi = 3.14f; //Константа
        // При final class класс становится невозможным для наследования

        System.out.println(Person.summ);

        Person.write("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa " + Person.summ);

        Person Dmitry = new Person(180, 80f);
        Dmitry.say("Yo");
        System.out.println(Dmitry.height);

        Person max = new Person();
        max.height = 186;
        max.weight = 65f;
        Dmitry.say("bana");
        System.out.println(max.height);

        Student Vovan = new Student(150,30f, 1);
        Vovan.say("Ты готов?");
        System.out.println(Vovan.course);

    }
}

// Функции

//public class Main {
//    public static void main(String[] args) {
//      int temp =  func (3,4);
//        System.out.println(temp);
//    }
//
//    public static int func (int a, int b){
//        int res;
//        res = a +b;
//        return res;
//    }
//
//}




// Массивы

//public class Main {
//    public static void main(String[] args) {
//       int [] arr = new int [] {5,3,1};
//       int [] arr = new int [3];
//        arr[0] = 2;
//        arr[2] = 4;
//
//        // Многомерные массивы
//
//        int [][] arr = new int [][] {
//                {23,53,51,45},
//                {1,2,3,4},
//                {5,62,67,12}
//        };
//
//        System.out.println(arr[2][2]);
//
//
//
//    }
//}


// Циклы

//public class Main {
//    public static void main(String[] args) {
//        for (int i = 0; i <10; i++){
//            System.out.println("Element is is:" + i);
//        }
//        int i = 0;
//        while (i < 10){
//            System.out.println("Element is is:" + i);
//            i++;
//        }
//        int j = 100;
//        do {
//            System.out.println("Element is is:" + j);
//        } while (j < 10);
//
//    }
//}

// Условные операторы

//public class Main {
//    public static void main(String[] args) {
//        int i = 234;
//        if (i == 234){
//            System.out.println("i is 234");
//        } else if (i == 0) {
//            System.out.println("i is 0");
//        } else {
//            System.out.println("i is not 234");
//        }
//
//        int num = 23;
//        switch (num)
//        {
//            case 23:
//
//                break;
//            case 12:
//
//                break;
//            default:
//                // no break
//        }
//
//    }
//}






// Ввод данных пользователя через сканер
//public class Main {
//    public static void main(String[] args) {
//        Scanner num = new Scanner(System.in);
//        int i = num.nextInt();
//        System.out.println("My var is " + i);
//
//
//    }
//}


// Переменные и операции

//public class Main {
//    public static void main(String[] args) {
//        float num1 = 3.05f, num2 = 7.745f, res;
//        res = num1 + num2;
//        res += 3f;
//        System.out.println(res);
//
//
//    }
//}