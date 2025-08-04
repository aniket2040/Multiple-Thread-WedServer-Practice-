# MultiThreading Web Server Project

A comprehensive Java-based web server project demonstrating different concurrency approaches for handling client connections. This project compares single-threaded, multi-threaded, and thread pool implementations to showcase the evolution of server architecture.

## 🚀 Project Overview

This project implements three distinct server architectures:
- **SingleThread**: Basic sequential request handling
- **MultiThreaded**: One thread per client connection
- **ThreadPool**: Reusable thread pool for efficient resource management

## 📁 Project Structure

```
MultiThreading webServer/
├── SingleThread/
│   ├── Server.java          # Basic single-threaded server
│   └── client.java          # Simple client for testing
├── MultiThreaded/
│   ├── Server.java          # Multi-threaded server with per-client threads
│   └── Client.java          # GUI-based client application
└── ThreadPool/
    └── Server.java          # Thread pool-based server
```

## 🛠️ Architecture Comparison

### 1. SingleThread Server
- **Approach**: Sequential request processing
- **Pros**: Simple implementation, easy to debug
- **Cons**: Blocks on I/O, cannot handle multiple clients simultaneously
- **Use Case**: Development/testing environments

### 2. MultiThreaded Server
- **Approach**: Creates new thread for each client connection
- **Pros**: True parallelism, handles multiple clients concurrently
- **Cons**: Thread creation overhead, resource-intensive for many connections
- **Use Case**: Moderate load applications

### 3. ThreadPool Server
- **Approach**: Reuses threads from a fixed-size pool
- **Pros**: Efficient resource usage, controlled concurrency, better scalability
- **Cons**: Fixed pool size may limit peak performance
- **Use Case**: Production environments with predictable load

## 🎯 Key Features

- **Concurrent Client Handling**: Each implementation demonstrates different concurrency strategies
- **Socket Programming**: Uses Java's `ServerSocket` and `Socket` classes
- **Thread Management**: Showcases thread lifecycle management
- **Resource Efficiency**: Compares memory and CPU usage across approaches
- **Scalability Testing**: Designed for performance comparison

## 🏃 Getting Started

### Prerequisites
- Java 8 or higher
- Terminal/Command Prompt

### Running the Servers

#### SingleThread Server
```bash
cd SingleThread
javac Server.java
java SingleThread.Server
```

#### MultiThreaded Server
```bash
cd MultiThreaded
javac Server.java
java MultiThreaded.Server
```

#### ThreadPool Server
```bash
cd ThreadPool
javac Server.java
java ThreadPool.Server
```

### Testing with Clients

#### Basic Client (SingleThread)
```bash
cd SingleThread
javac client.java
java SingleThread.client
```

#### GUI Client (MultiThreaded)
```bash
cd MultiThreaded
javac Client.java
java MultiThreaded.Client
```

## 🔧 Configuration

### Server Configuration
- **Port**: 8080 (configurable in each server)
- **Timeout**: 10 seconds (SingleThread/MultiThreaded), 700 seconds (ThreadPool)
- **Thread Pool Size**: 10 (ThreadPool server)

### Client Configuration
- **Server Host**: localhost
- **Server Port**: 8080

## 📊 Performance Comparison

| Metric | SingleThread | MultiThreaded | ThreadPool |
|--------|--------------|---------------|------------|
| **Concurrent Clients** | 1 | Unlimited | Pool Size |
| **Thread Overhead** | None | High | Low |
| **Memory Usage** | Low | High | Medium |
| **Scalability** | Poor | Good | Excellent |
| **Complexity** | Low | Medium | Medium |

## 🧪 Testing Scenarios

1. **Load Testing**: Use multiple clients to test concurrent connections
2. **Stress Testing**: Monitor resource usage under heavy load
3. **Performance Benchmarking**: Compare response times across implementations

## 📝 Code Examples

### Creating a Thread Pool Server
```java
Server server = new Server(10); // 10 threads in pool
server.threadPool.execute(() -> server.handleClient(clientSocket));
```

### Handling Client Connections
```java
Socket clientSocket = serverSocket.accept();
// ThreadPool approach
server.threadPool.execute(() -> handleClient(clientSocket));
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-concurrency-model`)
3. Commit your changes (`git commit -am 'Add new concurrency model'`)
4. Push to the branch (`git push origin feature/new-concurrency-model`)
5. Create a Pull Request

## 📈 Future Enhancements

- [ ] Add HTTP protocol support
- [ ] Implement connection pooling
- [ ] Add metrics collection (response time, throughput)
- [ ] Support for WebSocket connections
- [ ] Add configuration file support
- [ ] Implement graceful shutdown

## 🐛 Troubleshooting

### Common Issues
1. **Port Already in Use**: Change port number in server code
2. **Connection Refused**: Ensure server is running before starting client
3. **Thread Starvation**: Increase thread pool size for ThreadPool server

### Debug Mode
Add `-Djava.util.logging.config.file=logging.properties` to enable detailed logging

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 🙋‍♂️ Support

For questions or support, please open an issue in the project repository.

---

**Note**: This project is designed for educational purposes to demonstrate different concurrency approaches in Java networking applications.
