# Justfile for Accessor API
# Foundation Framework (SF-01)
# ⚠️ ZERO HYTALE IMPORTS ALLOWED - This is the abstraction layer

# Default recipe
default: build

# ============================================================
# BUILD COMMANDS
# ============================================================

# Build the project
build:
    @echo "🔨 Building Accessor API..."
    mvn package -DskipTests
    @echo "✅ Build complete"

# Clean build artifacts
clean:
    @echo "🧹 Cleaning..."
    mvn clean

# Full rebuild
rebuild: clean build

# ============================================================
# TEST COMMANDS
# ============================================================

# Run all tests
test:
    @echo "🧪 Running tests..."
    mvn test

# Run tests with coverage
test-coverage:
    @echo "🧪 Running tests with coverage..."
    mvn test jacoco:report
    @echo "📊 Report: target/site/jacoco/index.html"

# ============================================================
# INSTALL
# ============================================================

# Install to local Maven repository
install:
    @echo "📦 Installing to local Maven repo..."
    mvn install -DskipTests
    @echo "✅ Installed"

# ============================================================
# QUALITY
# ============================================================

# Check for forbidden Hytale imports
check-imports:
    @echo "🔍 Checking for forbidden imports..."
    @if grep -r "import com\.hytale\|import com\.hypixel" src/main/java 2>/dev/null; then \
        echo "❌ ERROR: Hytale imports found!"; \
        exit 1; \
    else \
        echo "✅ No forbidden imports"; \
    fi

# Run all quality checks
check: check-imports test

# ============================================================
# DOCUMENTATION
# ============================================================

# Generate JavaDoc
docs:
    @echo "📚 Generating JavaDoc..."
    mvn javadoc:javadoc

# ============================================================
# INFO
# ============================================================

# Show project info
info:
    @echo "📋 Accessor API (SF-01)"
    @echo "   Foundation abstraction layer"
    @echo "   ⚠️ ZERO HYTALE IMPORTS ALLOWED"

# Show available recipes
help:
    @just --list
