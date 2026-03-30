# AGENTS.md - Development Guidelines for Gateway Project

This document provides essential information for agentic coding agents working in this Spring Boot Gateway microservice repository.

## 🤖 Global Agents Configuration

This project uses the global agents from `~/.config/opencode/` - see full agent definitions in `@~/.config/opencode/AGENTS.md`.

### Primary Agent
- **orchestrator** - Product Owner, overall coordination

### Subagents (Level 1 - Visible)
- **scrum-master** - Sprint & backlog management

### Subagents (Level 1 - Hidden)
- **explore** - Codebase exploration
- **ui-designer** - UI/UX design
- **coder** - Implementation coordination
- **reviewer** - Code review
- **docs-writer** - Technical writing

### Subagents (Level 2 - Hidden, inside coder)
- **analyst** - Business Analyst
- **architect** - Solution Architect
- **taskman** - Task Manager
- **builder** - Backend Developer
- **frontend** - Frontend Developer
- **qa-engineer** - QA Engineer

> **Note**: Use `Task` tool with `subagent_type` to invoke these agents.

### Global Skills
50+ skills available. See full list at @~/.config/opencode/AGENTS.md

### Skills by Category

#### Analysis & Planning
`architecture-review`, `project-estimator`, `tech-debt-tracker`, `srs-writer`, `lld-writer`, `requirement-clarification`, `change-request`, `project-proposal`, `backlog-manager`, `sprint-planning`

#### Design
`design-system`, `figma-guide`, `ui-spec-writer`

#### Coding - General
`coding-convention`, `api-integration`, `database-query`, `env-setup`, `debug-and-fix`, `write-tests`, `refactor`, `deploy-guide`

#### Coding - Language Specific
`typescript-coding`, `java-coding`, `react-coding`, `frontend-styling`

#### Testing & QA
`e2e-testing`, `performance-testing`, `uat-checklist`, `dod-checker`, `production-checklist`

#### Review
`code-review`, `security-audit`, `performance-audit`, `accessibility-check`, `ui-review`

#### Deploy
`staging-deploy`, `hotfix-flow`

#### Documentation & Communication
`docs-writer`, `changelog-writer`, `sprint-review`, `client-communication`, `agent-output-convention`

### Domain Rules
- Workflow: @~/.config/opencode/rules/workflow.md
- Frontend: @~/.config/opencode/rules/frontend.md
- Backend: @~/.config/opencode/rules/backend.md
- Security: @~/.config/opencode/rules/security.md
- Testing: @~/.config/opencode/rules/testing.md
- SOLID: @~/.config/opencode/rules/solid.md
- Database: @~/.config/opencode/rules/database.md
- Performance: @~/.config/opencode/rules/performance.md
- Tools: @~/.config/opencode/rules/tools.md

---

## Build Commands

### Core Commands
```bash
# Build and test everything
./gradlew clean build test

# Quick build without tests
./gradlew build

# Run application locally
./gradlew bootRun

# Clean build artifacts
./gradlew clean
```

### Testing Commands
```bash
# Run all tests
./gradlew test

# Run single test class
./gradlew test --tests "com.tl.hp.gateway.users.CreateUserControllerTest"

# Run single test method
./gradlew test --tests "com.tl.hp.gateway.users.CreateUserControllerTest.whenRegisterSuccess"

# Run tests with coverage report
./gradlew test jacocoTestReport

# Run integration tests only
./gradlew test --tests "*IntegrationTest"
```

### Database Commands
```bash
# Run Liquibase migrations
./gradlew bootRun  # Migrations run automatically

# Validate migrations without executing
./gradlew update -Pkubernetes
```

### Docker Commands
```bash
# Start dependencies (PostgreSQL, Kafka)
docker-compose up -d postgres kafka

# Stop dependencies
docker-compose down

# View logs
docker-compose logs -f postgres
```

## Code Style Guidelines

### Project Structure
```
com.tl.hp.gateway/
├── config/           # Configuration classes (security, kafka, routes)
├── features/         # Business features organized by domain
│   ├── users/        # User management
│   └── user_files/   # File management
├── common/           # Shared components
│   ├── exception/    # Global exception handling
│   ├── enums/        # Application enums
│   └── service/      # Common service interfaces
└── communication/    # Event-driven communication
    ├── dto/          # Event DTOs
    └── pusher/       # Event publishers
```

