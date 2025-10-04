package edu.distributedsystems;
import com.example.User;
import com.example.UserRequest;
import com.example.CreateUserRequest;
import com.example.UpdateUserRequest;
import com.example.Empty;
import com.example.UserServiceGrpc;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import io.grpc.stub.StreamObserver;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class UserServer {
    private Server server;

    public void start(int port) throws IOException {
        server = ServerBuilder.forPort(port)
                .addService(new UserServiceImpl())
                .build()
                .start();

        System.out.println("gRPC Server started on port " + port);

        // add shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("Shutting down gRPC server...");
            if (server != null) {
                server.shutdown();
            }
        }));
    }

    public void blockUntilShutdown() throws InterruptedException {
        if (server != null) {
            server.awaitTermination();
        }
    }

    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 8081;
        UserServer s = new UserServer();
        s.start(port);
        s.blockUntilShutdown();
    }

    static class UserServiceImpl extends UserServiceGrpc.UserServiceImplBase {
        private final Map<String, User> users = new ConcurrentHashMap<>();

        @Override
        public void getUser(UserRequest request, StreamObserver<User> responseObserver) {
            String id = request.getId();
            User user = users.getOrDefault(id,
                    User.newBuilder().setId("0").setName("Unknown").setEmail("N/A").build());
            responseObserver.onNext(user);
            responseObserver.onCompleted();
        }

        @Override
        public void createUser(CreateUserRequest request, StreamObserver<User> responseObserver) {
            String id = UUID.randomUUID().toString();
            User user = User.newBuilder()
                    .setId(id)
                    .setName(request.getName())
                    .setEmail(request.getEmail())
                    .build();
            users.put(id, user);
            responseObserver.onNext(user);
            responseObserver.onCompleted();
        }

        @Override
        public void updateUser(UpdateUserRequest request, StreamObserver<User> responseObserver) {
            String id = request.getId();
            User user = User.newBuilder()
                    .setId(id)
                    .setName(request.getName())
                    .setEmail(request.getEmail())
                    .build();
            users.put(id, user);
            responseObserver.onNext(user);
            responseObserver.onCompleted();
        }

        @Override
        public void deleteUser(UserRequest request, StreamObserver<Empty> responseObserver) {
            String id = request.getId();
            users.remove(id);
            responseObserver.onNext(Empty.newBuilder().build());
            responseObserver.onCompleted();
        }
    }
}


//to start server: mvn exec:java "-Dexec.mainClass=edu.distributedsystems.UserServer"
