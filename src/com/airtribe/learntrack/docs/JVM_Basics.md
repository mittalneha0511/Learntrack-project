**************JDK, JRE, JVM*************************
        
        ******JVM(Java Virtual Machine)******
        The engine that runs Java bytecode. It's platform-specific (different for Windows, Mac, Linux) and handles memory, execution, and garbage collection.
        
        ****JRE(Java Runtime Environment)***
        JVM + core libraries needed to run Java programs. If you only want to run Java apps, this is enough.
        
        *****JDK(Java Development Kit)******
        JRE + development tools (compiler javac, debugger, etc.) needed to develop Java programs.

        **Relationship between these three components**
                   JDK ⊃ JRE ⊃ JVM
        It basically means JDK contains JRE, which in turn contains JVM
                    ┌─────────────────────────────────┐
                    │ JDK                             │
                    │  ┌───────────────────────────┐  │
                    │  │ JRE                       │  │
                    │  │  ┌─────────────────────┐  │  │
                    │  │  │ JVM                 │  │  │
                    │  │  └─────────────────────┘  │  │
                    │  └───────────────────────────┘  │
                    └─────────────────────────────────┘

******************************What is Bytecode?******************************

Bytecode is the intermediate code generated when you compile a .java file. It's stored in .class files and is not machine code—it's a platform-independent instruction set that the JVM understands.
Source Code (.java)  →  javac  →  Bytecode (.class)  →  JVM  →  Execution
The JVM interprets or JIT-compiles this bytecode into native machine code at runtime.


*****************Write Once, Run Anywhere (WORA)*******************************

This is Java's core philosophy. When you write and compile a Java program, the bytecode produced is platform-independent. The same .class file can run on any device that has a compatible JVM—whether it's Windows, Mac, Linux, or even a smartphone.
This means developers don't need to rewrite or recompile code for different operating systems. The JVM acts as an abstraction layer, translating bytecode to the native instructions of whatever platform it's running on. You write the code once, and it runs anywhere a JVM exists.
