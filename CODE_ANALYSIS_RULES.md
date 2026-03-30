# Gateway Project - Code Analysis Rules

## 📚 Purpose

This document contains comprehensive rules and methodologies for analyzing code quality, security, performance, and architecture in the Gateway project.

---

## 🔍 Code Analysis Rules

### Primary Analysis Framework: **SMART Method**

#### **S** - **Structure Analysis**
```java
// Analyze code structure first
1. Package organization follows domain-driven design?
2. Repository/DAO separation of concerns?
3. Dependency flow correct (no circular dependencies)?
4. Proper use of Spring annotations?
5. Clear separation between simple and complex queries?

Repository vs DAO Pattern Analysis:
├── Repository Layer (Simple Operations)
│   ├── ✅ CRUD operations (create, read, update, delete)
│   ├── ✅ Existence checks (existsByUsername, existsByEmail)
│   ├── ✅ Simple counts and statistics
│   └── ✅ Single-table queries
│
└── DAO Layer (Complex Operations) 
    ├── ✅ Complex native queries with multiple joins
    ├── ✅ Complex search/filter conditions
    ├── ✅ Aggregation queries
    ├── ✅ Pagination with complex sorting
    └── ✅ Database-specific optimizations

Example correct structure: User feature
├── ✅ UserService implements UserService interface  
├── ✅ UserRepository for basic CRUD operations
├── ✅ UserDao for complex native queries
├── ✅ Clear separation of concerns
└── ❌ Mixes blocking & reactive patterns (ISSUE)

Repository Usage Examples:
✅ CORRECT: Simple operations
public interface UserRepository extends JpaRepository<User, String> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    @Modifying @Query("update User u set u.lastLogin = :time where u.username = :username")
    void updateLastLogin(@Param("username") String username, @Param("time") Instant time);
}

DAO Usage Examples:  
✅ CORRECT: Complex queries with joins
@Query(value = """
    select u.id, u.username, u.email, u.is_enable as enable,
           aui.first_name as firstName, aui.last_name as lastName
    from auth_users u
    inner join auth_user_info aui on u.id = aui.auth_user_id
    where (:username = '' or u.username ilike concat('%', :username, '%'))
      and (:email = '' or u.email ilike concat('%', :email, '%'))
    order by u.username asc
    offset :page rows fetch next :size rows only
    """, nativeQuery = true)
List<UserListEntry> searchUsers(String username, String email, int page, int size);

❌ INCORRECT: Using Repository for complex queries
@Query(value = "select * from auth_users u inner join auth_user_info aui ...", nativeQuery = true)
// This should be in DAO layer

❌ INCORRECT: Using DAO for simple operations  
User findByUsername(String username);
// This should be in Repository layer
```

#### **M** - **Maintainability Assessment**
```java
// Evaluate maintainability factors
1. Method complexity (< 20 lines preferred)
2. Cyclomatic complexity (< 10)
3. Code duplication detection
4. Naming clarity and consistency

Example method analysis:
public Mono<CreateUserEntry> create(CreateUserCommand createUserCommand) {
    // ✅ Single responsibility
    // ✅ Clear naming
    // ❌ Too many blocking operations (ISSUE)
}
```

#### **A** - **Architecture Validation**
```java
// Verify architectural patterns
1. Reactive programming consistency?
2. Repository/DAO separation correct?
3. Transaction management proper?
4. Exception handling strategy?
5. Caching strategy implemented?

Repository vs DAO Architecture Rules:
├── Repository Layer (Domain-focused)
│   ├── ✅ Domain entity operations
│   ├── ✅ Business-level queries
│   ├── ✅ Spring Data methods (save, findById, delete)
│   └── ❌ Native queries for complex joins
│
├── DAO Layer (Data-focused)
│   ├── ✅ Complex native queries
│   ├── ✅ Multi-table joins
│   ├── ✅ Database-specific operations
│   └── ❌ Simple CRUD operations
│
└── Service Layer (Business Logic)
    ├── ✅ Uses Repository for basic operations
    ├── ✅ Uses DAO for complex queries
    ├── ✅ Business rules implementation
    └── ❌ Direct database access

Architecture issues found:
❌ Blocking JPA operations in reactive chains
❌ Missing @Transactional for reactive operations
❌ Repository used for complex native queries
❌ DAO used for simple existence checks
```

#### **R** - **Risk Identification**
```java
// Identify security & performance risks
1. Security vulnerabilities (OWASP Top 10)
2. Performance bottlenecks
3. Data integrity issues
4. Resource leaks

Critical risks found:
❌ Passwords encrypted not hashed (SECURITY)
❌ Secrets hardcoded (SECURITY)
❌ N+1 queries (PERFORMANCE)
```

