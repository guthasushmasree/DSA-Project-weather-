import java.util.*;

class Weather {
    String city;
    int temperature;
    int humidity;

    Weather(String city, int temperature, int humidity) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
    }

    public String toString() {
        return city + " | Temp: " + temperature + "°C | Humidity: " + humidity + "%";
    }
}

public class WeatherDSAProject {

    static ArrayList<Weather> weatherList = new ArrayList<>();

    public static void main(String[] args) {

        if (weatherList.isEmpty()) {
            addSampleData();
        }

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== WEATHER DASHBOARD =====");
            System.out.println("1. Display All Cities");
            System.out.println("2. Add New City");
            System.out.println("3. Linear Search City");
            System.out.println("4. Binary Search City");
            System.out.println("5. Sort by Temperature (Bubble Sort)");
            System.out.println("6. Queue Demonstration");
            System.out.println("7. Priority Queue (Highest Temperature)");
            System.out.println("8. Hash Table Search");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Enter a number.");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayAll();
                    break;

                case 2:
                    addCity(sc);
                    break;

                case 3:
                    System.out.print("Enter city name: ");
                    linearSearch(sc.nextLine());
                    break;

                case 4:
                    sortByCity();
                    System.out.print("Enter city name: ");
                    binarySearch(sc.nextLine());
                    break;

                case 5:
                    bubbleSort();
                    displayAll();
                    break;

                case 6:
                    queueDemo();
                    break;

                case 7:
                    priorityQueueDemo();
                    break;

                case 8:
                    hashDemo(sc);
                    break;

                case 9:
                    System.out.println("Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Sample Data
    static void addSampleData() {
        weatherList.add(new Weather("Hyderabad", 28, 60));
        weatherList.add(new Weather("Delhi", 32, 40));
        weatherList.add(new Weather("Mumbai", 30, 75));
        weatherList.add(new Weather("Chennai", 33, 55));
        weatherList.add(new Weather("Bangalore", 26, 65));
    }

    // Add New City
    static void addCity(Scanner sc) {

        System.out.print("Enter City Name: ");
        String city = sc.nextLine();

        System.out.print("Enter Temperature: ");
        int temp = sc.nextInt();

        System.out.print("Enter Humidity: ");
        int humidity = sc.nextInt();
        sc.nextLine();

        weatherList.add(new Weather(city, temp, humidity));

        System.out.println("City added successfully!");
    }

    // Display Data
    static void displayAll() {
        if (weatherList.isEmpty()) {
            System.out.println("No weather data available.");
            return;
        }

        System.out.println("\n--- Weather Data ---");
        for (Weather w : weatherList) {
            System.out.println(w);
        }
    }

    // Linear Search
    static void linearSearch(String city) {
        for (Weather w : weatherList) {
            if (w.city.equalsIgnoreCase(city)) {
                System.out.println("Found: " + w);
                return;
            }
        }
        System.out.println("City not found.");
    }

    // Binary Search
    static void binarySearch(String city) {
        int low = 0;
        int high = weatherList.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int compare = weatherList.get(mid).city.compareToIgnoreCase(city);

            if (compare == 0) {
                System.out.println("Found: " + weatherList.get(mid));
                return;
            } else if (compare < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("City not found.");
    }

    static void sortByCity() {
        weatherList.sort(Comparator.comparing(w -> w.city.toLowerCase()));
    }

    // Bubble Sort
    static void bubbleSort() {
        int n = weatherList.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (weatherList.get(j).temperature >
                        weatherList.get(j + 1).temperature) {

                    Collections.swap(weatherList, j, j + 1);
                }
            }
        }

        System.out.println("Sorted by Temperature using Bubble Sort.");
    }

    // Queue Demo
    static void queueDemo() {

        Queue<String> queue = new LinkedList<>();

        queue.add("Hyderabad");
        queue.add("Delhi");
        queue.add("Mumbai");

        System.out.println("Initial Queue: " + queue);

        queue.poll();

        System.out.println("After Dequeue: " + queue);
    }

    // Priority Queue
    static void priorityQueueDemo() {

        PriorityQueue<Weather> pq =
                new PriorityQueue<>((a, b) -> b.temperature - a.temperature);

        pq.addAll(weatherList);

        System.out.println("City with Highest Temperature:");
        System.out.println(pq.poll());
    }

    // Hashing
    static void hashDemo(Scanner sc) {

        HashMap<String, Weather> map = new HashMap<>();

        for (Weather w : weatherList) {
            map.put(w.city.toLowerCase(), w);
        }

        System.out.print("Enter city to search in Hash Table: ");
        String city = sc.nextLine().toLowerCase();

        if (map.containsKey(city))
            System.out.println("Found: " + map.get(city));
        else
            System.out.println("City not found.");
    }
}
