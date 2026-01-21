import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class HttpUrlConnectionTest {

    public void getRequest() throws IOException {
        URL url = new URL("https://dummy.restapiexample.com/api/v1/employees");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();
        int responseCode = connection.getResponseCode();
        System.out.println("The Response code is : " + responseCode);

        String responseMessage = connection.getResponseMessage();
        System.out.println("The Response Message is : " + responseMessage);

        InputStream inputStream = connection.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = bufferedReader.readLine()) != null) {
            response.append(inputLine);
        }
        System.out.println("The response is : " + response);
    }

    public void postResponse() throws IOException {
        URL url = new URL("https://dummy.restapiexample.com/api/v1/create");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setDoOutput(true);

        String jsonBody = "\t{\"name\":\"Venkataramana\",\"salary\":\"100000\",\"age\":\"26\"}";
        byte[] inputJson = jsonBody.getBytes();

        OutputStream outputStream = connection.getOutputStream();
        outputStream.write(inputJson);

        System.out.println("The response is : " + connection.getResponseCode());
        System.out.println("The response Message is : " + connection.getResponseMessage().toString());


        InputStream inputStream = connection.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = bufferedReader.readLine()) != null) {
            response.append(inputLine);
        }
        System.out.println("The response is : " + response);
    }

    public void putRequest() throws IOException {

        URL url = new URL("https://dummy.restapiexample.com/api/v1/update/3662");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("PUT");
        connection.setDoOutput(true);

        String jsonBody = "\t{\"name\":\"Venkataramana\",\"salary\":\"4500000\",\"age\":\"28\"}";
        byte[] inputJson = jsonBody.getBytes();

        OutputStream outputStream = connection.getOutputStream();
        outputStream.write(inputJson);

        System.out.println("The response is : " + connection.getResponseCode());
        System.out.println("The response Message is : " + connection.getResponseMessage().toString());


        InputStream inputStream = connection.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = bufferedReader.readLine()) != null) {
            response.append(inputLine);
        }
        System.out.println("The response is : " + response);

    }

    public void deleteRequest() throws IOException {
        URL url = new URL("https://dummy.restapiexample.com/api/v1/delete/3662");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("DELETE");
        connection.setDoOutput(true);

        System.out.println("The response is : " + connection.getResponseCode());
        System.out.println("The response Message is : " + connection.getResponseMessage().toString());


        InputStream inputStream = connection.getInputStream();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
        String inputLine;
        StringBuffer response = new StringBuffer();
        while ((inputLine = bufferedReader.readLine()) != null) {
            response.append(inputLine);
        }
        System.out.println("The response is : " + response);

    }


    public static void main(String[] args) throws IOException {
        HttpUrlConnectionTest connectionTest = new HttpUrlConnectionTest();
        connectionTest.deleteRequest();
    }
}
