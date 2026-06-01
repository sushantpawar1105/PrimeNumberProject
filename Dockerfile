FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY PrimeNumbers.java .

RUN javac PrimeNumbers.java

CMD ["java", "PrimeNumbers"]