### Naming Conventions

**Controllers:** `{Feature}Controller` (e.g., `UserController`)
**Services:** `{Feature}Service` (e.g., `UserService`)
**Repositories:** `{Feature}Repository` (e.g., `UserRepository`)
**Entities:** `{Feature}` (e.g., `User`)
**DTOs:** `{Operation}{Feature}{Type}` (e.g., `CreateUserRequest`, `ListAllUserResponse`)

### Import Organization
```java
// 1. Java standard libraries
import java.time.Instant;
import java.util.List;

// 2. Third-party libraries
import lombok.*;
import org.springframework.*;
import reactor.core.publisher.Mono;

// 3. Project imports (alphabetical)
import com.tl.hp.gateway.common.ListData;
import com.tl.hp.gateway.features.users.dto.request.CreateUserRequest;
```

### Class Annotations
```java
@Data                    // Getters, setters, toString, equals, hashCode
@Builder                 // Builder pattern
@NoArgsConstructor       // No-args constructor
@AllArgsConstructor      // All-args constructor
@Slf4j                   // Logger from Lombok
@FieldDefaults(level = AccessLevel.PRIVATE) // Private fields
```

### Entity Standards
```java
@Entity
@Table(name = "table_name")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class EntityName {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    String id;
    
    @Column(name = "column_name", nullable = false)
    String field;
    
    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;
}
```

### Service Layer Patterns
```java
// Extend common service interfaces
public interface UserService extends 
    CreateService<EntryType, CommandType>,
    UpdateService<EntryType, CommandType>,
    ListService<ListDataType, Command>,
    DeleteService<Void, IdType> {
    
    // Additional specific methods
    Mono<CustomType> specificMethod(CommandType command);
}
```

### Controller Patterns
```java
@RestController
@RequestMapping(value = ConstantURL.FEATURE_ENDPOINT)
public class FeatureController {
    @Autowired
    private FeatureService service;
    @Autowired
    private FeatureMapper mapper;
    
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping(produces = "application/json", consumes = "application/json")
    public Mono<ResponseType> create(@RequestBody @Valid RequestType request) {
        CommandType command = mapper.toCommand(request);
        return service.create(command);
    }
}
```

### Reactive Programming
```java
// Use Mono/Flux for all async operations
public Mono<User> getUser(String username) {
    return userRepository.findByUsername(username)
        .switchIfEmpty(Mono.error(new UserNotFoundException(username)))
        .map(mapper::toEntity);
}

// Use flatMap for transformations
public Mono<UserResponse> createUser(CreateUserRequest request) {
    return validateRequest(request)
        .flatMap(valid -> userService.create(valid))
        .map(mapper::toResponse);
}
```

## Testing Guidelines

### Test Structure
```java
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql", "/sql/users/insert-into-user.sql"}, 
       executionPhase = Sql.ExecutionPhase.BEFORE_TEST_CLASS)
@Sql(scripts = "/sql/delete.sql", executionPhase = Sql.ExecutionPhase.AFTER_TEST_CLASS)
class FeatureControllerTest {
    
    @Autowired
    private WebTestClient testClient;
    
    @Autowired
    private FeatureRepository repository;
    
    @Test
    @WithMockAuthAdminRole  // Custom annotation for security
    void whenFeatureOperation_thenExpectedResult() {
        // Test implementation
    }
}
```

### Test Data Management
```sql
-- src/test/resources/sql/delete.sql (cleanup)
DELETE FROM auth_user_files;
DELETE FROM auth_user_info;
DELETE FROM auth_users;

-- src/test/resources/sql/users/insert-into-user.sql (test data)
INSERT INTO auth_users (id, username, email, password, roles, is_enable, created_at, updated_at)
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'testuser', 'test@example.com', 'password', 
        ARRAY['ROLE_USER'], true, NOW(), NOW());
```

