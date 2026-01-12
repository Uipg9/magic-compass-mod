# 📚 MC_REF DOCUMENTATION INDEX

**Complete Fabric Mod Development Documentation for Minecraft 1.21.11**

Total Documentation: **Updated January 11, 2026**

---

## 📄 Files in This Package

### 1. VERSION_NOTICE.md (3 KB | 129 lines)
**⚠️ READ THIS FIRST**

Critical information about version specificity:
- Why 1.21.11 specifically (not 1.21 or 1.21.1)
- API differences between versions
- Verified configuration
- Version checking guide

**Start here if:** You want to understand why version matters

---

### 2. WORKING_VERSIONS_1.21.11.md ⭐ NEW
**✅ Actual working dependency versions**

The most important document for getting started:
- Confirmed working gradle.properties configuration
- Actual Fabric API versions that exist in Maven
- Why reference versions may not work
- Dependency version strategy
- Troubleshooting download failures

**Start here if:** You're setting up a new project RIGHT NOW

---

### 3. SETUP_VERIFICATION_CHECKLIST.md ⭐ NEW
**✅ Verify your setup is correct**

Complete checklist before starting development:
- Environment verification (Java, Gradle)
- Configuration file validation
- Code compatibility checks
- Build verification steps
- Runtime testing procedures
- Common issues quick reference

**Start here if:** You want to verify everything is set up correctly

---

### 4. API_CHANGES_1.21.md ⭐ NEW  
**🔧 Breaking changes in Minecraft 1.21.x API**

Essential for understanding compilation errors:
- NBT API changes (Optional<Integer>, Path requirements)
- NbtIo method signature changes
- Enchantment system overhaul
- Data Components introduction
- Real code examples with fixes

**Start here if:** You're getting strange compilation errors

---

### 5. QUICK_START_GUIDE.md (6 KB | 246 lines)
**⚡ Get started in 30 minutes**

Contains:
- Step-by-step setup (5 steps)
- The 3 critical rules
- Basic mod templates (copy-paste ready)
- Common errors quick reference table
- 5-day learning path

**Start here if:** You're new and want something working fast

---

### 6. TROUBLESHOOTING_CHEAT_SHEET.md (7 KB | 283 lines)
**🔧 Quick problem solving**

Organized by error type:
- Build errors (10 types)
- Runtime errors (6 types)
- Git/GitHub issues
- Debugging checklist
- Quick commands reference
- Pro tips

**Start here if:** You're stuck on a specific error

---

### 7. README.md (8 KB | 248 lines)
**📖 Navigation guide**

Contains:
- Overview of all documents
- How to use based on skill level
- Technology stack
- What we built
- Key learnings summary

**Start here if:** You want to understand what's available

---

### 8. MINECRAFT_1.21.11_FABRIC_COMPLETE_REFERENCE.md (94 KB | 3,030 lines)
**📚 The complete encyclopedia**

**18 major sections:**

1. **Environment Setup** - Software, environment variables, project creation
2. **Project Structure** - File organization, package layout
3. **Build Configuration** - build.gradle, gradle.properties, fabric.mod.json
4. **Critical Mapping Decisions** - Yarn vs Mojang Official (CRITICAL)
5. **Common Build Errors & Solutions** - 10 documented errors with solutions
6. **Code Patterns & Best Practices** - Main class, Manager, Command patterns
7. **GUI Development** - SGui library, layouts, pagination
8. **Command System** - Registration, arguments, subcommands
9. **Data Persistence (NBT)** - DataManager pattern, save/load
10. **Testing & Deployment** - Build process, installation, testing checklist
11. **Git Workflow** - Initial setup, version releases, .gitignore
12. **Generic Mod Examples** - 5 complete examples for any mod type
13. **System Implementations** - QOL Shop Mod specifics (32 systems)
14. **Complete Issue Log** - ALL 20 issues we encountered with solutions
15. **Version History** - v1.0.50 → v1.0.51 → v1.0.52 progression
16. **Lessons Learned** - What worked, what to avoid, best practices
17. **Future Expansion Ideas** - Rejected features, potential additions
18. **Real Examples from Chat** - 11 actual conversations with errors

