# H2 Database Issues - Fixes Applied

## Problems Identified and Fixed

### 1. **ID Auto-Generation Issue in BaggageServiceImpl**
**Problem:** When creating a new Baggage entity, the `convertToEntity()` method was setting the ID from the DTO:
```java
baggage.setId(dto.getId());  // WRONG - prevents auto-generation
```

This caused issues with H2 database because:
- When creating a new entity via POST, the ID should be `null` so JPA can auto-generate it
- Setting the ID manually prevents the `@GeneratedValue(strategy = GenerationType.IDENTITY)` from working properly
- H2 doesn't handle this the same way as Postman's mock responses

**Solution:** Modified the `createBaggage()` method to NOT use `convertToEntity()`. Instead, we:
1. Create a new `Baggage` entity directly
2. Set only the non-ID fields (flightId, totalBags, loadedBags)
3. Automatically set status to "PENDING" if not provided
4. Let JPA/Hibernate auto-generate the ID during save

### 2. **H2 Database Connection Pool Shutdown Issue**
**Problem:** The H2 database was being closed on VM shutdown, causing connection issues:
```
Database is already closed (to disable automatic closing at VM shutdown, add ";DB_CLOSE_ON_EXIT=FALSE" to the db URL)
```

**Solution:** Updated `application.properties`:
```properties
# Before
spring.datasource.url=jdbc:h2:mem:baggagedb

# After
spring.datasource.url=jdbc:h2:mem:baggagedb;DB_CLOSE_ON_EXIT=FALSE
```

### 3. **Server Port Configuration**
Changed server port from 8086 to 8087 to avoid conflicts when running tests.

## Files Modified

1. **src/main/java/com/project6/baggage/Service/BaggageServiceImpl.java**
   - Updated `createBaggage()` method to handle ID auto-generation correctly
   - Updated `convertToEntity()` to not set ID (ID should only be set when fetching existing entities)

2. **src/main/resources/application.properties**
   - Added `DB_CLOSE_ON_EXIT=FALSE` to H2 database URL
   - Changed server port to 8087

## How to Test

### Using Postman:
1. **Create a new baggage** (POST to http://localhost:8087/baggage/load)
   ```json
   {
     "flightId": 101,
     "totalBags": 150,
     "loadedBags": 75,
     "status": "PENDING"
   }
   ```

2. **Get all baggage** (GET http://localhost:8087/baggage)

3. **Get baggage by ID** (GET http://localhost:8087/baggage/{id})

4. **Update baggage** (PUT http://localhost:8087/baggage/{id})

5. **Complete baggage** (PUT http://localhost:8087/baggage/{id}/complete)

6. **Delete baggage** (DELETE http://localhost:8087/baggage/{id})

### Notes:
- The H2 database is in-memory, so data will be reset when the application restarts
- H2 console is available at http://localhost:8087/h2-console
  - JDBC URL: `jdbc:h2:mem:baggagedb`
  - Username: `sa`
  - Password: (leave empty)

## Why These Issues Occurred

1. **Postman vs H2:** Postman might be using a different backend that handles ID auto-generation differently. The fixes ensure JPA/Hibernate properly manages ID generation with H2's IDENTITY strategy.

2. **Database Lifecycle:** H2 in-memory databases need proper configuration to handle connection lifecycle, especially when multiple connections are involved.

## Verification

The application should now work seamlessly with H2 database without the previous errors. All CRUD operations should function correctly.