### Testcontainers Configuration
Use `ContainersConfig.java` for PostgreSQL test container. Kafka tests should use embedded Kafka or Testcontainers Kafka.

## Error Handling

### Custom Exceptions
```java
public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String username) {
        super("User not found: " + username);
    }
}
```

### Global Exception Handler
```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(UserNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ErrorResponse.builder()
                .code("USER_NOT_FOUND")
                .message(e.getMessage())
                .build());
    }
}
```

## Security Patterns

### JWT Configuration
- JWT secret and expiration in application.properties
- Custom password encoder with PBKDF2
- Method-level security with @PreAuthorize

### Security Tests
```java
@Test
@WithMockAuthAdminRole  // Admin role
void adminOnlyOperation() { }

@Test
@WithMockAuthUserRole   // User role  
void userOperation() { }

@Test
void unauthorizedOperationFails() { // No annotation = unauthorized }
```

## Database Standards

### Liquibase Migrations
- Location: `src/main/resources/db/changelog/`
- Naming: `YYYY-MM-DD-description.xml`
- Include in master changelog: `db.changelog-master.xml`

### Query Patterns
- Use @NamedNativeQuery for complex queries
- Use JPA Specifications for dynamic queries
- Prefer projections for large result sets

## Configuration Management

### Environment Profiles
- `application.properties` - Default configuration
- `application-local.properties` - Local development
- `application-test.properties` - Test configuration

### External Services
- PostgreSQL: localhost:5432 (test), configured via env vars
- Kafka: localhost:9092 (test), configured via env vars
- Nextcloud: Configured via application properties

## Development Workflow

### Before Committing
```bash
# Run full test suite
./gradlew clean build test

# Check code formatting (if configured)
./gradlew spotlessCheck

# Run security scans (if configured)
./gradlew dependencyCheckAnalyze
```

### Code Review Checklist
- [ ] Follows naming conventions
- [ ] Proper error handling
- [ ] Security annotations correct
- [ ] Tests provided and passing
- [ ] Database migrations included
- [ ] Documentation updated

## Performance Considerations

### Reactive Best Practices
- Never block in reactive chains
- Use flatMap for async operations
- Handle backpressure in large streams
- Use subscribeOn(Schedulers.boundedElastic()) for blocking operations

### Database Optimization
- Use appropriate indexes
- Consider projections for large entities
- Use batch operations for bulk updates
- Monitor slow queries with logging

## Common Pitfalls to Avoid

1. **Blocking operations in reactive chains** - Always wrap blocking calls in `Mono.fromCallable()`
2. **Missing @Valid annotation** - Always validate request bodies
3. **Forgetting security annotations** - Every endpoint should have appropriate @PreAuthorize
4. **Hardcoding test data** - Use proper test data setup with @Sql scripts
5. **Ignoring timezone** - Use UTC timezone consistently (configured in tests)
6. **Missing error handling** - Always handle potential exceptions in reactive chains

## IDE Configuration

### IntelliJ IDEA Recommended Settings
- Enable Lombok plugin
- Enable annotation processing
- Import code style from project (if .editorconfig exists)
- Configure PostgreSQL data source for development

### VS Code Extensions
- Extension Pack for Java
- Spring Boot Extension Pack
- Gradle for Java

## 🤖 Interactive Questioning Guidelines

**Use when you need additional information or clarification before proceeding with tasks**

### 🎯 When to Ask Questions

#### Before Code Analysis
```markdown
[ ] Need clarification on analysis scope?
[ ] Unclear about specific requirements?
[ ] Need to understand business context?
[ ] Unsure about priority or constraints?
```

#### Before Implementation
```markdown
[ ] Requirements ambiguous or incomplete?
[ ] Need clarification on technical approach?
[ ] Unclear about integration requirements?
[ ] Need examples of expected behavior?
[ ] Unsure about data model requirements?
```

#### During Implementation
```markdown
[ ] Encountered ambiguous API specification?
[ ] Need clarification on error handling?
[ ] Unsure about security requirements?
[ ] Need guidance on performance optimization?
[ ] Encountering unexpected technical constraints?
```

