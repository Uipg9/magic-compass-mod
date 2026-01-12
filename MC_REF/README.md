# MC_REF - Minecraft 1.21.11 Fabric Mod Development Reference

**Complete documentation for Fabric mod development on Minecraft 1.21.11**

**⚠️ CRITICAL VERSION NOTICE: All documentation is for Minecraft 1.21.11 specifically**

This folder contains everything you need to create, debug, and deploy Fabric mods for Minecraft 1.21.11, compiled from real-world development experience building a 32-system mod over 5 days.

---

## 📚 What's Inside

### 1. **MINECRAFT_1.21.11_FABRIC_COMPLETE_REFERENCE.md** (Main Document)
The complete, comprehensive guide covering:
- Environment setup & project structure
- Build configuration (critical mapping decisions)
- 10+ common errors with real examples and solutions
- Code patterns for managers, commands, and GUIs
- GUI development with SGui library
- NBT data persistence
- Testing & deployment workflows
- Generic mod examples (teleportation, custom items, events, etc.)
- Specific implementations from the QOL Shop Mod project
- Real chat history examples with actual errors we encountered
- Quick reference guides
- Version history and lessons learned

**Best for:** In-depth learning, reference during development, understanding the "why"

---

### 2. **QUICK_START_GUIDE.md**
Get up and running in 30 minutes:
- Step-by-step setup
- 3 critical rules that prevent 90% of errors
- Basic mod templates (ready to copy-paste)
- Common errors with quick fixes table
- Learning path (5-day progression)

**Best for:** First-time mod creators, quick project setup, getting something working fast

---

### 3. **TROUBLESHOOTING_CHEAT_SHEET.md**
Quick reference for when things go wrong:
- Build errors (organized by error type)
- Runtime errors
- Git/GitHub issues
- Debugging checklist
- Quick commands reference
- Most common mistakes
- Pro tips

**Best for:** Debugging, quick lookups when stuck, experienced developers who know what they're doing

---

## 🎯 How to Use This Documentation

### If you're brand new to Fabric modding:
1. Start with **QUICK_START_GUIDE.md**
2. Follow it step-by-step to create your first mod
3. Keep **TROUBLESHOOTING_CHEAT_SHEET.md** open while coding
4. Refer to **COMPLETE_REFERENCE.md** when you need deeper understanding

### If you have some experience:
1. Skim **QUICK_START_GUIDE.md** for the 3 critical rules
2. Use **COMPLETE_REFERENCE.md** Section 11 (Generic Examples) for code patterns
3. Keep **TROUBLESHOOTING_CHEAT_SHEET.md** bookmarked

### If you're debugging an error:
1. Check **TROUBLESHOOTING_CHEAT_SHEET.md** first
2. If not there, search **COMPLETE_REFERENCE.md** Section 5 (Common Errors)
3. Check **COMPLETE_REFERENCE.md** Section 18 (Real Chat Examples) for similar issues

### If you're building something similar to our project:
1. Review **COMPLETE_REFERENCE.md** Section 12 (System Implementations)
2. Look at specific implementations (Currency, Achievements, Games, etc.)
3. Adapt the patterns to your needs

---

## ⚡ The 3 Most Important Things

### 1. USE MOJANG OFFICIAL MAPPINGS
```gradle
// In build.gradle:
mappings loom.officialMojangMappings()
```
This single change fixes 90% of "cannot find symbol" errors.

### 2. WRAP TERNARY OPERATORS
```java
// WRONG:
Component.literal(condition ? "Yes" : "No" + " text");

// RIGHT:
Component.literal((condition ? "Yes" : "No") + " text");
```

### 3. DON'T FORGET IMPORTS
```java
import java.util.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
```

---

## 📊 Documentation Stats

- **Pages:** 150+ (combined)
- **Code Examples:** 100+
- **Real Errors Documented:** 15+
- **Development Time Covered:** 5 days
- **Systems Implemented:** 32
- **Lines of Code in Project:** 15,000+

---

## 🏆 What We Built

