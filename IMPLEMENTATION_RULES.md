# Gateway Project - Implementation Rules

## 📋 Purpose

This document contains comprehensive rules for implementing new features and fixing bugs in the Gateway project.

---

## 🔧 Issue Implementation Rules

**Use when implementing new features or improvements from `issues/` directory**

### Before Implementation
```markdown
1. [ ] Read issue documentation thoroughly
2. [ ] Check for related issues/dependencies
3. [ ] Review existing feature documentation
4. [ ] Verify no duplicate work in progress
5. [ ] Create feature branch from develop/master
6. [ ] Update issue status: OPEN → IN_PROGRESS
```

### Implementation Process
```java
// STEP 1: Create new package structure if needed
features/new-feature/
├── NewFeatureController.java     # REST endpoints
├── NewFeatureService.java         # Business interface  
├── NewFeatureServiceImpl.java      # Business logic
├── NewFeatureRepository.java      # Simple DB operations (if needed)
├── NewFeatureDao.java           # Complex queries (if needed)
├── NewFeatureMapper.java        # DTO transformations
├── NewFeature.java             # Domain entity (if needed)
└── dto/                       # Request/Response DTOs
    ├── request/
    ├── response/
    ├── command/
    └── entry/

// STEP 2: Follow existing patterns
✅ Extend common service interfaces (CreateService, UpdateService, etc.)
✅ Use @FieldDefaults(level = AccessLevel.PRIVATE)
✅ Implement reactive patterns (Mono/Flux)
✅ Add proper security annotations (@PreAuthorize)
✅ Include validation (@Valid annotations)
✅ Use Repository/DAO separation correctly

// STEP 3: Database changes
✅ Create Liquibase migration with timestamp: YYYY-MM-DD-description.xml
✅ Add migration to db.changelog-master.xml
✅ Include necessary indexes and constraints
✅ Write update/down scripts for rollback
```

### Testing Requirements
```java
// REQUIRED TEST STRUCTURE
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql", "/sql/new-feature/insert-data.sql"})
class NewFeatureControllerTest {
    
    @Test
    @WithMockAuthAdminRole  // Security test
    void whenCreateFeature_thenReturnSuccess() { }
    
    @Test  
    void whenCreateFeatureUnauthorized_thenReturn403() { } // Unauthorized test
    
    @Test
    void whenCreateFeatureWithInvalidData_thenReturn400() { } // Validation test
}
```

### Documentation Updates Required (COMPREHENSIVE)
```markdown
1. Create feature documentation: docs/features/new-feature/overview.md
2. Update docs/overview.md with new feature
3. Create related issues if any sub-tasks identified
4. Cross-reference all related documentation
5. Update timestamps on all modified files

# COMPREHENSIVE UPDATES MEANS:
✅ Full feature documentation with API specs
✅ Architecture documentation for new components
✅ Database schema documentation
✅ Security considerations documentation
✅ Performance considerations documentation
```

### Code Review Requirements
```markdown
Every issue implementation PR must include:
- [ ] Feature code following all project patterns
- [ ] Comprehensive test coverage (unit + integration)
- [ ] Security tests with different roles
- [ ] Documentation updates completed
- [ ] Database migrations included
- [ ] Performance considerations addressed
- [ ] Error handling implemented
- [ ] Updated issue status: IN_PROGRESS → READY_FOR_REVIEW
```

---

## 🆕 New Feature vs Bug Fix: Key Differences

### **Scope & Complexity**
```markdown
# NEW FEATURE (Issue Implementation):
✅ New functionality added
✅ New packages/classes/interfaces
✅ New database schemas/migrations
✅ New API endpoints
✅ New business logic
✅ New external integrations

# BUG FIX:
✅ Existing functionality corrected
✅ Changes to existing code only
✅ Usually no new database schemas
✅ Usually no new API endpoints
✅ Fix existing business logic
✅ Fix existing integrations
```

### **Documentation Requirements**
```markdown
# NEW FEATURE (Issue Implementation):
✅ Create comprehensive feature documentation
✅ Update project overview
✅ Create new API documentation
✅ Document new architecture changes
✅ Update cross-references extensively

# BUG FIX:
❌ Only update affected existing documentation
❌ Only update bug tracking docs
❌ Only update if behavior changes significantly
❌ Minimal cross-reference updates needed
```

### **Testing Requirements**
```markdown
# NEW FEATURE (Issue Implementation):
✅ Full test suite for new functionality
✅ Integration tests for all components
✅ Security tests for new endpoints
✅ Performance tests for new features
✅ API contract tests

# BUG FIX:
✅ Regression tests to prevent reoccurrence
✅ Tests for bug scenario specifically
✅ Verify existing functionality still works
✅ Only new tests if bug introduces new scenarios
✅ Usually no new API tests needed
```

