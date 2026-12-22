<h1 align="center">DirectionalBlockAppearance</h1>

<p align="center">Make blocks look different depending on the side you view them from.</p>

<p align="center">
  <img src="media/dba.gif" alt="DBA in action">
</p>

---

DBA shows players **fake blocks** that only exist on their client. From the side you set, players see your chosen block. From any other side, they see the real block. Great for one-way windows, spectator boxes and walls that look different from each side. No client mods or resource packs needed.

## Installation

Requires Spigot or Paper **1.21+** and **Java 21**.

Put the jar into your `plugins` folder and restart. In a BungeeCord or Velocity network, install DBA on the **backend servers**, not on the proxy.

## Quick start

```
/dba group create windows
/dba wand                      (left click = pos1, right click = pos2)
/dba set windows glass         (stand on the side that should see the glass)
```

Made a mistake? `/dba undo`.

For floors and ceilings, add the side: `/dba set windows glass up` (or `down`).

## Commands

| Command | Description | Permission |
|---|---|---|
| `/dba group create <name>` | Create a group (letters, numbers, `_` and `-`) | `dba.command.group.create` |
| `/dba group delete <name>` | Delete a group and its blocks | `dba.command.group.delete` |
| `/dba group list` | List all groups | `dba.command.group.list` |
| `/dba pos1` / `/dba pos2` | Set a selection corner | `dba.command.pos` |
| `/dba wand` | Get the selection wand | `dba.command.wand` |
| `/dba set <group> <block> [side]` | Set the fake block for your whole selection | `dba.command.set` |
| `/dba quickset <group> <block>` | Set the fake block on the side you are looking at | `dba.command.quickset` |
| `/dba clear` | Remove all DBA blocks in your selection | `dba.command.clear` |
| `/dba undo [amount]` | Undo your last changes | `dba.command.undo` |
| `/dba info` | Show the group and sides of the block you are looking at | `dba.command.info` |

**Other permissions:**

- `dba.admin` gives all permissions (default: op).
- `dba.break` lets a player break protected DBA blocks.

## Configuration

In `config.yml` you can change the view distance, the selection limits, the number of undo steps, the wand item and all messages. You can also turn off each protection (breaking, placing, pistons, explosions, fire, liquids, entities, nature).

## Compatibility

Tested on:
- Spigot: 1.21.1, 1.21.11, 26.3
- Paper: 1.21, 26.3

Folia is not supported.

## Performance

Measured with [spark](https://spark.lucko.me/) on a local test server:

| Setup | |
|---|---|
| Server | Paper 26.3 |
| Players | 1 |
| DBA blocks | 13,012 in one group |
| Config | default (view distance 48, resync every 40 ticks, autosave every 600 ticks) |
| Duration | 2 minutes, walking, jumping and teleporting right next to the blocks |

| Result | |
|---|---|
| TPS | 20.00 |
| MSPT (median / 95th percentile) | 2.91 ms / 5.81 ms |
| DBA share of the server thread | 2.42 % |
| ... of that: player movement updates | 2.04 % |
| ... of that: autosave | 0.31 % |
| ... of that: resync safety net | 0.06 % |

This is a worst case for a single group: the player stands directly next to all 13,000 blocks the whole time. Smaller groups, or groups far away from players, cost less.

## Known issues

**By design / limitations:**
- Mining time and drops are those of the real block.
- Fake blocks only change what players see. Clicking and collision still use the real block: a door behind fake glass can still be opened (and only walked through from the door side), and some right-click actions like carving a pumpkin can change the real block.
- When a protected placement, piston or click is blocked, the real block may flash briefly (a little longer on Paper).