The documentation is based on developing the **QOL Shop Mod** (v1.0.52):
- 32 complete interconnected systems
- 16 mini-games
- 50+ achievements
- Full economy system
- Worker management
- Business empire
- Daily rewards, perks, statistics
- Complete persistence with NBT
- Total JAR size: 0.67 MB

**Versions released:**
- v1.0.50: Worker System
- v1.0.51: Lottery, Business, 5 games
- v1.0.52: Achievements, Stats, Perks, 4 games

---

## 🛠️ Technology Stack

**IMPORTANT: This documentation is specifically for Minecraft version 1.21.11**

- **Minecraft:** 1.21.11 (NOT 1.21 or 1.21.1 - specifically 1.21.11)
- **Fabric Loader:** 0.18.1+1.21.11
- **Fabric API:** 0.140.0+1.21.11
- **Fabric Loom:** 1.14.10
- **Mappings:** Mojang Official
- **Java:** JDK 21
- **Gradle:** 9.2.1
- **GUI Library:** SGui 1.7.0
- **Build Tool:** Gradle Wrapper (gradlew.bat)
- **Version Control:** Git + GitHub

---

## 💡 Key Learnings

### What Worked Really Well:
✅ Mojang Official mappings (stable, no weird errors)  
✅ Manager pattern (separated logic from GUI)  
✅ SGui library (simplified inventory GUIs)  
✅ DataManager pattern (unified save/load)  
✅ Incremental releases (v1.0.50 → v1.0.51 → v1.0.52)  
✅ Testing after every major change  
✅ Frequent Git commits  

### What to Avoid:
❌ Yarn mappings for 1.21.11  
❌ Trying to use complex enchantment API  
❌ Committing build files to Git  
❌ Letting Gradle daemon get stuck  
❌ Forgetting to wrap ternary operators  
❌ Mixing up package organization  

---

## 📖 Real-World Examples Included

The documentation includes actual:
- Build errors we encountered (with full stack traces)
- Chat conversations about debugging
- Code that failed and how we fixed it
- Decision-making process (like simplifying enchantments)
- Version progression over 5 days
- Git workflow including releases

**This isn't theoretical.** Everything documented here actually happened and was solved during our development process.

---

## 🎓 Skill Levels Supported

### Beginner (Never made a mod):
- Quick Start Guide walks you through setup
- Copy-paste templates get you started
- Each error explained in simple terms

### Intermediate (Made a mod before):
- Generic examples for common mod types
- Code patterns ready to adapt
- Advanced features like GUIs and persistence

### Advanced (Experienced modder):
- Deep dives into specific implementations
- Edge cases and gotchas documented
- Performance considerations
- Complex system architectures

---

## 🚀 Next Steps

1. **Read QUICK_START_GUIDE.md** - Get your first mod running
2. **Bookmark TROUBLESHOOTING_CHEAT_SHEET.md** - You'll need it
3. **Keep COMPLETE_REFERENCE.md open** - Reference while coding
4. **Join Fabric Discord** - https://discord.gg/v6v4pMv
5. **Start building!**

---

## 📝 Notes

- All code examples are tested and working as of January 11, 2026
- **This documentation is SPECIFICALLY for Minecraft 1.21.11** - not 1.21, not 1.21.1, exactly 1.21.11
- Some APIs changed between Minecraft 1.20.x and 1.21.11 (especially enchantments)
- Paths use Windows format (adjust for Linux/Mac)
- Examples use PowerShell commands (adjust for Bash if needed)
- Minecraft versions update frequently; principles remain the same but specific syntax may vary

---

## 🤝 Contributing

Found an error? Want to add an example? This documentation was created from real development experience. If you encounter new issues or patterns, document them the same way!

---

**Created:** January 11, 2026  
**Based on:** QOL Shop Mod development (Jan 7-11, 2026)  
**Minecraft Version:** 1.21.11  
**Fabric Loader:** 0.18.1+1.21.11  

---

*Good luck with your mod! Remember: everyone encounters errors. The difference between success and giving up is documentation like this. 🚀*
