package edu.distributedsystems;
import com.example.User;
import com.example.UserRequest;
import com.example.CreateUserRequest;
import com.example.UpdateUserRequest;
import com.example.UserServiceGrpc;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import java.util.concurrent.TimeUnit;

public class UserClient {

    public static void main(String[] args) throws InterruptedException {

        String target = "localhost:8081";

        ManagedChannel channel = ManagedChannelBuilder.forTarget(target)

                .usePlaintext()
                .build();
        UserServiceGrpc.UserServiceBlockingStub stub = UserServiceGrpc.newBlockingStub(channel);

        // dummy users
        String[][] dummyUsers = {

                {"Ironman", "ironman@example.com"},
                {"Hulk", "hulk@example.com"},
                {"Batman", "batman@example.com"}

        };

        for (String[] userData : dummyUsers) {
            String name = userData[0];
            String email = userData[1];

            // Create user
            User created = stub.createUser(CreateUserRequest.newBuilder()
                    .setName(name)
                    .setEmail(email)
                    .build());

            System.out.println("Created: " + created);

            // Get user
            User fetched = stub.getUser(UserRequest.newBuilder().setId(created.getId()).build());
            System.out.println("Fetched: " + fetched);

            // Update user

            User updated = stub.updateUser(UpdateUserRequest.newBuilder()

                    .setId(created.getId())

                    .setName(name + " Updated")

                    .setEmail(email.replace("@", "@updated."))

                    .build());

            System.out.println("Updated: " + updated);

            // Delete user

            stub.deleteUser(UserRequest.newBuilder().setId(created.getId()).build());
            System.out.println("Deleted User: " + created.getId());
            System.out.println("--------------------------------------");

        }

        // shutdown
        channel.shutdown().awaitTermination(5, TimeUnit.SECONDS);

    }

}

//to build: mvn exec:java "-Dexec.mainClass=edu.distributedsystems.UserClient"
