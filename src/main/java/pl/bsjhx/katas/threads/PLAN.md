# Threads Learning Plan

## Module 1. Fundamenty wielowątkowości

- Proces vs wątek
- Thread, Runnable, Callable
- Cykl życia wątku
- start() vs run()
- Współbieżność vs równoległość
- Problemy z kolejnością wykonywania

**Zadanie:** Uruchomienie kilku zadań równolegle i analiza kolejności ich wykonania.

---

## Module 2. Synchronizacja i thread safety

- Race conditions
- Critical sections
- `synchronized`
- Intrinsic locks / monitors
- Visibility i atomicity
- Java Memory Model – podstawy
- `volatile`

**Zadanie:** Naprawienie wielowątkowego licznika, który zwraca niepoprawne wyniki.

---

## Module 3. Java Concurrency API

- `ExecutorService`
- Thread pools
- `Future` i `Callable`
- `submit()` vs `execute()`
- `ScheduledExecutorService`
- Shutdown i graceful termination

**Zadanie:** System przetwarzania wielu zadań z ograniczoną liczbą wątków.

---

## Module 4. Zaawansowana synchronizacja

- `ReentrantLock`
- `ReadWriteLock`
- `AtomicInteger`, `AtomicReference`
- `ConcurrentHashMap`
- `BlockingQueue`
- `CountDownLatch`
- `CyclicBarrier`
- `Semaphore`

**Zadanie:** Wielowątkowy system producentów i konsumentów.

---

## Module 5. CompletableFuture i programowanie asynchroniczne

- `CompletableFuture`
- `thenApply` vs `thenCompose`
- `thenCombine`
- `allOf` / `anyOf`
- Exception handling
- Custom Executor
- Composition vs blocking

**Zadanie:** Agregowanie wyników z kilku niezależnych operacji asynchronicznych.

---

## Module 6. Nowoczesna Java

- Virtual Threads
- Platform Threads vs Virtual Threads
- Thread-per-task
- Pinning
- Structured Concurrency
- Kiedy virtual threads mają sens, a kiedy nie

**Zadanie:** Przepisanie istniejącego rozwiązania na Virtual Threads i porównanie podejść.

---

## Module 7. Problemy i wydajność

- Deadlocks
- Livelocks
- Starvation
- Thread contention
- Thread dumps
- Profilowanie
- JMH – podstawy benchmarkowania

**Zadanie:** Znalezienie i naprawienie deadlocka oraz analiza wydajności.
