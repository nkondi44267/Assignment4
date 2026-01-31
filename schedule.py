import random

# Days and shifts
days = ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"]
shifts = ["Morning", "Afternoon", "Evening"]

# Example employees with preferred shifts
employees = {
    "Alice": ["Morning"],
    "Bob": ["Afternoon"],
    "Charlie": ["Evening"],
    "Diana": ["Morning"],
    "Ethan": ["Afternoon"],
    "Fiona": ["Evening"],
    "George": ["Morning"],
    "Hannah": ["Afternoon"],
}

# Track how many days each employee works
work_count = {name: 0 for name in employees}

# Schedule structure
schedule = {day: {shift: [] for shift in shifts} for day in days}

# Assign preferred shifts
for day in days:
    assigned_today = set()

    for name, prefs in employees.items():
        if work_count[name] >= 5:
            continue

        preferred = prefs[0]

        if name not in assigned_today and len(schedule[day][preferred]) < 2:
            schedule[day][preferred].append(name)
            work_count[name] += 1
            assigned_today.add(name)

# Fill missing shifts
for day in days:
    for shift in shifts:
        while len(schedule[day][shift]) < 2:
            available = [e for e in employees if work_count[e] < 5]
            if not available:
                break
            chosen = random.choice(available)
            schedule[day][shift].append(chosen)
            work_count[chosen] += 1

# Output schedule
print("\nFINAL WEEKLY SCHEDULE\n")
for day in days:
    print(f"{day}:")
    for shift in shifts:
        print(f"  {shift}: {', '.join(schedule[day][shift])}")
    print()
