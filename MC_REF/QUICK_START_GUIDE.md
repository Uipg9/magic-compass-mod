# MINECRAFT 1.21.11 FABRIC MOD - QUICK START GUIDE

**For developers who want to get started immediately**

**⚠️ CRITICAL: This guide is for Minecraft 1.21.11 specifically (not 1.21 or 1.21.1)**

This is a condensed guide for getting a Fabric mod working on Minecraft 1.21.11 as quickly as possible. For detailed explanations, see the complete reference document.

---

## ⚡ Quick Setup (30 minutes)

### Step 1: Install Requirements
- Java JDK 21+ 
- Git
- IDE (VS Code or IntelliJ)

### Step 2: Download Template
Visit: https://fabricmc.net/develop/template/

Settings:
- **Minecraft Version:** 1.21.11
- **Mod Name:** YourModName
- **Package:** com.yourname.modname

Download and extract.

### Step 3: Critical Configuration

**build.gradle** - Change this line:
```gradle
// Replace whatever mappings line exists with:
mappings loom.officialMojangMappings()
```

**gradle.properties:**
```properties
minecraft_version=1.21.11
loader_version=0.18.1+1.21.11
fabric_version=0.140.0+1.21.11
mod_version=1.0.0
```

**fabric.mod.json:**
```json
"depends": {
  "fabricloader": ">=0.18.1",
  "fabric-api": "*",
  "minecraft": "~1.21.11",
  "java": ">=21"
}
```

### Step 4: First Build
```powershell
cd your-mod-folder
.\gradlew.bat build
```

If it hangs:
```powershell
.\gradlew.bat --stop
.\gradlew.bat build --no-daemon
```

### Step 5: Test
Copy `build\libs\yourmod-1.0.0.jar` to your Minecraft mods folder and launch.

---

## 🎯 The 3 Critical Rules

### Rule #1: USE MOJANG OFFICIAL MAPPINGS FOR MINECRAFT 1.21.11
```gradle
// In build.gradle, ALWAYS use this for Minecraft 1.21.11:
mappings loom.officialMojangMappings()

// DO NOT use Yarn mappings for Minecraft 1.21.11 - they cause "cannot find symbol" errors
```

### Rule #2: WRAP TERNARY OPERATORS
```java
// WRONG:
Component.literal(condition ? "Yes" : "No" + " text");

// RIGHT:
Component.literal((condition ? "Yes" : "No") + " text");
```

### Rule #3: DON'T FORGET IMPORTS
```java
// Add these at the top of most files:
import java.util.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
```

---

## 📝 Basic Mod Template

### Main Class (YourMod.java)
```java
package com.yourname.modname;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class YourMod implements ModInitializer {
    public static final String MOD_ID = "modid";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    
    @Override
    public void onInitialize() {
        LOGGER.info("Initializing " + MOD_ID);
        
        // Register commands
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            MyCommand.register(dispatcher);
        });
        
        LOGGER.info(MOD_ID + " initialized!");
    }
}
```

### Simple Command (MyCommand.java)
```java
package com.yourname.modname.commands;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class MyCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("mycommand")
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                player.sendSystemMessage(Component.literal("§aHello from my mod!"));
                return 1;
            })
        );
    }
}
```

### Simple Manager (MyManager.java)
```java
package com.yourname.modname.managers;

import net.minecraft.server.level.ServerPlayer;
import java.util.*;

public class MyManager {
    private static final Map<UUID, Integer> playerData = new HashMap<>();
    
    public static int getData(UUID playerId) {
        return playerData.getOrDefault(playerId, 0);
    }
    
    public static void setData(UUID playerId, int value) {
        playerData.put(playerId, value);
    }
}
```

---

## 🔧 Common Errors & Quick Fixes

| Error | Fix |
|-------|-----|
| `cannot find symbol: ServerPlayer` | Change to Mojang mappings in build.gradle |
| `bad operand types for binary operator '+'` | Wrap ternary in parentheses |
| `cannot find symbol: class List` | Add `import java.util.*;` |
| `cannot find symbol: variable WATCH` | Use `Items.COMPASS` instead |
| Build hangs forever | Run `.\gradlew.bat --stop` then rebuild |
| Mod doesn't load | Check fabric.mod.json dependencies |

---

## 🚀 Next Steps

1. **Add a GUI** - See Section 7 of complete reference
2. **Save data** - See Section 9 of complete reference  
3. **Add more features** - See Section 11 for generic examples

---

## 📚 File Structure

```
your-mod/
├── src/main/java/com/yourname/modname/
│   ├── YourMod.java              # Main class
│   ├── commands/                 # All commands
│   ├── managers/                 # Business logic
│   └── gui/                      # GUI classes
├── src/main/resources/
│   ├── fabric.mod.json           # Mod info
│   └── assets/modid/
│       └── icon.png
├── build.gradle                  # Build config
├── gradle.properties             # Version settings
└── .gitignore                    # Git ignore

# Your .gitignore should have:
.gradle/
build/
run/
*.jar
!gradle-wrapper.jar
```

---

## ⚠️ Before You Ask For Help

1. Did you use Mojang Official mappings?
2. Did you run `.\gradlew.bat clean build`?
3. Did you check the error line number in your code?
4. Did you add all necessary imports?
5. Did you check `logs/latest.log`?

---

## 🎓 Learning Path

**Day 1:** Setup + Basic command  
**Day 2:** Manager class + Data storage  
**Day 3:** GUI with SGui library  
**Day 4:** Multiple features + Testing  
**Day 5:** Polish + Release

---

**For complete documentation, see:** `MINECRAFT_1.21.11_FABRIC_COMPLETE_REFERENCE.md`

This quick start is based on our successful development of a 32-system mod over 5 days. You can do it too!