#### **T** - **Testing Coverage**
```java
// Analyze test coverage and quality
1. Unit tests for business logic?
2. Integration tests for data flow?
3. Security tests implemented?
4. Edge cases covered?

Test gaps identified:
❌ No integration tests for password flow
❌ Missing security tests for endpoints
✅ Good controller test coverage
```

### Secondary Analysis Framework: **CODEX Method**

#### **C** - **Complexity Metrics**
```java
// Use these metrics to measure complexity
• Cognitive Complexity: < 15
• Cyclomatic Complexity: < 10  
• Method Length: < 30 lines
• Class Length: < 300 lines
• Parameter Count: < 5 parameters

Example analysis:
Method retrieves() - Line 162-214
├── Cognitive Complexity: 8 ✅
├── Lines: 52 ❌ (too long)
└── Parameters: 1 ✅
```

#### **O** - **Object-Oriented Principles**
```java
// Check SOLID principles
• Single Responsibility: Each class one reason to change
• Open/Closed: Open for extension, closed for modification
• Liskov Substitution: Subtypes replaceable
• Interface Segregation: Small, focused interfaces
• Dependency Inversion: Depend on abstractions

SOLID violations found:
❌ UserServiceImpl has multiple responsibilities
❌ Service interfaces too broad
```

#### **D** - **Design Patterns**
```java
// Identify and evaluate design patterns
• Creational: Builder, Factory, Singleton
• Structural: Adapter, Decorator, Proxy
• Behavioral: Strategy, Observer, Command

Patterns implemented:
✅ Builder pattern in entities
✅ Strategy pattern in password encoding
❌ Missing Factory for external services
```

#### **E** - **Exception Handling**
```java
// Analyze exception handling strategy
• Specific exception types
• Proper error propagation
• Recovery mechanisms
• Logging strategy

Exception issues:
❌ Generic Exception catching
❌ Silent failures in KafkaProducer
❌ Missing recovery strategies
```

#### **X** - **eXtreme Programming Practices**
```java
// Check XP practices
• Pair programming readiness
• Continuous integration friendliness
• Refactoring opportunities
• Simple design principle

XP assessment:
✅ Code is readable
❌ Complex methods need refactoring
✅ Good use of builders
```

### Alternative Frameworks You Can Use

#### **1. COMET Framework** (for microservices)
```java
C - Communication patterns analysis
O - Observability implementation  
M - Maintainability evaluation
E - Error handling assessment
T - Testing strategy review
```

#### **2. FOCUS Method** (for feature analysis)
```java
F - Functionality verification
O - Performance optimization
C - Compliance checking
U - Usability evaluation
S - Security assessment
```

#### **3. FAST Framework** (for quick analysis)
```java
F - Find obvious issues first
A - Assess architecture patterns
S - Scan for security problems  
T - Test coverage analysis
```

---

## 🏗️ Repository vs DAO Best Practices

### When to Use Repository:
```java
// Simple CRUD operations
✅ save(), findById(), delete(), findAll()

// Single entity queries  
✅ findByUsername(String username)
✅ existsByEmail(String email)

// Simple updates with @Modifying
✅ updateLastLogin(String username, Instant time)

// Count operations
✅ count(), countByStatus(Status status)
```

### When to Use DAO:
```java
// Complex joins with multiple tables
✅ Users + UserInfo + UserFiles joins
✅ Aggregation with GROUP BY
✅ Window functions
✅ Database-specific functions

// Dynamic filtering with multiple optional parameters
✅ Advanced search with 10+ optional filters
✅ Complex conditional WHERE clauses
✅ Dynamic ORDER BY with multiple fields

// Performance-critical queries
✅ Optimized native queries for reports
✅ Bulk operations
✅ Database hints and optimization
```

### Current Project Implementation:
```java
// ✅ CORRECT: UserRepository (Simple operations)
public interface UserRepository extends JpaRepository<User, String> {
    // Basic CRUD - Simple ✓
    Optional<User> findByUsername(String username);
    
    // Existence checks - Simple ✓
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    
    // Simple updates - Simple ✓
    @Modifying @Query("update User u set u.lastLogin = :time where u.username = :username")
    void updateLastLogin(@Param("username") String username, @Param("time") Instant time);
}

// ✅ CORRECT: UserDao (Complex operations)
public interface UserDao {
    // Complex join - Complex ✓
    List<UserListEntry> listAll(String username, String email, String enable, 
                                String firstName, String lastName, String refName, 
                                String phone, String address, int page, int size);
}

// ✅ CORRECT: Service layer usage
public Mono<ListData<ListAllUserEntry>> list(ListAllUserCommand command) {
    // Simple count using Repository
    int total = userRepository.total(/*simple filters*/);
    
    // Complex search using DAO  
    List<ListAllUserEntry> entries = userDao.listAll(/*complex filters*/);
    
    return Mono.just(buildResponse(entries, total));
}
```