### **Code Review Focus**
```markdown
# NEW FEATURE (Issue Implementation):
✅ Architecture and design review
✅ API design review
✅ Security design review
✅ Performance design review
✅ Complete implementation review

# BUG FIX:
✅ Root cause fix verification
✅ Regression test coverage
✅ Minimal impact verification
✅ Existing functionality preservation
✅ Fix completeness verification
```

### Implementation Process
```java
// STEP 1: Create new package structure if needed
features/new-feature/
├── NewFeatureController.java     # REST endpoints
├── NewFeatureService.java         # Business interface  
├── NewFeatureServiceImpl.java      # Business logic
├── NewFeatureRepository.java      # Simple DB operations (if needed)
├── NewFeatureDao.java           # Complex queries (if needed)
├── NewFeatureMapper.java        # DTO transformations
├── NewFeature.java             # Domain entity (if needed)
└── dto/                       # Request/Response DTOs
    ├── request/
    ├── response/
    ├── command/
    └── entry/

// STEP 2: Follow existing patterns
✅ Extend common service interfaces (CreateService, UpdateService, etc.)
✅ Use @FieldDefaults(level = AccessLevel.PRIVATE)
✅ Implement reactive patterns (Mono/Flux)
✅ Add proper security annotations (@PreAuthorize)
✅ Include validation (@Valid annotations)
✅ Use Repository/DAO separation correctly

// STEP 3: Database changes
✅ Create Liquibase migration with timestamp: YYYY-MM-DD-description.xml
✅ Add migration to db.changelog-master.xml
✅ Include necessary indexes and constraints
✅ Write update/down scripts for rollback
```

### Testing Requirements
```java
// REQUIRED TEST STRUCTURE
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Import(ContainersConfig.class)
@Sql(scripts = {"/sql/delete.sql", "/sql/new-feature/insert-data.sql"})
class NewFeatureControllerTest {
    
    @Test
    @WithMockAuthAdminRole  // Security test
    void whenCreateFeature_thenReturnSuccess() { }
    
    @Test  
    void whenCreateFeatureUnauthorized_thenReturn403() { } // Unauthorized test
    
    @Test
    void whenCreateFeatureWithInvalidData_thenReturn400() { } // Validation test
}
```

### Documentation Updates Required
```markdown
1. Create feature documentation: docs/features/new-feature/overview.md
2. Update docs/overview.md with new feature
3. Create related issues if any sub-tasks identified
4. Cross-reference all related documentation
5. Update timestamps on all modified files
```

### Code Review Requirements
```markdown
Every issue implementation PR must include:
- [ ] Feature code following all project patterns
- [ ] Comprehensive test coverage (unit + integration)
- [ ] Security tests with different roles
- [ ] Documentation updates completed
- [ ] Database migrations included
- [ ] Performance considerations addressed
- [ ] Error handling implemented
- [ ] Updated issue status: IN_PROGRESS → READY_FOR_REVIEW
```

---

## 🐛 Bug Fix Implementation Rules  

**Use when fixing bugs documented in `bugs/` directory**

### Before Implementation
```markdown
1. [ ] Read bug documentation thoroughly
2. [ ] Reproduce the bug in development environment
3. [ ] Analyze root cause using SMART framework
4. [ ] Identify all affected code areas
5. [ ] Plan fix strategy (minimal vs comprehensive)
6. [ ] Create feature branch from master (hotfix) or develop
7. [ ] Update bug status: OPEN → IN_PROGRESS
```

### Root Cause Analysis Template
```java
// BUG ANALYSIS DOCUMENTATION
Bug ID: SEC-001
Files Affected: SecurityPasswordEncoder.java, UserServiceImpl.java

// ROOT CAUSE ANALYSIS
Immediate Cause: Using AES encryption for passwords
Underlying Cause: Misunderstanding of password security requirements
Contributing Factors: 
- No security review during implementation
- Missing knowledge of OWASP guidelines
- No automated security testing

// IMPACT ASSESSMENT
Security Impact: CRITICAL - Password database compromise possible
User Impact: HIGH - All user accounts at risk
Business Impact: HIGH - Reputation damage, legal issues
```

