# Threads Learning Plan

## Module 1. Fundamenty wielowątkowości

- [X] Proces vs wątek
- [X] Thread, Runnable, Callable
- [X] Cykl życia wątku
- [X] start() vs run()
- [X] Współbieżność vs równoległość
- [X] Problemy z kolejnością wykonywania

**Zadanie:** Uruchomienie kilku zadań równolegle i analiza kolejności ich wykonania.

---

## Module 2. Synchronizacja i thread safety

- [X] Race conditions
- [X] Critical sections
- [X] `synchronized`
- [X] Intrinsic locks / monitors
- [X] Visibility i atomicity
- [X] Java Memory Model – podstawy
- [X] `volatile`

**Zadanie:** Naprawienie wielowątkowego licznika, który zwraca niepoprawne wyniki.

---

## Module 3. Java Concurrency API

- [X] `ExecutorService`
- [X] Thread pools
- [X] `Future` i `Callable`
- [X] `submit()` vs `execute()`
- [X] `ScheduledExecutorService`
- [X] Shutdown i graceful termination

**Zadanie:** System przetwarzania wielu zadań z ograniczoną liczbą wątków.

---

## Module 4. Zaawansowana synchronizacja

- [X] `ReentrantLock`
- [X] `ReadWriteLock`
- [X] `AtomicInteger`, `AtomicReference`
- [X] `ConcurrentHashMap`
- [X] `BlockingQueue`
- [X] `CountDownLatch`
- [X] `CyclicBarrier`
- [X] `Semaphore`

**Zadanie:** Wielowątkowy system producentów i konsumentów.

---

## Module 5. CompletableFuture i programowanie asynchroniczne

- [X] `CompletableFuture`
- [ ] `thenApply` vs `thenCompose`
- [ ] `thenCombine`
- [ ] `allOf` / `anyOf`
- [ ] Exception handling
- [ ] Custom Executor
- [ ] Composition vs blocking

**Zadanie:** Agregowanie wyników z kilku niezależnych operacji asynchronicznych.

---

## Module 6. Nowoczesna Java

- [ ] Virtual Threads
- [ ] Platform Threads vs Virtual Threads
- [ ] Thread-per-task
- [ ] Pinning
- [ ] Structured Concurrency
- [ ] Kiedy virtual threads mają sens, a kiedy nie

**Zadanie:** Przepisanie istniejącego rozwiązania na Virtual Threads i porównanie podejść.

---

## Module 7. Problemy i wydajność

- [ ] Deadlocks
- [ ] Livelocks
- [ ] Starvation
- [ ] Thread contention
- [ ] Thread dumps
- [ ] Profilowanie
- [ ] JMH – podstawy benchmarkowania

**Zadanie:** Znalezienie i naprawienie deadlocka oraz analiza wydajności.
