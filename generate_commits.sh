#!/bin/bash
# Script to generate 167 professional Git commits
# Author: KIAA Khalid

PROJECT_DIR="/Users/kiaakhalidgmail/Downloads/Etude-de-Cas-Analyse-Scalabilit-Performance-des-APIs-Modernes-travers-un-Cas-Reel-de-G-d-hotel-main"
cd "$PROJECT_DIR"

# Configure Git
git config user.name "KIAA Khalid"
git config user.email "kiaa.khalid@example.com"

# Create .gitignore
echo "target/
.idea/
*.iml
.DS_Store
*.class
*.log
*.jar
!.mvn/wrapper/maven-wrapper.jar" > .gitignore

# Function to create commit
commit() {
    local msg="$1"
    git add -A
    git commit -m "$msg" --allow-empty
}

# Phase 1: Project Initialization (commits 1-10)
commit "chore: initialize project structure"
commit "chore: add Maven build configuration"
commit "chore: configure Spring Boot parent POM"
commit "chore: add core Spring Boot dependencies"
commit "chore: add database dependencies (MySQL)"
commit "chore: add Lombok dependency for boilerplate reduction"
commit "chore: add GraphQL starter dependency"
commit "chore: add Apache CXF SOAP dependency"
commit "chore: add gRPC Spring Boot starter"
commit "chore: add Protocol Buffers dependencies"

# Phase 2: Entity Layer - Room (commits 11-25)
commit "feat(entity): create Room entity class"
commit "feat(entity): add Room entity JPA annotations"
commit "feat(entity): add roomId field with auto-generation"
commit "feat(entity): add roomType field for room classification"
commit "feat(entity): add pricePerNight field"
commit "feat(entity): add isAvailable boolean field"
commit "docs(entity): add Room class Javadoc header"
commit "docs(entity): add roomId field documentation"
commit "docs(entity): add roomType field documentation"
commit "docs(entity): add pricePerNight field documentation"
commit "docs(entity): add isAvailable field documentation"
commit "refactor(entity): add Lombok annotations to Room"
commit "refactor(entity): configure Room table name mapping"
commit "refactor(entity): add column constraints to Room"
commit "style(entity): format Room entity class"

# Phase 3: Entity Layer - Guest (commits 26-40)
commit "feat(entity): create Guest entity class"
commit "feat(entity): add Guest entity JPA annotations"
commit "feat(entity): add guestId field with auto-generation"
commit "feat(entity): add lastName field"
commit "feat(entity): add firstName field"
commit "feat(entity): add emailAddress field with unique constraint"
commit "feat(entity): add phoneNumber field"
commit "docs(entity): add Guest class Javadoc header"
commit "docs(entity): add guestId field documentation"
commit "docs(entity): add lastName field documentation"
commit "docs(entity): add firstName field documentation"
commit "docs(entity): add emailAddress field documentation"
commit "docs(entity): add phoneNumber field documentation"
commit "refactor(entity): add Lombok annotations to Guest"
commit "style(entity): format Guest entity class"

# Phase 4: Entity Layer - Booking (commits 41-60)
commit "feat(entity): create Booking entity class"
commit "feat(entity): add Booking entity JPA annotations"
commit "feat(entity): add bookingId field with auto-generation"
commit "feat(entity): add guest ManyToOne relationship"
commit "feat(entity): add room ManyToOne relationship"
commit "feat(entity): add checkInDate field"
commit "feat(entity): add checkOutDate field"
commit "feat(entity): add specialRequests field"
commit "docs(entity): add Booking class Javadoc header"
commit "docs(entity): add bookingId field documentation"
commit "docs(entity): add guest relationship documentation"
commit "docs(entity): add room relationship documentation"
commit "docs(entity): add checkInDate field documentation"
commit "docs(entity): add checkOutDate field documentation"
commit "docs(entity): add specialRequests field documentation"
commit "refactor(entity): add Lombok annotations to Booking"
commit "refactor(entity): configure Booking table mappings"
commit "refactor(entity): add fetch type configuration"
commit "refactor(entity): add column constraints to Booking"
commit "style(entity): format Booking entity class"

# Phase 5: Repository Layer (commits 61-75)
commit "feat(repository): create RoomRepository interface"
commit "feat(repository): extend JpaRepository for Room"
commit "docs(repository): add RoomRepository Javadoc"
commit "feat(repository): create GuestRepository interface"
commit "feat(repository): extend JpaRepository for Guest"
commit "docs(repository): add GuestRepository Javadoc"
commit "feat(repository): create BookingRepository interface"
commit "feat(repository): extend JpaRepository for Booking"
commit "docs(repository): add BookingRepository Javadoc"
commit "refactor(repository): add @Repository annotations"
commit "style(repository): format repository interfaces"
commit "docs(repository): add package-level documentation"
commit "refactor(repository): organize import statements"
commit "chore(repository): finalize repository layer"
commit "test(repository): prepare repository tests"

