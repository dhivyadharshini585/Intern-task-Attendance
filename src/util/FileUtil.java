package util;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileUtil {
    public static void writeToFile(String filePath, String data,int ID){
        try(FileWriter fw = new FileWriter(filePath, true))
        {
            fw.write(data + System.lineSeparator());
        }catch(IOException e){
            System.out.println("Error writing to file...");
        }
    }
     public static boolean attendanceExists(String filePath, int internId, String date) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                int savedId = Integer.parseInt(parts[0]);
                String savedDate = parts[1];

                if (savedId == internId && savedDate.equals(date)) {
                    return true;   // duplicate found
                }
            }

        } catch (IOException e) {
            // file may not exist yet → no duplicates
        }

        return false; // safe to write
    }


    public static void readFromfile(String filePath){
        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){

            String line;

            while((line = br.readLine())!= null){
                System.out.println(line);
            }
        }catch(IOException e){
            System.out.println("No Intern records found...");
        }
    }

    public static void writeAttendance(String filePath,String date,int internId, String status){
        String record = internId + "," + date + ","+ status ;

        try(java.io.FileWriter fw = new java.io.FileWriter(filePath, true)){
            fw.write(record + System.lineSeparator());
        }catch(IOException e){
            System.out.println("Error writing Attendance...");
        }
    }

    public static void readAttendance(String filePath){
        try(BufferedReader br = new BufferedReader( new java.io.FileReader(filePath))){
            String line;

            while((line = br.readLine()) != null){
                System.out.println(line);
            }
        }catch(IOException e){
            System.out.println("No attendance records found...");
        }

    }
}
