compose-up:
	@docker-compose up -d

compose-down:
	@docker-compose down

migrations-local: compose-up
	@echo "Running flyway migrate on local setup ..."
	sleep 5
	DB_WRITER_URL=jdbc:postgresql://localhost:5432/ecommerce \
	DB_WRITER_USERNAME=root \
	DB_WRITER_PASSWORD=root \
	./mvnw flyway:migrate

migrations:
	@echo "Running flyway migrate"
	./mvnw flyway:migrate

run-dev: compose-up migrations-local
	@echo "Running application with profile=dev ..."
	./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

run-tests:
	@echo "Running applications tests (some tests requires containers and will be skipped if no container engine provided)"
	./mvnw clean test

run-prod:
	java -jar -Dspring.profiles.active=prod target/ecommerce-1.0.0.jar

run-prod-building: build
	java -jar -Dspring.profiles.active=prod target/ecommerce-1.0.0.jar

build:
	./mvnw clean package -DskipTests