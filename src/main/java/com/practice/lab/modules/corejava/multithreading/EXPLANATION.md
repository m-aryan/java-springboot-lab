# CPU, Multitasking and Multithreading

---

## 1. CPU (Central Processing Unit)

The CPU is often responsible for executing instructions from programs. It performs basic arithmetic, logic, control, and
input/output operations specified by the instructions.

### Key Terminologies

- **Core:** An individual processing unit within a CPU. For example, a 4-core CPU can execute tasks across four cores
  simultaneously.
- **Program:** A set of instructions written in a programming language that tells a computer how to perform a specific
  task.
- **Process:** An instance of a program that is being executed. When a program runs, the Operating System (OS) creates a
  process to manage its execution.
- **Thread:** The smallest unit of execution within a process. A process can have multiple threads that share the same
  resources but can run independently.

  *Example:* Chrome can use multiple threads for different tasks, such as rendering pages, running JavaScript, and
  managing user input/output.

---

## 2. Multitasking

> The ability of an Operating System (OS) to run multiple processes concurrently.

### How Multitasking Works

- On **single-core CPUs**, this is done through rapid switching between tasks.
- On **multi-core CPUs**, true parallel execution occurs, with tasks distributed across cores.
- The OS scheduler balances the load, ensuring efficient and responsive system performance.
- Multitasking utilizes the capabilities of a CPU and its cores. When an OS performs multitasking, it can assign
  different tasks to different cores. This is more efficient than assigning all tasks to a single core.

### Example

A user can run multiple applications simultaneously, such as:

| Application      | Process   |
|------------------|-----------|
| Microsoft Word   | Process 1 |
| Google Chrome    | Process 2 |
| VLC Media Player | Process 3 |

The OS manages these applications as separate processes.

---

## 3. Multithreading

> The ability to execute multiple threads within a single process concurrently.

### Example

A web browser can use multithreading by having separate threads for:

- Rendering web pages.
- Running JavaScript.
- Managing user input/output.

This makes the browser more responsive and efficient.

### Multitasking vs. Multithreading

- Multitasking can be achieved through multithreading, where each task is divided into threads that are managed
  concurrently.
- While multitasking typically refers to running multiple applications, multithreading is more granular and deals with
  multiple threads within the same application or process.
- Multitasking operates at the process level, which is the Operating System's primary unit of resource management and
  execution.
- Multithreading operates at the thread level, where multiple threads execute within the same process.
- Multitasking allows us to run multiple applications simultaneously, while multithreading allows a single application
  to perform multiple tasks concurrently.

### Diagram: Multitasking

```text
                 MULTITASKING (Managed by OS)
                            |
             +--------------+--------------+
             |                             |
       Process (Word)                Process (Chrome)
             |                             |
       +-----+------+                +-----+------+
       |     |      |                |     |      |
     User   Spell  Document        User   Render  Download
      I/O  Checker  Editing          I/O  Pages    Files
```

*Note: Each process can contain multiple threads. The diagram shows the relationship between processes and their
internal tasks.*

---

## 4. Multithreading in Java

- Concurrent execution of two or more threads to maximize CPU utilization.
- Java's multithreading capabilities are part of the `java.lang` package, making it easy to implement concurrent
  execution.

### Multithreading in Different CPU Environments

#### 1. Single-Core Environment

- In a single-core environment, Java's multithreading is managed by the JVM and the OS.
- They switch between threads to give the illusion of concurrency.
- The threads share the single core, and time-slicing is used to manage thread execution.

#### 2. Multi-Core Environment

- In a multi-core environment, Java's multithreading can take full advantage of the available cores.
- The JVM and OS can schedule threads across multiple cores, allowing true parallel execution of threads.

### Main Thread in Java

- A thread is a lightweight unit of execution and the smallest unit of processing scheduled by the OS.
- Java supports multithreading through its `java.lang.Thread` class and the `java.lang.Runnable` interface.
- When a Java program starts, one thread begins running immediately. This is called the **main thread**.
- This thread is responsible for executing the `main()` method of a program.

### Creating Threads in Java

To create a new thread in Java, you can:

1. Extend the `Thread` class.
2. Implement the `Runnable` interface.

---

## Important Distinction

| Concurrency                                                      | Parallelism                                                           |
|------------------------------------------------------------------|-----------------------------------------------------------------------|
| Multiple tasks make progress during overlapping periods of time. | Multiple tasks execute at the exact same time on different CPU cores. |

A single-core CPU supports concurrency through context switching. A multicore CPU can support both concurrency and
parallelism.