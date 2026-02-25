import pandas as pd
import matplotlib.pyplot as plt
df = pd.read_csv('student_scores.csv')

print("--- RAW DATA ---")
print(df)

average_score = df["Score"].mean()
min_score = df["Score"].min()
max_score = df["Score"].max()
median_score = df["Score"].median()

print("\n--- CLASS STATISTICS ---")
print(f"The average Score is: {average_score}")
print(f"The minimum Score is: {min_score}")
print(f"The maximum Score is: {max_score}")
print(f"The median Score is: {median_score}")

df["Status"] = df['Score'].apply(lambda x: "Pass" if x>=45 else "Fail") 

print("\n--- PROCESSED DATA ---")
print(df)

status_counts = df['Status'].value_counts()

plt.figure(figsize=(6, 4))
status_counts.plot(kind='bar', color=['green', 'red'])
plt.title('Student Performance in CEN434')
plt.xlabel('Status')
plt.ylabel('Number of Students')
plt.grid(axis='y', linestyle='--', alpha=0.7)

# Show the graph
plt.show()