### Fix Implementation Requirements
```java
// STEP 1: Fix Strategy
PRIORITY 1: Address root cause
PRIORITY 2: Fix immediate symptoms  
PRIORITY 3: Add preventive measures
PRIORITY 4: Improve detection

// STEP 2: Fix Implementation
✅ Create comprehensive fix, not just patch
✅ Add regression tests to prevent reoccurrence
✅ Update related documentation
✅ Add monitoring/alerting if needed
✅ Consider backward compatibility

// STEP 3: Verification
✅ Fix resolves root cause
✅ No side effects introduced
✅ Performance not degraded
✅ Security not compromised
✅ All existing tests still pass
```

### Testing Requirements for Bug Fixes
```java
// REQUIRED TEST STRUCTURE
class BugFixTest {
    
    @Test
    void whenBugScenarioApplied_thenBugDoesNotOccur() {
        // Test that reproduces original bug scenario
        // Verify fix prevents the bug
    }
    
    @Test
    void whenNormalUsage_thenNoRegression() {
        // Test normal functionality still works
        // Verify no performance degradation
    }
    
    @Test
    void whenEdgeCases_thenHandledCorrectly() {
        // Test edge cases related to bug area
        // Verify robustness of fix
    }
    
    @Test
    void whenSecurityContext_thenProperlyHandled() {
        // If security bug, test different security contexts
    }
}
```

### Documentation Updates Required
```markdown
1. Update bug documentation with fix details
2. Update affected feature documentation
3. Update related issues if fix addresses them
4. Update security/performance documentation if applicable
5. Update code analysis findings
6. Update timestamps on all modified files
7. Mark bug status: IN_PROGRESS → RESOLVED
```

### Code Review Requirements for Bug Fixes
```markdown
Every bug fix PR must include:
- [ ] Root cause analysis documented
- [ ] Comprehensive fix implementation
- [ ] Regression tests preventing reoccurrence
- [ ] All existing tests still pass
- [ ] Performance impact assessed
- [ ] Security implications considered
- [ ] Updated bug documentation
- [ ] Updated feature documentation
- [ ] Bug status updated: RESOLVED
```

---

## 🔄 Implementation Workflow Summary

### Issue Implementation Workflow
```bash
1. READ Issue → 2. ANALYZE → 3. IMPLEMENT → 4. TEST → 5. DOCUMENT → 6. REVIEW
   ↓              ↓           ↓          ↓        ↓         ↓
Status: OPEN → IN_PROGRESS → IN_PROGRESS → IN_PROGRESS → READY_FOR_REVIEW → MERGED
```

### Bug Fix Workflow  
```bash
1. REPRODUCE → 2. ANALYZE → 3. FIX → 4. TEST → 5. DOCUMENT → 6. REVIEW
   ↓             ↓          ↓        ↓        ↓         ↓
Status: OPEN → IN_PROGRESS → IN_PROGRESS → IN_PROGRESS → RESOLVED → MERGED
```

### Implementation Checklists

#### Before Starting Any Implementation
```markdown
- [ ] Clear understanding of requirements
- [ ] Branch created from correct base
- [ ] Issue/bug status updated to IN_PROGRESS
- [ ] Dependencies identified and resolved
```

#### During Implementation
```markdown
- [ ] Following all project coding standards
- [ ] Writing tests alongside code (TDD approach)
- [ ] Regularly running tests to catch issues early
- [ ] Using proper logging for debugging
```

#### Before Submitting for Review
```markdown
- [ ] All code follows project patterns
- [ ] Tests have good coverage
- [ ] Documentation is updated
- [ ] No hardcoded secrets
- [ ] Performance considered
- [ ] Security reviewed
- [ ] Code is formatted correctly
```

---

## 📚 Reference Documents

### Related Documentation
- **[AGENTS.md](./AGENTS.md)** - Main agent guidelines and build commands
- **[CODE_ANALYSIS_RULES.md](./CODE_ANALYSIS_RULES.md)** - Code analysis methodologies
- **[docs/](./docs/)** - Project documentation and features

### Quick Reference
```bash
# Before implementing new features
cat IMPLEMENTATION_RULES.md | grep -A 30 "Issue Implementation Rules"

# Before fixing bugs
cat IMPLEMENTATION_RULES.md | grep -A 30 "Bug Fix Implementation Rules"

# For code review checklist
cat IMPLEMENTATION_RULES.md | grep -A 15 "Implementation Checklists"
```

---

## 🚀 New Feature Implementation Workflow

**Use when implementing completely new features from scratch**

### Phase 1: Planning & Analysis (Before Coding)

#### 1️⃣ Feature Definition
```markdown
[ ] Define feature requirements clearly
[ ] Identify user stories and acceptance criteria
[ ] Determine scope and boundaries
[ ] Identify dependencies and risks
```

