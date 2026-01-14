package com.example.Financemancer.service;

import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.WriteResult;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Service
public class FirebaseService {

    private final Firestore firestore;

    // 1. Inject the Firestore bean created in FirebaseConfig
    public FirebaseService(Firestore firestore) {
        this.firestore = firestore;
    }

    public void writeTestData() throws ExecutionException, InterruptedException {
        // 2. Define the data you want to send
        Map<String, Object> data = new HashMap<>();
        data.put("test_field", "Data written successfully from Spring Boot");
        data.put("timestamp", System.currentTimeMillis());
        data.put("source", "Spring_Boot_App");

        // 3. Get a reference to the collection where you want to store the data
        // If the "test_data" collection doesn't exist, Firestore creates it automatically.
        DocumentReference docRef = firestore.collection("test_data").document("initial_test");

        // 4. Asynchronously set the data on the document reference
        ApiFuture<WriteResult> result = docRef.set(data);

        // 5. Block until the write operation is complete (synchronous call for testing)
        // In a real application, you might handle this asynchronously.
        result.get(); 

        System.out.println("Successfully wrote data to Firestore at: " + docRef.getPath());
    }
}