#### Before Testing
```markdown
[ ] Unclear about test scenarios to cover?
[ ] Need clarification on expected behavior?
[ ] Unsure about test data requirements?
[ ] Need guidance on edge cases?
[ ] Unclear about performance test criteria?
```

### 🔍 Question Types and Templates

#### **Requirements Clarification**
```markdown
# Template for unclear requirements
❓ **What is unclear**: [Specific requirement that needs clarification]
❓ **Current understanding**: [What you think the requirement means]
❓ **Context**: [Related features/dependencies/business rules]
❓ **Questions**: [Specific questions to clarify]
❓ **Examples needed**: [Request for examples or use cases]
```

#### **Technical Approach**
```markdown
# Template for technical questions
❓ **Problem**: [Technical challenge or decision point]
❓ **Options considered**: [Alternative approaches you're considering]
❓ **Constraints**: [Technical or business constraints]
❓ **Preferred approach**: [What you think is best and why]
❓ **Guidance needed**: [Specific technical guidance required]
```

#### **Integration Questions**
```markdown
# Template for integration issues
❓ **External service**: [Service name and API/documentation]
❓ **Integration point**: [Where integration should occur]
❓ **Data format**: [Expected input/output format]
❓ **Error handling**: [How to handle integration failures]
❓ **Authentication**: [Security requirements for integration]
```

#### **Security Questions**
```markdown
# Template for security clarifications
❓ **Security requirement**: [Specific security aspect to clarify]
❓ **User roles**: [Roles involved and permissions needed]
❓ **Data sensitivity**: [Type of data and protection required]
❓ **Compliance**: [Regulatory or compliance requirements]
❓ **Threat model**: [Security threats to consider]
```

#### **Performance Questions**
```markdown
# Template for performance requirements
❓ **Performance metric**: [Specific metric to optimize]
❓ **Target values**: [Expected performance targets]
❓ **Current baseline**: [Current performance measurements]
❓ **Constraints**: [Resource or technical limitations]
❓ **Measurement approach**: [How to measure success]
```

### 📋 Question Best Practices

#### **Ask Specific Questions**
```markdown
❌ BAD: "I'm confused about this feature"
✅ GOOD: "For the user creation feature, should passwords be hashed before validation or after validation?"

❌ BAD: "How do I implement this?"
✅ GOOD: "For the file upload feature, should I use reactive WebTestClient or MockMvc for integration tests given we're using WebFlux?"
```

#### **Provide Context**
```markdown
❌ BAD: "What should I do?"
✅ GOOD: "I'm implementing the user search feature (Issue #123). The requirement says 'advanced search' but doesn't specify which fields should be searchable. 
Current implementation has username, email, and firstName fields. 
Should I include lastName and phone in the search, or should I create a separate admin search endpoint?"
```

#### **Show Your Current Understanding**
```markdown
✅ GOOD: "Based on the authentication documentation, I understand that:
1. JWT tokens should expire after 8 hours
2. Refresh tokens are not currently implemented
3. Password complexity requires 8+ chars with mixed case

My question: Should I implement refresh token support first (Issue #45) or focus on the password complexity validation (Issue #47)? The business priority seems to be session management."
```

#### **Ask One Question at a Time**
```markdown
❌ BAD: "How do I implement caching, what cache provider should I use, how should I handle cache invalidation, and what's the TTL?"
✅ GOOD: "For the user profile caching (Issue #89), what cache provider does the team prefer: Redis, Hazelcast, or in-memory?"
✅ (Follow-up) "Once I know the cache provider, should I use spring-cache annotations or custom cache management?"
```

### 🎯 Information to Include in Questions

#### **Always Include**
```markdown
1. **Context**: What you're working on (feature/issue/bug ID)
2. **Current state**: What you've implemented so far
3. **Specific problem**: Exact issue or decision point
4. **What you've tried**: Approaches you've already considered
5. **Expected outcome**: What you're trying to achieve
```