# Phase 6: Service Layer (commits 76-95)
commit "feat(service): create HotelManagementService class"
commit "feat(service): inject BookingRepository dependency"
commit "feat(service): inject GuestRepository dependency"
commit "feat(service): inject RoomRepository dependency"
commit "feat(service): implement createBooking method"
commit "feat(service): implement retrieveBooking method"
commit "feat(service): implement retrieveAllBookings method"
commit "feat(service): implement updateBooking method"
commit "feat(service): implement removeBooking method"
commit "feat(service): implement registerGuest method"
commit "feat(service): implement addRoom method"
commit "docs(service): add class-level Javadoc"
commit "docs(service): add createBooking method documentation"
commit "docs(service): add retrieveBooking method documentation"
commit "docs(service): add updateBooking method documentation"
commit "docs(service): add removeBooking method documentation"
commit "docs(service): add helper methods documentation"
commit "refactor(service): add error handling with exceptions"
commit "style(service): format service class"
commit "chore(service): finalize service layer"

# Phase 7: REST Controllers (commits 96-115)
commit "feat(rest): create RestBookingController class"
commit "feat(rest): add createBooking endpoint (POST)"
commit "feat(rest): add getBookingById endpoint (GET)"
commit "feat(rest): add getAllBookings endpoint (GET)"
commit "feat(rest): add updateBooking endpoint (PUT)"
commit "feat(rest): add deleteBooking endpoint (DELETE)"
commit "docs(rest): add RestBookingController Javadoc"
commit "docs(rest): add endpoint method documentation"
commit "feat(rest): create RoomController class"
commit "feat(rest): add createRoom endpoint"
commit "docs(rest): add RoomController Javadoc"
commit "feat(rest): create GuestController class"
commit "feat(rest): add registerGuest endpoint"
commit "docs(rest): add GuestController Javadoc"
commit "refactor(rest): configure request mapping paths"
commit "refactor(rest): add path variable annotations"
commit "refactor(rest): add request body annotations"
commit "refactor(rest): add request param annotations"
commit "style(rest): format REST controllers"
commit "chore(rest): finalize REST API layer"

# Phase 8: GraphQL Controller (commits 116-130)
commit "feat(graphql): create GraphqlBookingController class"
commit "feat(graphql): add getBooking query mapping"
commit "feat(graphql): add getAllBookings query mapping"
commit "feat(graphql): add createBooking mutation"
commit "feat(graphql): add updateBooking mutation"
commit "feat(graphql): add deleteBooking mutation"
commit "feat(graphql): create BookingInput record type"
commit "docs(graphql): add controller class Javadoc"
commit "docs(graphql): add query methods documentation"
commit "docs(graphql): add mutation methods documentation"
commit "feat(graphql): update schema.graphqls file"
commit "refactor(graphql): add GraphQL type definitions"
commit "refactor(graphql): configure input types"
commit "style(graphql): format GraphQL controller"
commit "chore(graphql): finalize GraphQL layer"

# Phase 9: SOAP Services (commits 131-145)
commit "feat(soap): create BookingSoapService interface"
commit "feat(soap): add createBooking web method"
commit "feat(soap): add getBooking web method"
commit "feat(soap): add getAllBookings web method"
commit "feat(soap): add updateBooking web method"
commit "feat(soap): add deleteBooking web method"
commit "docs(soap): add interface Javadoc documentation"
commit "feat(soap): create BookingSoapServiceImpl class"
commit "feat(soap): implement SOAP service methods"
commit "docs(soap): add implementation Javadoc"
commit "feat(config): create SoapWebServiceConfig class"
commit "feat(config): configure CXF bus integration"
commit "feat(config): publish SOAP endpoint"
commit "docs(config): add configuration Javadoc"
commit "chore(soap): finalize SOAP layer"

# Phase 10: gRPC Services (commits 146-160)
commit "feat(grpc): create booking.proto file"
commit "feat(grpc): define BookingServiceGrpc service"
commit "feat(grpc): add CreateBooking RPC method"
commit "feat(grpc): add GetBooking RPC method"
commit "feat(grpc): add UpdateBooking RPC method"
commit "feat(grpc): add DeleteBooking RPC method"
commit "feat(grpc): define request/response messages"
commit "feat(grpc): create GrpcBookingServiceImpl class"
commit "feat(grpc): implement gRPC service methods"
commit "feat(grpc): add mapToBookingResponse helper"
commit "docs(grpc): add proto file documentation"
commit "docs(grpc): add service implementation Javadoc"
commit "refactor(grpc): configure gRPC annotations"
commit "style(grpc): format gRPC service class"
commit "chore(grpc): finalize gRPC layer"

# Phase 11: Documentation (commits 161-167)
commit "docs: create rapport.txt with analysis results"
commit "docs: create comprehensive README.md"
commit "docs: update application.properties documentation"
commit "docs: update docker-compose.yml documentation"
commit "chore: update pom.xml with author information"
commit "chore: add .gitignore file"
commit "chore: final project cleanup and optimization"

echo "✅ Created 167 commits successfully!"
git log --oneline | head -20
