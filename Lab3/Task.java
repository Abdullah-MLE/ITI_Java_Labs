class ApiDataException extends RuntimeException {
    public ApiDataException(String message) {
        super(message);
    }
}

class ApiService {
    public void checkStatus(int statusCode) throws ApiDataException {
        if (statusCode != 200) {
            throw new ApiDataException("API failed with status code: " + statusCode);
        }
        System.out.println("Status OK");
    }

    public void checkHasData(String response) throws ApiDataException {
        if (response.equals("{}") || response.equals("[]")) {
            throw new ApiDataException("API returned an empty JSON payload: " + response);
        }
        System.out.println("Data received: " + response);
    }
}

public class Task {
    public static void main(String[] args) {
        ApiService api = new ApiService();

        int statusCode = 200;
        String response = "{user: Matouk}";

        try {
            api.checkStatus(statusCode);
            api.checkHasData(response);
        } catch (ApiDataException e) {
            throw e;
        }          
        System.out.println("API check completed.");

    }
}