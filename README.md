# Java Security & Code Quality Scanner

A comprehensive static analysis tool for Java applications that detects security vulnerabilities, code quality issues, and best practice violations using a generic rule engine architecture.

## Project Overview

This project implements a modular, extensible security scanner for Java codebases that can identify hundreds of different security vulnerabilities, code quality issues, and style violations. The scanner uses a combination of generic rule patterns and custom logic implementations to analyze Java source code.

## Project Architecture

### Core Components

```
secops_java/
├── scanner.py                 # Main entry point and orchestration
├── generic_rule_engine.py     # Generic rule processing engine
├── logic_implementations.py   # Custom detection functions (Part 1)
├── logic_implementations2.py  # Custom detection functions (Part 2)
├── vulnerability_scanner.py   # Interactive CLI interface
├── java_docs/                 # Rule metadata and configurations
├── tests/                     # Java test files for validation
└── results/                   # Scan results and reports
```

## File Usage and Workflow

### 1. scanner.py (Main Scanner Module)
**Purpose**: Primary entry point that orchestrates the entire scanning process.

**Key Functions**:
- `parse_java_file()`: Converts Java source code into an Abstract Syntax Tree (AST)
- `load_rule_metadata()`: Loads all rule definitions from the java_docs directory
- `run_scanner()`: Executes all applicable rules against target files
- `get_all_java_files()`: Recursively discovers Java files in the target directory

**Usage**:
```bash
python scanner.py <path_to_java_files> java
```

**Workflow**:
1. Loads rule metadata from `java_docs/` folder
2. Discovers all `.java` files in the specified path
3. Parses each Java file into an AST representation
4. Applies all applicable rules to each AST
5. Collects and deduplicates findings
6. Outputs results in JSON format

### 2. generic_rule_engine.py (Rule Engine Core)
**Purpose**: Implements the generic rule processing logic that can handle various types of security and quality checks.

**Key Classes**:
- `JavaGenericRule`: Main rule processor that handles different check types
- `run_rule()`: Entry point for executing individual rules

**Supported Check Types**:
- **regex_match**: Pattern matching in source code
- **property_comparison**: Value comparisons (equals, contains, etc.)
- **forbidden_value**: Blacklisted values detection
- **required_value**: Missing required values detection
- **conditional_check**: Complex conditional logic
- **custom_function**: Delegates to custom Python functions

**Workflow**:
1. Receives rule metadata and AST from scanner
2. Determines rule applicability based on required node types
3. Applies generic checks or delegates to custom functions
4. Returns violations with detailed information

### 3. logic_implementations.py & logic_implementations2.py (Custom Logic)
**Purpose**: Contains specialized detection functions for complex security and quality checks that cannot be handled by generic patterns alone.

**Categories of Functions**:

#### Security Vulnerabilities
- `custom_security_avoid_basic_auth_java()`: Detects insecure Basic Authentication usage
- `custom_security_issue_bean()`: Identifies Bean validation security issues
- `custom_security_issue_regex()`: Finds regex denial-of-service vulnerabilities
- `custom_security_prevent_activemq()`: Detects unsafe ActiveMQ configurations

#### Code Quality Issues
- `find_unused_assignments()`: Identifies unused variable assignments
- `find_unused_labels()`: Finds unreferenced labels
- `find_unused_method_parameters()`: Detects unused method parameters
- `find_unused_private_fields()`: Locates unused private class fields

#### Performance Issues
- `custom_performance_use_arrays_stream_for_primitive_arrays()`: Suggests better array handling
- `custom_VULNERABILITY_AVOID_ARRAYS_STREAM_BOXED_TYPES()`: Prevents inefficient boxing

#### Android Security
- `custom_security_accessing_android_external_storage()`: Android storage security
- `custom_android_intent_redirection()`: Intent redirection vulnerabilities

### 4. vulnerability_scanner.py (Interactive CLI)
**Purpose**: Provides a user-friendly command-line interface for running scans and managing results.

**Features**:
- Interactive file selection from the `tests/` directory
- Rule-specific filtering (e.g., `--filter=rule_id`)
- Automated result saving to `results/` directory
- Formatted output with summary statistics

**Usage**:
```bash
# Interactive mode
python vulnerability_scanner.py

# Specific file
python vulnerability_scanner.py TestFile.java

# Filter by rule
python vulnerability_scanner.py TestFile.java --filter=code_quality_avoid_deprecated

# Combined
python vulnerability_scanner.py --filter=security_basic_auth TestFile.java
```

### 5. java_docs/ (Rule Metadata Repository)
**Purpose**: Contains JSON metadata files that define the rules, their logic, and detection patterns.

**Structure**: Each file follows the naming convention `{rule_name}_metadata.json`