**Start here if:** You want comprehensive understanding or reference during development

---

## 🎯 Quick Navigation Guide

### By Experience Level:

**Beginner (Never made a mod):**
1. WORKING_VERSIONS_1.21.11.md (get actual versions)
2. QUICK_START_GUIDE.md (follow step-by-step)
3. API_CHANGES_1.21.md (understand 1.21 changes)
4. Keep TROUBLESHOOTING_CHEAT_SHEET.md open
5. Refer to COMPLETE_REFERENCE.md as needed

**Intermediate (Made a mod before):**
1. WORKING_VERSIONS_1.21.11.md (verify your config)
2. API_CHANGES_1.21.md (see what changed in 1.21)
3. QUICK_START_GUIDE.md (skim for critical rules)
4. COMPLETE_REFERENCE.md Section 12 (generic examples)
5. TROUBLESHOOTING_CHEAT_SHEET.md (bookmark)

**Advanced (Experienced modder):**
1. API_CHANGES_1.21.md (breaking changes reference)
2. WORKING_VERSIONS_1.21.11.md (dependency verification)
3. COMPLETE_REFERENCE.md Section 14 (issue log)
4. COMPLETE_REFERENCE.md Section 13 (implementations)

### By Task:

**Setting up brand new project:**
→ WORKING_VERSIONS_1.21.11.md (FIRST!)
→ QUICK_START_GUIDE.md

**Debugging an error:**
→ API_CHANGES_1.21.md (if compilation errors)
→ TROUBLESHOOTING_CHEAT_SHEET.md
→ COMPLETE_REFERENCE.md Section 5 or 14

**Dependency/version issues:**
→ WORKING_VERSIONS_1.21.11.md
→ VERSION_NOTICE.md

**Learning patterns:**
→ COMPLETE_REFERENCE.md Section 6, 7, 8

**Building specific features:**
→ COMPLETE_REFERENCE.md Section 12 (generic) or 13 (our examples)

**Understanding what went wrong in our project:**
→ COMPLETE_REFERENCE.md Section 14 or 18

---

## 🔍 Search Guide

### To find information about:

**Dependency versions that actually work:**
- WORKING_VERSIONS_1.21.11.md (entire document)
- VERSION_NOTICE.md - Section "Our Verified Configuration"

**API changes in 1.21:**
- API_CHANGES_1.21.md (entire document)
- COMPLETE_REFERENCE.md - Section 5

**Mappings (Yarn vs Mojang):**
- QUICK_START_GUIDE.md - Rule #1
- COMPLETE_REFERENCE.md - Section 4
- TROUBLESHOOTING_CHEAT_SHEET.md - Error #1

**NBT API changes (Optional, Path, NbtAccounter):**
- API_CHANGES_1.21.md - Sections 1-3
- COMPLETE_REFERENCE.md - Section 9

**Component.literal() errors:**
- QUICK_START_GUIDE.md - Rule #2
- COMPLETE_REFERENCE.md - Section 5, Error #2
- COMPLETE_REFERENCE.md - Section 14, Issue #2

**GUI development:**
- COMPLETE_REFERENCE.md - Section 7
- COMPLETE_REFERENCE.md - Section 12, Example 5

**Data persistence:**
- COMPLETE_REFERENCE.md - Section 9
- API_CHANGES_1.21.md - NBT API Changes
- COMPLETE_REFERENCE.md - Section 14, Issue #9

**Enchantments (why we avoided them):**
- API_CHANGES_1.21.md - Enchantment System section
- COMPLETE_REFERENCE.md - Section 5, Error #6
- COMPLETE_REFERENCE.md - Section 14, Issue #8
- COMPLETE_REFERENCE.md - Section 18, Example #8

**Version importance:**
- VERSION_NOTICE.md (entire document)
- WORKING_VERSIONS_1.21.11.md
- COMPLETE_REFERENCE.md - Section 14, Issue #15

---

## 📊 Documentation Statistics