### Anti-Patterns to Avoid:
```java
// ❌ WRONG: Complex queries in Repository
@Query(value = """
    select u.id, u.username, u.email, 
           aui.first_name, aui.last_name
    from auth_users u
    inner join auth_user_info aui on u.id = aui.auth_user_id
    where (:username = '' or u.username ilike concat('%', :username, '%'))
    """, nativeQuery = true)
List<UserComplexDto> searchComplex(String username); // Should be in DAO!

// ❌ WRONG: Simple operations in DAO
User findByUsername(String username); // Should be in Repository!

// ❌ WRONG: Business logic in DAO/Repository
public interface UserRepository {
    // Business validation should be in Service layer!
    boolean validateUserBusinessRules(User user);
}
```

---

## 🎯 Recommended Analysis Workflow

### Phase 1: Quick Scan (5 minutes)
```bash
1. Search for security keywords: "password", "secret", "token", "auth"
2. Search for performance issues: "for(", "while(", "catch(Exception"
3. Check database queries: "@Query", nativeQuery = true"
4. Review Repository vs DAO separation
5. Review test files: "*Test.java", coverage gaps
```

### Phase 2: Deep Analysis (15-20 minutes)
```bash
1. Apply SMART framework to main classes
2. Check architectural consistency
3. Verify Repository/DAO separation
4. Verify reactive patterns compliance
5. Analyze error handling strategies
```

### Phase 3: Risk Prioritization (5 minutes)
```bash
1. Security issues (P0 - Must fix immediately)
2. Repository/DAO anti-patterns (P1 - High priority)
3. Performance bottlenecks (P1 - Fix in current sprint)
4. Maintainability issues (P2 - Technical debt)
5. Code quality improvements (P3 - Nice to have)
```

---

## 📊 Code Quality Metrics Template

```java
// Use this template for systematic analysis
public class CodeAnalysisReport {
    // Security Analysis
    boolean passwordHashingCorrect;
    boolean secretsExternalized;
    boolean inputValidationPresent;
    boolean authenticationFlowsSecure;
    
    // Performance Analysis  
    boolean reactivePatternsUsed;
    boolean nplus1QueriesPresent;
    boolean cachingImplemented;
    boolean databaseQueriesOptimized;
    
    // Architecture Analysis
    boolean separationOfConcerns;
    boolean dependencyFlowCorrect;
    boolean designPatternsUsed;
    boolean solidPrinciplesFollowed;
    
    // Testing Analysis
    boolean unitTestsPresent;
    boolean integrationTestsPresent;
    boolean securityTestsPresent;
    boolean edgeCasesCovered;
    
    // Overall Score
    double calculateOverallScore() {
        // Weighted scoring based on priorities
        return (securityScore * 0.4) + 
               (performanceScore * 0.3) + 
               (architectureScore * 0.2) + 
               (testingScore * 0.1);
    }
}
```

---

## 🔗 Related Documentation

### Implementation Guidelines
For detailed rules on implementing new features or fixing bugs, see:

👉 **[IMPLEMENTATION_RULES.md](./IMPLEMENTATION_RULES.md)**

#### Available Implementation Rules:
- **Issue Implementation Rules** - For new features and improvements
- **Bug Fix Implementation Rules** - For resolving existing bugs
- **Testing Requirements** - Comprehensive test coverage
- **Documentation Rules** - Maintaining project docs

#### Quick Reference:
```bash
# Before implementing new features
cat IMPLEMENTATION_RULES.md | grep -A 30 "Issue Implementation Rules"

# Before fixing bugs
cat IMPLEMENTATION_RULES.md | grep -A 30 "Bug Fix Implementation Rules"

# For code review checklist
cat IMPLEMENTATION_RULES.md | grep -A 15 "Implementation Checklists"
```

### Agent Guidelines
For main agent guidelines, build commands, and project setup:

👉 **[AGENTS.md](./AGENTS.md)** - Primary agent guidelines and build commands

---

*Last Updated: 2026-01-19 14:45*
*Version: 1.0.0*
*Status: ACTIVE*