#### 2️⃣ Technical Analysis
```bash
# Read codebase to understand patterns
[ ] Read AGENTS.md to understand project guidelines
[ ] Read CODE_ANALYSIS_RULES.md to understand analysis framework
[ ] Read IMPLEMENTATION_RULES.md to understand implementation rules
[ ] Study similar existing features in docs/features/
```

#### 3️⃣ Architecture Planning
```markdown
[ ] Design package structure (follow existing patterns)
[ ] Define entities/DTOs needed
[ ] Plan database schema changes
[ ] Identify external service integrations
[ ] Design API endpoints
```

#### 4️⃣ Create Documentation
```markdown
[ ] Create docs/issues/new-feature.md (planning document)
[ ] Document technical requirements
[ ] Identify security considerations
[ ] Plan testing strategy
[ ] Update docs/overview.md with new feature reference
```

### Phase 2: Setup & Infrastructure

#### 5️⃣ Project Setup
```bash
# Create feature branch
git checkout -b feature/new-feature-name develop

# Create package structure
mkdir -p src/main/java/com/tl/hp/gateway/features/new-feature/
mkdir -p src/test/java/com/tl/hp/gateway/features/new-feature/
mkdir -p src/test/resources/sql/new-feature/
```

#### 6️⃣ Database Migration
```bash
# Create Liquibase migration
touch src/main/resources/db/changelog/new-feature/YYYY-MM-DD-create-table-feature.xml

# Add to master changelog
# Edit src/main/resources/db/changelog/db.changelog-master.xml
```

### Phase 3: Implementation (Code Development)

#### 7️⃣ Core Implementation
```java
// Follow "Issue Implementation Rules" section

[ ] Create Entity class (follow pattern from existing features)
[ ] Create Repository interface (simple operations)
[ ] Create DAO interface (complex queries if needed)
[ ] Create Service interface (extend common service interfaces)
[ ] Create ServiceImpl class (business logic)
[ ] Create Mapper class (DTO transformations)
[ ] Create Request/Response/Command/Entry DTOs
```

#### 8️⃣ Controller Implementation
```java
[ ] Create Controller class
[ ] Implement REST endpoints with proper annotations
[ ] Add security annotations (@PreAuthorize)
[ ] Add validation annotations (@Valid)
[ ] Follow reactive programming patterns
```

#### 9️⃣ Configuration
```markdown
[ ] Add any required configuration properties
[ ] Update application*.properties if needed
[ ] Add any new beans to configuration classes
```

### Phase 4: Testing

#### 🧪 10️⃣ Test Implementation
```java
// Follow "Testing Requirements" section

[ ] Create Controller tests (WebTestClient)
[ ] Create Service tests (unit tests)
[ ] Create Repository/DAO tests (integration tests)
[ ] Create test data SQL scripts
[ ] Add security tests (@WithMockAuthRole)
[ ] Add validation tests
[ ] Add error handling tests
```

#### 🧪 11️⃣ Test Data Setup
```sql
[ ] Create src/test/resources/sql/new-feature/insert-data.sql
[ ] Create test data cleanup scripts
[ ] Update src/test/resources/sql/delete.sql if needed
```

#### 🧪 12️⃣ Integration Testing
```bash
[ ] Test with Testcontainers (PostgreSQL)
[ ] Test with mock external services
[ ] Test reactive chains properly
[ ] Verify database operations work correctly
```

### Phase 5: Documentation & Quality

#### 📚 13️⃣ Documentation Update
```markdown
// Follow "Documentation Updates Required" section

[ ] Create docs/features/new-feature/overview.md
[ ] Document API endpoints
[ ] Document business logic flows
[ ] Document database schema
[ ] Document security considerations
[ ] Update cross-references in related files
[ ] Update timestamps on all modified files
```

#### 🔍 14️⃣ Code Review Preparation
```bash
// Follow "Before Submitting for Review" checklist

[ ] Run full test suite: ./gradlew clean build test
[ ] Check code formatting
[ ] Verify all AGENTS.md rules followed
[ ] Verify security patterns correct
[ ] Verify reactive patterns implemented
[ ] Verify no hardcoded secrets
[ ] Check performance considerations
```

#### 📊 15️⃣ Self-Analysis
```bash
// Follow CODE_ANALYSIS_RULES.md "SMART Method"

[ ] Structure Analysis - Package organization correct?
[ ] Maintainability - Code complexity acceptable?
[ ] Architecture - Patterns followed correctly?
[ ] Risk Analysis - Security/performance issues?
[ ] Testing - Coverage adequate?
```