#### **Helpful Context Examples**
```markdown
✅ GOOD CONTEXT: "I'm implementing Issue #123 (user password reset). I've created the PasswordResetController with the forgotPassword endpoint. The service layer calls UserRepository.findByEmail() and sends an email via the EmailService. 

✅ PROBLEM: "The requirement says 'reset link should expire in 1 hour' but I don't see an expiration field in the auth_user_links table. Should I: 1) Add an expiration column, or 2) Use the created_at timestamp with a 1-hour window?"

✅ TRIED: "I looked at the existing login token implementation which uses JWT with 8-hour expiration, but password reset links might need shorter expiration for security reasons."

✅ OUTCOME: "Need to know preferred approach for link expiration and whether to reuse existing token infrastructure."
```

### 🚫 Questions to Avoid

#### **Overly Broad Questions**
```markdown
❌ "How does this application work?"
❌ "Explain Spring Boot to me"
❌ "What's the best way to code?"
❌ "Fix this for me"
```

#### **Questions Answered in Documentation**
```markdown
❌ "How do I run tests?" (Check AGENTS.md first)
❌ "What's the naming convention?" (Check CODE_ANALYSIS_RULES.md first)
❌ "How do I implement a new feature?" (Check IMPLEMENTATION_RULES.md first)
```

#### **Lack of Context**
```markdown
❌ "This doesn't work" (Without code or error message)
❌ "Help with error" (Without stack trace or context)
❌ "Question" (Without any explanation)
```

### 📊 Question Response Expectations

#### **For Users to Provide**
```markdown
1. **Clear answer**: Direct response to your question
2. **Rationale**: Why the recommended approach is preferred
3. **Examples**: Code examples or configuration snippets
4. **References**: Links to relevant documentation or similar implementations
5. **Next steps**: What you should do with the information
```

#### **For Agents to Follow Up**
```markdown
1. **Acknowledge understanding**: "I understand that..."
2. **Confirm approach**: "So I should implement..."
3. **Ask follow-up if needed**: "One more question: should I also consider..."
4. **Implement solution**: Apply the guidance received
5. **Report back**: "I've implemented the approach and..."
```

### 🔗 Question-Related Commands

```bash
# Before asking questions, always check:
cat AGENTS.md | grep -A 10 "Build Commands"
cat CODE_ANALYSIS_RULES.md | grep -A 15 "Analysis Workflow"  
cat IMPLEMENTATION_RULES.md | grep -A 10 "Implementation Checklist"
ls docs/ && find docs/ -name "*feature*"

# Search for similar implementations
find src/ -name "*user*" -type f
grep -r "password.*reset" src/
grep -r "email.*service" src/

# Check related issues
find docs/issues/ -name "*password*"
find docs/bugs/ -name "*security*"
```

---

## 📚 Reference Documents

### 🔗 Code Analysis Reference
For comprehensive code analysis guidelines, methodologies, and best practices:

👉 **[CODE_ANALYSIS_RULES.md](./CODE_ANALYSIS_RULES.md)**
- **SMART Method** - Primary framework for systematic analysis
- **CODEX Method** - Secondary framework for deep technical review
- **Repository vs DAO** - Database access patterns
- **Performance & Security** - Vulnerability assessment

### 🔧 Implementation Reference
For detailed rules on implementing new features or fixing bugs:

👉 **[IMPLEMENTATION_RULES.md](./IMPLEMENTATION_RULES.md)**
- **Issue Implementation** - New features and improvements
- **Bug Fix Implementation** - Resolving existing issues
- **Testing Requirements** - Comprehensive test coverage
- **Documentation Rules** - Maintaining project docs

### 📖 Project Documentation
For complete project documentation and current state:

👉 **[docs/](./docs/)**
- **[docs/overview.md](./docs/overview.md)** - Project overview and metrics
- **[docs/features/](./docs/features/)** - Current feature documentation
- **[docs/issues/](./docs/issues/)** - Planned improvements
- **[docs/bugs/](./docs/bugs/)** - Bug tracking and resolutions

### Quick Reference
```bash
# Code analysis
cat CODE_ANALYSIS_RULES.md | grep -A 20 "SMART Method"

# Implementation rules
cat IMPLEMENTATION_RULES.md | grep -A 30 "Issue Implementation Rules"

# Documentation structure
ls docs/ && find docs/ -name "*.md"
```

---

This file should be updated when introducing new patterns, dependencies, or development practices.