//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
/*
1.Write a Java program to test if the first and the last element of an array of integers are same.
The length of the array must be greater than or equal to 2
Test Data:
array = 50, -20, 0, 30, 40, 60, 10
Sample Output: false
 */

    int[] array = {50, -20, 0, 30, 40, 60, 10};
    System.out.println();
    System.out.println("test if the first and the last element are same");
    System.out.println(array[0] == array[array.length - 1]);

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
2.Write a Java program to find the numbers greater than the average of the numbers of a given array.
Original Array:
[1, 4, 17, 7, 25, 3, 100]
*/
    int numbers[] = {1, 4, 17, 7, 25, 3, 100};
    ArrayList<String> numberGreaterAverage = new ArrayList<>();
    int totalNumbers = 0;
    int countNumbers = 0;
    int averageNumbers = 0;

    for (int number : numbers) {
        totalNumbers += number;
        countNumbers++;
    }

    averageNumbers = totalNumbers / countNumbers;
    System.out.println("count of list: " + countNumbers + "\ntotal of numbers: " + totalNumbers + "\nThe average of the said array is: " + averageNumbers);

    for (int number : numbers) {
        if (number > averageNumbers)
            numberGreaterAverage.add(number + "");
    }
    System.out.println("The numbers in the said array that are greater than the average are:");
    System.out.println(numberGreaterAverage);

    System.out.println();
    System.out.println("======================================");
    System.out.println();


/*
3.Write a Java program to get the larger value between first and last element of an array of integers.
Original Array:
[20, 30, 40]
Sample Output:
Larger value between first and last element: 40
*/
    int indexOfLargeNumber = 0;
    int[] lNumbers = {20, 30, 40};
    for (int lNumber : lNumbers) {
        if (lNumber > indexOfLargeNumber)
            indexOfLargeNumber = lNumber;

    }
    System.out.println("Larger value between first and last element:" + indexOfLargeNumber);

    System.out.println();
    System.out.println("======================================");
    System.out.println();

    /*
4.Write a Java program to swap the first and last elements of an array and create a new array.
Original Array:
[20, 30, 40]
Sample Output:
New array after swapping the first and last elements: [40, 30, 20]
 */

    int[] numbersBeforeSwap = {20, 30, 40};
    ArrayList<Integer> numbersAfterSwap = new ArrayList<>();
    int arrayLingth = numbersBeforeSwap.length - 1;

    // this for loop to swap numbers
    for (int i = arrayLingth; i >= 0; i--) {
        numbersAfterSwap.add(numbersBeforeSwap[i]);
    }

    System.out.print("New array after swapping the first and last elements: " +numbersAfterSwap);

    System.out.println();
    System.out.println("======================================");
    System.out.println();

/*
5. Write a program that places the odd elements of an array before the even elements.
Original Array:
[2,3,40,1,5,9,4,10,7]
Sample Output:
[3,1,5,9,7,2,40,4,10]
 */


    int mixNumber[] = {2, 3, 40, 1, 5, 9, 4, 10, 7};
    int newArrayLingth = mixNumber.length;
    int numbersAfterSorted[] = new int[newArrayLingth];
    int oddIndex = 0;
    int evenIndex = newArrayLingth - 1;
//    ArrayList<Integer> numbersAfterSorted = new ArrayList<>(newArrayLingth);

    for (int i = 0; i < mixNumber.length; i++) {
        if (mixNumber[i] % 2 == 1) {
            numbersAfterSorted[oddIndex] = mixNumber[i];
            oddIndex++;
        } else {
            numbersAfterSorted[evenIndex] = mixNumber[i];
            evenIndex--;
        }

    }
    for (int i = 0; i < numbersAfterSorted.length; i++) {
        if (i < numbersAfterSorted.length - 1)
            System.out.print(numbersAfterSorted[i] + ",");
        else System.out.print(numbersAfterSorted[i]);
    }

    System.out.println();
    System.out.println("======================================");
    System.out.println();


/*
6. Write a program that test the equality of two arrays.
[2,3,6,6,4] [2,3,6,6,4]
Sample Output: true
 */


    int firstArray[] = {2, 3, 6, 6, 4};
    int secodArray[] = {2, 3, 6, 6, 4};
    boolean checkSize;
    boolean checkIsEqual = false;

    for (int i = 0; i < firstArray.length; i++) {
        if (firstArray[i] != secodArray[i]) {
            checkIsEqual = false;
            break;
        } else
            checkIsEqual = true;
    }
    if (checkIsEqual)
        System.out.println("Sample Output: true");
    else
        System.out.println("Sample Output: false");










}