### Phase 6: Review & Integration

#### 👀 16️⃣ Pull Request Preparation
```markdown
[ ] Create comprehensive PR description
[ ] Link to planning documentation
[ ] Include testing instructions
[ ] Include deployment considerations
[ ] Update feature status: IN_PROGRESS → READY_FOR_REVIEW
```

#### 🔄 17️⃣ Review Process
```markdown
[ ] Address code review feedback
[ ] Update tests based on review
[ ] Update documentation based on review
[ ] Re-run tests to ensure nothing broken
[ ] Final verification against requirements
```

### Phase 7: Deployment & Finalization

#### 🚀 18️⃣ Merge & Deployment
```bash
[ ] Merge to develop branch after approval
[ ] Update issue status: READY_FOR_REVIEW → MERGED
[ ] Trigger CI/CD pipeline if configured
[ ] Deploy to staging environment for final testing
```

#### 📝 19️⃣ Final Documentation
```markdown
[ ] Update docs/issues/new-feature.md with implementation details
[ ] Move feature docs from issues/ to features/ if needed
[ ] Update project changelog
[ ] Create release notes if applicable
[ ] Archive planning documents
```

#### ✅ 20️⃣ Post-Implementation
```bash
[ ] Monitor feature performance in production
[ ] Collect user feedback
[ ] Document any issues found
[ ] Create follow-up issues if needed
[ ] Update project metrics
```

---

## 📋 New Feature Implementation Checklist

### 🔥 Must-Do (Critical)
```markdown
[ ] Read all rule documents before starting
[ ] Create documentation before implementation
[ ] Follow all AGENTS.md patterns
[ ] Implement comprehensive tests
[ ] Update documentation after implementation
```

### ⚠️ Common Pitfalls to Avoid
```markdown
❌ Skip documentation step
❌ Ignore existing patterns
❌ Forget security annotations
❌ Skip testing requirements
❌ Forget cross-references
❌ Hardcode configuration
❌ Block in reactive chains
❌ Skip code review preparation
```

### 🎯 Success Indicators
```markdown
✅ All tests pass: ./gradlew clean build test
✅ Code review approved without major changes
✅ Documentation complete and cross-referenced
✅ Feature meets all acceptance criteria
✅ No security vulnerabilities identified
✅ Performance meets requirements
✅ Production deployment successful
```

---

## 🔗 Helpful Commands for New Features

```bash
# Quick setup commands
git checkout -b feature/new-feature-name develop
mkdir -p src/main/java/com/tl/hp/gateway/features/new-feature/{dto/{request,response,command,entry}}
mkdir -p src/test/java/com/tl/hp/gateway/features/new-feature/
mkdir -p src/test/resources/sql/new-feature/

# Testing commands
./gradlew test --tests "NewFeatureTest"
./gradlew clean build test jacocoTestReport

# Documentation commands
ls docs/features/ && find docs/ -name "*.md"
cat IMPLEMENTATION_RULES.md | grep -A 20 "Issue Implementation Rules"
```

---

## 📋 Implementation Plan Documentation Rules

**MANDATORY FOR ALL IMPLEMENTATION TYPES** - Before starting any coding work, must create and follow an implementation plan file.

### 📁 Plan File Structure
```markdown
plans/
├── features/
│   └── feature-name-implementation-plan.md    # New features
├── issues/
│   └── issue-name-implementation-plan.md      # Issues/improvements
└── bugs/
    └── bug-id-fix-plan.md                   # Bug fixes
```

### 🎯 Purpose of Implementation Plans
1. **Clear roadmap** from requirements to completion
2. **Pre-implementation analysis** to avoid surprises
3. **Task tracking** for progress monitoring
4. **Quality gates** for systematic completion
5. **Documentation** of decisions and trade-offs

---

## 🚀 New Feature Implementation Plan Template

### File: `plans/features/feature-name-implementation-plan.md`