**Example Rule Structure**:
```json
{
  "rule_id": "code_quality_avoid_deprecated",
  "title": "Avoid using deprecated code",
  "description": "Detailed explanation of the issue",
  "defaultSeverity": "Major",
  "category": "Code Quality",
  "logic": {
    "node_types": ["Annotation", "Method", "Class"],
    "checks": [
      {
        "type": "forbidden_value",
        "property_path": ["id"],
        "forbidden_values": ["Deprecated"],
        "message": "Deprecated code should not be used"
      }
    ]
  }
}
```

### 6. tests/ (Test Cases)
**Purpose**: Contains Java files with intentional security vulnerabilities and code quality issues for testing and validation.

**Categories**:
- **Security Tests**: Files testing various security vulnerabilities
- **Quality Tests**: Code quality and style violation examples
- **Spring Framework Tests**: Spring-specific security and configuration issues
- **Android Tests**: Mobile security-related test cases

### 7. results/ (Scan Results)
**Purpose**: Stores scan results in JSON format with detailed findings information.

**Result Format**:
```json
{
  "file_scanned": "/path/to/TestFile.java",
  "vulnerabilities_found": 3,
  "findings": [
    {
      "rule_id": "security_basic_auth",
      "message": "Basic authentication should not be used",
      "line": 15,
      "status": "violation"
    }
  ]
}
```

## Scanning Workflow

### Complete Scan Process

1. **Initialization**
   - Load all rule metadata from `java_docs/`
   - Validate rule definitions and logic

2. **File Discovery**
   - Recursively find all `.java` files in target directory
   - Filter out excluded paths or files

3. **AST Generation**
   - Parse each Java file into structured AST
   - Extract classes, methods, annotations, statements
   - Preserve line number and source context information

4. **Rule Application**
   - For each rule, check if it's applicable to the current file
   - Apply generic checks (regex, property comparisons, etc.)
   - Execute custom functions when specified
   - Collect violations with detailed context

5. **Result Processing**
   - Deduplicate findings based on rule_id, file, line, and message
   - Format results with severity and impact information
   - Save to results directory with timestamps

6. **Output Generation**
   - Generate human-readable summary
   - Provide detailed violation listings
   - Support various output formats (JSON, console)

## Rule Categories

### Security Rules (200+ rules)
- **Authentication & Authorization**: Basic auth, session management, OAuth issues
- **Input Validation**: SQL injection, XSS, command injection
- **Cryptography**: Weak algorithms, improper key management
- **Android Security**: Intent vulnerabilities, storage issues
- **Web Security**: CORS, CSRF, insecure protocols

### Code Quality Rules (150+ rules)
- **Bug Prevention**: Null pointer issues, type casting problems
- **Performance**: Inefficient loops, unnecessary boxing
- **Maintainability**: Complex methods, code duplication
- **Style & Conventions**: Naming conventions, formatting

### Framework-Specific Rules (50+ rules)
- **Spring Framework**: Configuration issues, injection problems
- **JUnit Testing**: Test quality, assertion improvements
- **JPA/Hibernate**: Query optimization, entity design

## Getting Started

### Prerequisites
```bash
# Python 3.7+
pip install typing dataclasses
```

### Basic Usage
```bash
# Scan a single Java file
python scanner.py MyClass.java java

# Scan an entire project
python scanner.py /path/to/java/project java

# Interactive scanning with file selection
python vulnerability_scanner.py

# Scan with specific rule filtering
python vulnerability_scanner.py MyTest.java --filter=security_basic_auth
```

### Adding New Rules

1. **Create Rule Metadata**:
   ```bash
   # Add new rule definition
   echo '{rule_json}' > java_docs/new_rule_metadata.json
   ```

2. **Implement Custom Logic** (if needed):
   ```python
   # Add to logic_implementations.py
   def custom_new_rule_check(node):
       # Implementation here
       return True  # if violation found
   ```

3. **Test the Rule**:
   ```bash
   # Create test case
   echo '{test_java_code}' > tests/NewRuleTest.java
   python vulnerability_scanner.py NewRuleTest.java --filter=new_rule
   ```

## Extensibility

The scanner is designed for easy extension:

- **Add New Languages**: Extend the parser for other languages
- **Custom Rule Types**: Implement new generic check types
- **Integration**: REST API wrapper for CI/CD integration
- **Output Formats**: SARIF, XML, HTML reporting
- **IDE Plugins**: VS Code, IntelliJ integration

## Performance Considerations

- **Parallel Processing**: Scanner can be extended for multi-threading
- **Incremental Scans**: Only scan modified files
- **Rule Filtering**: Target specific rule categories for faster scans
- **Cache Management**: AST caching for repeated scans

## Contributing

To contribute new rules or improvements:

1. Add test cases to `tests/` directory
2. Implement rule logic in appropriate file
3. Add rule metadata to `java_docs/`
4. Validate with vulnerability scanner
5. Update documentation

This scanner provides comprehensive security and quality analysis for Java applications with an extensible, maintainable architecture suitable for enterprise environments.