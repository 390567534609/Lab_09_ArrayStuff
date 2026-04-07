import java.util.Random;
void main() {
    //Tasks 1-5
    int[] dataPoints = new int[100];
    Random random = new Random();
    for (int i = 0; i < dataPoints.length; i++) {
        dataPoints[i] = random.nextInt(100) + 1;
    }
    for (int i = 0; i < dataPoints.length; i++) {
        System.out.print(dataPoints[i] + " | ");
    }

    int sum = 0;
    for (int i = 0; i < dataPoints.length; i++) {
        sum += dataPoints[i];
    }
    double average = (double) sum / dataPoints.length;
    System.out.println();
    System.out.println("The sum of the random array dataPoints is: " + sum);
    System.out.println("The average of the random array dataPoints is: " + average);

    //Task 6
    Scanner scanner = new Scanner(System.in);
    int userValue = SafeInput.getInt(scanner, "Enter an integer value to search for in the dataPoints array");
    int count = 0;
    for (int i = 0; i < dataPoints.length; i++) {
        if (dataPoints[i] == userValue) {
            count++;
        }
    }
    System.out.println("The value " + userValue + " was found " + count + " times in the dataPoints array.");

    //Task numero 7
    int searchValue = SafeInput.getRangedInt(scanner, "Enter an integer value to search for in the dataPoints array", 1, 100);
    int position = -1;
    boolean found = false;
    for (int i = 0; i < dataPoints.length; i++) {
        if (dataPoints[i] == searchValue) {
            position = i;
            found = true;
            break;
        }
    }
    if (found) {
        System.out.println("The value " + searchValue + " was found at array index " + position + ".");
    } else {
        System.out.println("The value " + searchValue + " was not found in the dataPoints array.");
    }

    //Task adad 8
    int min = dataPoints[0];
    int max = dataPoints[0];
    for (int i = 1; i < dataPoints.length; i++) {
        if (dataPoints[i] < min) {
            min = dataPoints[i];
        }
        if (dataPoints[i] > max) {
            max = dataPoints[i];
        }
    }
    System.out.println("Average of dataPoints is: " + SafeInput.getAverage(dataPoints));
}