```markdown
# Feature Name Implementation Plan

## 📋 Overview
**Feature:** [Brief description]
**Priority:** [HIGH/MEDIUM/LOW]
**Estimated Effort:** [X days/weeks]
**Assigned To:** [Developer/Team]
**Target Date:** [YYYY-MM-DD]

## 🎯 Requirements Analysis
### Functional Requirements
- [ ] Requirement 1: [Description]
- [ ] Requirement 2: [Description]
- [ ] Requirement 3: [Description]

### Non-Functional Requirements
- [ ] Performance: [Specific metrics]
- [ ] Security: [Security requirements]
- [ ] Scalability: [Scalability requirements]

### Acceptance Criteria
- [ ] Criteria 1: [Measurable outcome]
- [ ] Criteria 2: [Measurable outcome]
- [ ] Criteria 3: [Measurable outcome]

## 🏗️ Technical Design
### Architecture Overview
```java
// Package structure
features/new-feature/
├── NewFeatureController.java
├── NewFeatureService.java
├── NewFeatureRepository.java
├── NewFeatureMapper.java
├── NewFeature.java
└── dto/
```

### Database Design
```sql
-- New tables/columns needed
CREATE TABLE new_feature_table (...);
-- Indexes needed
CREATE INDEX idx_new_feature ON new_feature_table(...);
```

### API Design
```markdown
# Endpoints to implement
POST /new-feature
GET /new-feature/{id}
PUT /new-feature/{id}
DELETE /new-feature/{id}
```

## 📅 Implementation Tasks

### Phase 1: Foundation (Day 1-2)
- [ ] Create package structure
- [ ] Implement entity and repository
- [ ] Create database migration
- [ ] Set up basic service structure

### Phase 2: Core Logic (Day 3-5)
- [ ] Implement business logic in service
- [ ] Create controller with endpoints
- [ ] Implement validation and error handling
- [ ] Add security annotations

### Phase 3: Integration (Day 6-7)
- [ ] Implement external service integrations
- [ ] Add event publishing to Kafka
- [ ] Implement caching if needed
- [ ] Performance optimization

### Phase 4: Testing (Day 8-9)
- [ ] Write unit tests for service layer
- [ ] Write integration tests for controller
- [ ] Write security tests
- [ ] Write performance tests
- [ ] Set up test data

### Phase 5: Documentation (Day 10)
- [ ] Create feature documentation
- [ ] Update API documentation
- [ ] Update project overview
- [ ] Create deployment guide

## 🧪 Test Strategy
### Unit Tests
- [ ] Service layer: [Coverage target %]
- [ ] Repository layer: [Coverage target %]
- [ ] Utility classes: [Coverage target %]

### Integration Tests
- [ ] API endpoints: [All endpoints tested]
- [ ] Database operations: [CRUD operations tested]
- [ ] External services: [All integrations tested]

### Security Tests
- [ ] Authentication: [Role-based access tested]
- [ ] Authorization: [Permission testing]
- [ ] Input validation: [SQL injection, XSS prevention]

## 🚨 Risk Assessment
### Technical Risks
- [ ] Risk 1: [Description + Mitigation]
- [ ] Risk 2: [Description + Mitigation]

### Schedule Risks
- [ ] Risk 1: [Description + Mitigation]
- [ ] Risk 2: [Description + Mitigation]

## 📊 Success Metrics
### Performance Metrics
- [ ] Response time < [X]ms
- [ ] Throughput > [X] requests/second
- [ ] Memory usage < [X]MB

### Quality Metrics
- [ ] Code coverage > [X]%
- [ ] Zero critical bugs
- [ ] All security tests pass

## 🔗 Dependencies
### External Dependencies
- [ ] Service 1: [API endpoint + Documentation]
- [ ] Service 2: [API endpoint + Documentation]

### Internal Dependencies
- [ ] Module 1: [Required functionality]
- [ ] Module 2: [Required functionality]

## 📝 Notes & Decisions
### Architecture Decisions
- [ ] Decision 1: [Rationale]
- [ ] Decision 2: [Rationale]

### Trade-offs
- [ ] Trade-off 1: [What was sacrificed + Why]
- [ ] Trade-off 2: [What was sacrificed + Why]

---

*Created: YYYY-MM-DD HH:mm*
*Last Updated: YYYY-MM-DD HH:mm*
*Status: PLANNED → IN_PROGRESS → COMPLETED*
```

---

## 🔧 Issue Implementation Plan Template

### File: `plans/issues/issue-name-implementation-plan.md`

