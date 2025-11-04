import java.util.Random;
public class Lab6 {
    public static void main(String[] args) {

        //SCENARIO 0
        int[] myArr = {4, 8, 15, 16, 23, 42};
        System.out.println("(a) lenght is: " + myArr.length);
        System.out.println("(b) first element is: " + myArr[0]);
        System.out.println("(c) index of the last element is: " + myArr[myArr.length - 1]);
        System.out.println("(d) third element is: " + myArr[2]);
        System.out.println("(e)" + myArr[3]);
        // System.out.println("(f);" + myArr[10]) ; ArrayIndexOutOfBoundsException

        //SCENARIO 1
        int[] oldRoster = new int[20];
        for (int i = 0; i < oldRoster.length; i++) {
            oldRoster[i] = 1000 + i;
        }
        int[] newRoster =
        System.out.println("old roster length is: " + oldRoster.length);
        System.out.println("new roster length is: " + newRoster.length);
        System.out.println("first element is: " + newRoster[0]);
        for (int i = 0; i < oldRoster.length; i++) {
            System.out.print(newRoster[i] + " ");
        }

        //SCENARIO 2
        Random rand = new Random();
        int size = rand.nextInt(11) + 10;
        int[] newArr = new int[size];
        for (int i = 0; i < newArr.length; i++) {
            newArr[i] = rand.nextInt(100);
        }

        //SCENARIO 3
        String[] weatherTypes = {"Sunny","Cloudy","Rainy","Stormy"};
        int[] counts = new int[4];
        for (int i = 0; i < 1000000; i++) {
            double r = Math.random();
            if (r < 0.4) counts[0]++;
            else if (r < 0.7) counts[1]++;
            else if (r < 0.9) counts[2]++;
            else counts[3]++;
        }
        for (int i = 0; i < 4; i++) {
            System.out.printf("%s: %d (%.2f%%)\n", weatherTypes[i], counts[i],counts[i]/10000.0);
        }

        //SCENARIO 4
        int[] nums = new int[30];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = rand.nextInt(100)+ 1 ;
        }
        int peakCount = 0;
        int tallest = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i-1]&&nums[i] > nums[i+1]) {
                System.out.print(nums[i] + " ");
                peakCount++;
                if (nums[i] > tallest) {
                    tallest = nums[i];
                }
            }
        }
    }
    }