- **Total Files:** 8 documents
- **Total Size:** ~150 KB
- **Total Lines:** 4,500+
- **Code Examples:** 200+
- **Real Errors Documented:** 20+
- **Development Days Covered:** 5
- **Systems Documented:** 32
- **Issues Resolved:** 20/20 (100%)
- **API Changes Documented:** 7 major changes

---

## 🎓 Learning Path (5 Days)

Based on our actual development timeline:

**Day 1: Setup & First Command**
- Read: WORKING_VERSIONS_1.21.11.md, VERSION_NOTICE.md, QUICK_START_GUIDE.md
- Implement: Basic mod with one command
- Reference: COMPLETE_REFERENCE.md Sections 1-3
- Watch for: Dependency version errors, API changes

**Day 2: Manager & Data Storage**
- Read: API_CHANGES_1.21.md (NBT section), COMPLETE_REFERENCE.md Sections 6, 9
- Implement: Manager class with NBT persistence
- Reference: TROUBLESHOOTING_CHEAT_SHEET.md
- Watch for: Optional returns, Path vs File

**Day 3: GUI & Multiple Features**
- Read: COMPLETE_REFERENCE.md Section 7
- Implement: GUI with SGui, 2-3 features
- Reference: Section 12 (generic examples)
- Watch for: Component.literal() ternary issues

**Day 4: Polish & Testing**
- Read: COMPLETE_REFERENCE.md Section 10
- Implement: Testing, bug fixes, deployment
- Reference: Section 14 (issue log)
- Watch for: Edge cases, data corruption

**Day 5: Release**
- Read: COMPLETE_REFERENCE.md Section 11
- Implement: Git commit, tag, GitHub release
- Celebrate! 🎉

---

## ⚠️ Most Important Things

### The 3 Critical Rules:
1. **Use Mojang Official Mappings** for Minecraft 1.21.11
2. **Wrap ternary operators** in Component.literal()
3. **Don't forget imports** (especially java.util.*)

### The Version Rule:
**Always specify Minecraft 1.21.11 exactly** - not 1.21, not 1.21.1

### The Dependency Rule:
**Use WORKING_VERSIONS_1.21.11.md for actual versions** - reference versions may not exist yet

### The API Rule:
**Check API_CHANGES_1.21.md for breaking changes** - 1.21 changed several APIs

### The Troubleshooting Rule:
**Check logs/latest.log first** before asking for help

---

## 🚀 Getting Started Right Now

### For Brand New Setup:
1. Open WORKING_VERSIONS_1.21.11.md (5 min read) ✓
2. Open QUICK_START_GUIDE.md (follow Step 1-5) ✓
3. Open API_CHANGES_1.21.md (reference when needed) ✓
4. Keep TROUBLESHOOTING_CHEAT_SHEET.md in another window ✓
5. Start coding! 🎮

### If You Have Errors:
1. Check API_CHANGES_1.21.md for API changes
2. Check TROUBLESHOOTING_CHEAT_SHEET.md for common errors
3. Check WORKING_VERSIONS_1.21.11.md for version issues
4. Check COMPLETE_REFERENCE.md Section 14 for similar issues

---

## 📞 Support Resources

If these docs don't solve your problem:

1. **Re-read** COMPLETE_REFERENCE.md Section 14 (20 issues documented)
2. **Check** COMPLETE_REFERENCE.md Section 18 (real chat examples)
3. **Verify** your version matches ours (VERSION_NOTICE.md)
4. **Join** Fabric Discord: https://discord.gg/v6v4pMv
5. **Visit** Fabric Wiki: https://fabricmc.net/wiki/

---

## 📝 Document Change Log

**January 11, 2026:**
- Initial release
- All sections complete
- 20 issues documented
- Version emphasis added throughout
- Real chat examples included

---

**Created:** January 11, 2026  
**Version:** 1.0  
**Based On:** QOL Shop Mod development (Jan 7-11, 2026)  
**Minecraft Version:** 1.21.11 (specifically)  
**Total Development Time:** 5 days  
**Final Project Size:** 0.67 MB JAR, 15,000+ lines of code

---

*Start with VERSION_NOTICE.md, then jump into QUICK_START_GUIDE.md. Good luck! 🚀*