```markdown
# Issue Name Implementation Plan

## 📋 Overview
**Issue:** [Issue title/description]
**Type:** [IMPROVEMENT/ENHANCEMENT/OPTIMIZATION]
**Priority:** [HIGH/MEDIUM/LOW]
**Estimated Effort:** [X days/weeks]

## 🎯 Objective
[ ] Clear statement of what needs to be achieved
[ ] Success criteria for completion

## 📊 Current State Analysis
### Current Problems
- [ ] Problem 1: [Description + Impact]
- [ ] Problem 2: [Description + Impact]

### Performance Baseline
- [ ] Current metric 1: [Current value]
- [ ] Current metric 2: [Current value]

## 🏗️ Proposed Solution
### Technical Approach
- [ ] Approach 1: [Description + Benefits]
- [ ] Approach 2: [Description + Benefits]

### Implementation Strategy
- [ ] Strategy 1: [Steps + Timeline]
- [ ] Strategy 2: [Steps + Timeline]

## 📅 Implementation Tasks

### Phase 1: Analysis (Day 1)
- [ ] Analyze current code structure
- [ ] Identify refactoring opportunities
- [ ] Plan implementation approach
- [ ] Create technical design

### Phase 2: Implementation (Day 2-X)
- [ ] Implement refactoring 1
- [ ] Implement refactoring 2
- [ ] Update related components
- [ ] Ensure backward compatibility

### Phase 3: Testing & Validation (Day X+1)
- [ ] Update existing tests
- [ ] Add new regression tests
- [ ] Performance testing
- [ ] Integration testing

## 📊 Expected Improvements
### Performance Gains
- [ ] Metric 1: [From value → To value]
- [ ] Metric 2: [From value → To value]

### Quality Improvements
- [ ] Code maintainability: [Specific improvement]
- [ ] Test coverage: [Current % → Target %]

## 🧪 Test Strategy
### Regression Tests
- [ ] Test existing functionality: [All affected areas]
- [ ] Performance regression: [Baseline comparison]

### New Tests
- [ ] Test new functionality: [Coverage areas]
- [ ] Edge case testing: [Scenarios to cover]

## 🚨 Risk Assessment
### Risks
- [ ] Risk 1: [Probability + Impact + Mitigation]
- [ ] Risk 2: [Probability + Impact + Mitigation]

## 📝 Notes & Decisions
### Technical Decisions
- [ ] Decision 1: [Rationale]
- [ ] Decision 2: [Rationale]

---

*Created: YYYY-MM-DD HH:mm*
*Last Updated: YYYY-MM-DD HH:mm*
*Status: PLANNED → IN_PROGRESS → COMPLETED*
```

---

## 🐛 Bug Fix Implementation Plan Template

### File: `plans/bugs/bug-id-fix-plan.md`

```markdown
# Bug ID: [BUG-ID] Fix Plan

## 📋 Bug Overview
**Bug ID:** [Unique identifier]
**Title:** [Brief bug title]
**Severity:** [CRITICAL/HIGH/MEDIUM/LOW]
**Status:** [OPEN → IN_PROGRESS → RESOLVED]

## 🐛 Bug Description
### Problem Statement
[ ] Clear description of the bug
[ ] Steps to reproduce
[ ] Expected vs actual behavior

### Impact Assessment
- [ ] User Impact: [Severity description]
- [ ] Business Impact: [Business consequences]
- [ ] Technical Impact: [Technical consequences]

## 🔍 Root Cause Analysis
### Investigation Results
- [ ] Root cause 1: [Description]
- [ ] Root cause 2: [Description]
- [ ] Contributing factors: [List]

### Affected Components
- [ ] File 1: [Component + Impact]
- [ ] File 2: [Component + Impact]
- [ ] File 3: [Component + Impact]

## 🛠️ Fix Strategy
### Solution Approach
- [ ] Approach 1: [Description + Pros/Cons]
- [ ] Chosen approach: [Rationale for selection]

### Implementation Plan
- [ ] Change 1: [File + Specific change]
- [ ] Change 2: [File + Specific change]
- [ ] Change 3: [File + Specific change]

### Testing Strategy
- [ ] Test scenario 1: [Reproduction test]
- [ ] Test scenario 2: [Regression test]
- [ ] Test scenario 3: [Edge case test]

## 📅 Fix Implementation Tasks

### Phase 1: Preparation (Day 1)
- [ ] Create feature branch: hotfix/bug-id
- [ ] Set up reproduction environment
- [ ] Backup current state
- [ ] Prepare rollback plan

### Phase 2: Fix Implementation (Day 1-2)
- [ ] Implement fix change 1
- [ ] Implement fix change 2
- [ ] Validate changes locally
- [ ] Test fix effectiveness

### Phase 3: Testing & Validation (Day 2-3)
- [ ] Write reproduction test
- [ ] Write regression tests
- [ ] Perform integration testing
- [ ] Performance impact assessment

### Phase 4: Documentation (Day 3)
- [ ] Update bug documentation
- [ ] Update affected feature docs
- [ ] Create fix summary
- [ ] Update cross-references

## 🧪 Test Plan
### Bug Reproduction Test
```java
@Test
void reproduceBugScenario() {
    // Test that reproduces the bug before fix
    // Verify bug exists
}
```

### Fix Verification Test
```java
@Test
void verifyBugFix() {
    // Test same scenario after fix
    // Verify bug no longer exists
}
```

### Regression Tests
```java
@Test
void ensureNoRegression() {
    // Test existing functionality
    // Ensure nothing is broken
}
```

## 🚨 Risk Assessment
### Fix Risks
- [ ] Risk 1: [Description + Mitigation]
- [ ] Risk 2: [Description + Mitigation]

### Rollback Plan
- [ ] Rollback trigger: [Conditions for rollback]
- [ ] Rollback procedure: [Steps to revert]

## 📊 Success Criteria
- [ ] Bug no longer reproducible
- [ ] All existing tests pass
- [ ] No performance degradation
- [ ] No new security issues
- [ ] Documentation updated

## 📝 Technical Notes
### Implementation Notes
- [ ] Note 1: [Technical details]
- [ ] Note 2: [Technical decisions]

### Lessons Learned
- [ ] Lesson 1: [What to avoid next time]
- [ ] Lesson 2: [Process improvements]

---

*Created: YYYY-MM-DD HH:mm*
*Last Updated: YYYY-MM-DD HH:mm*
*Status: PLANNED → IN_PROGRESS → RESOLVED*
```

---

## 🔄 Implementation Plan Workflow

### Mandatory Workflow for ALL Implementation Types
```bash
1. CREATE PLAN → 2. REVIEW PLAN → 3. APPROVE PLAN → 4. IMPLEMENT → 5. UPDATE PLAN
   ↓               ↓                ↓               ↓             ↓
Status: PLANNED → APPROVED → IN_PROGRESS → COMPLETED
```

### Step-by-Step Process

#### Step 1: Create Implementation Plan
```bash
# Choose appropriate template
cp templates/feature-plan.md plans/features/feature-name-plan.md
# OR
cp templates/issue-plan.md plans/issues/issue-name-plan.md  
# OR
cp templates/bug-fix-plan.md plans/bugs/bug-id-plan.md

# Fill in all sections before starting
```

#### Step 2: Review & Approve Plan
```markdown
[ ] Technical review completed
[ ] Risk assessment completed
[ ] Resource allocation confirmed
[ ] Timeline approved
[ ] Plan status: PLANNED → APPROVED
```

#### Step 3: Implementation Execution
```bash
# Follow the plan exactly
[ ] Implement Phase 1 tasks
[ ] Update plan with progress
[ ] Implement Phase 2 tasks
[ ] Update plan with progress
# Continue until completion
```

#### Step 4: Plan Completion
```markdown
[ ] All tasks completed
[ ] All tests passing
[ ] Documentation updated
[ ] Plan status: IN_PROGRESS → COMPLETED
[ ] Archive plan in completed/ directory
```

---

## 📁 Plan File Management

### Directory Structure
```bash
plans/
├── templates/                     # Plan templates
│   ├── feature-plan-template.md
│   ├── issue-plan-template.md
│   └── bug-fix-plan-template.md
├── features/                     # Active feature plans
├── issues/                       # Active issue plans
├── bugs/                         # Active bug fix plans
└── completed/                    # Completed plans
    ├── features/
    ├── issues/
    └── bugs/
```

### Naming Conventions
```bash
# Features
plans/features/[feature-name]-implementation-plan.md

# Issues  
plans/issues/[issue-name-or-id]-implementation-plan.md

# Bugs
plans/bugs/[bug-id]-fix-plan.md
```

### Status Tracking
```markdown
# Every plan must have status tracking
Status: PLANNED → APPROVED → IN_PROGRESS → COMPLETED → ARCHIVED

# Progress updates should be timestamped
[YYYY-MM-DD HH:mm] Phase 1 completed
[YYYY-MM-DD HH:mm] Phase 2 in progress
```

---

## 📋 Implementation Plan Checklist

### Before Starting Implementation
```markdown
✅ Implementation plan created and approved
✅ All requirements clearly defined
✅ Technical design reviewed
✅ Risk assessment completed
✅ Resource allocation confirmed
✅ Timeline established
```

### During Implementation
```markdown
✅ Following plan exactly
✅ Progress updated regularly
✅ Issues documented immediately
✅ Plan deviations justified and recorded
```

### After Implementation
```markdown
✅ All plan tasks completed
✅ Success criteria met
✅ Documentation updated
✅ Plan archived with lessons learned
```

---

*Last Updated: 2026-01-19 15:30*
*Version: 1.2.0*
*Status: ACTIVE*